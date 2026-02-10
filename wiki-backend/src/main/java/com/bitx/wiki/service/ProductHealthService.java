package com.bitx.wiki.service;

import com.bitx.wiki.dto.DashboardDTO;
import com.bitx.wiki.dto.ProductHealthDTO;
import com.bitx.wiki.dto.ValueStreamMetrics;
import com.bitx.wiki.model.business.Workspace;
import com.bitx.wiki.model.business.r2d.DigitalProduct;
import com.bitx.wiki.repository.DigitalProductRepository;
import com.bitx.wiki.repository.WorkspaceRepository;
import com.bitx.wiki.repository.d2c.ChangeRepository;
import com.bitx.wiki.repository.d2c.IncidentRepository;
import com.bitx.wiki.repository.d2c.ProblemRepository;
import com.bitx.wiki.repository.r2d.DefectRepository;
import com.bitx.wiki.repository.r2d.ReleaseRepository;
import com.bitx.wiki.repository.r2d.RequirementRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * Service for calculating product health metrics.
 * Aggregates data from all IT4IT Value Streams.
 */
@Service
public class ProductHealthService {

    private static final Logger log = LoggerFactory.getLogger(ProductHealthService.class);

    private final DigitalProductRepository digitalProductRepository;
    private final WorkspaceRepository workspaceRepository;
    private final IncidentRepository incidentRepository;
    private final ProblemRepository problemRepository;
    private final ChangeRepository changeRepository;
    private final RequirementRepository requirementRepository;
    private final DefectRepository defectRepository;
    private final ReleaseRepository releaseRepository;

    public ProductHealthService(
            DigitalProductRepository digitalProductRepository,
            WorkspaceRepository workspaceRepository,
            IncidentRepository incidentRepository,
            ProblemRepository problemRepository,
            ChangeRepository changeRepository,
            RequirementRepository requirementRepository,
            DefectRepository defectRepository,
            ReleaseRepository releaseRepository
    ) {
        this.digitalProductRepository = digitalProductRepository;
        this.workspaceRepository = workspaceRepository;
        this.incidentRepository = incidentRepository;
        this.problemRepository = problemRepository;
        this.changeRepository = changeRepository;
        this.requirementRepository = requirementRepository;
        this.defectRepository = defectRepository;
        this.releaseRepository = releaseRepository;
    }

    /**
     * Get health metrics for a single digital product.
     */
    @Transactional(readOnly = true)
    public ProductHealthDTO getProductHealth(String workspaceId, String productId) {
        log.debug("Getting health metrics for product {} in workspace {}", productId, workspaceId);
        validateWorkspaceExists(workspaceId);

        DigitalProduct product = digitalProductRepository.findByWorkspaceIdAndId(workspaceId, productId)
                .orElseThrow(() -> new IllegalArgumentException("Digital product not found: " + productId));

        return calculateProductHealth(workspaceId, product);
    }

    /**
     * Get health metrics for all products in a workspace.
     */
    @Transactional(readOnly = true)
    public List<ProductHealthDTO> getAllProductsHealth(String workspaceId) {
        log.debug("Getting health metrics for all products in workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        List<DigitalProduct> products = digitalProductRepository.findByWorkspaceId(workspaceId);
        List<ProductHealthDTO> healthList = new ArrayList<>();

        for (DigitalProduct product : products) {
            healthList.add(calculateProductHealth(workspaceId, product));
        }

        return healthList;
    }

    /**
     * Get dashboard summary for a workspace.
     */
    @Transactional(readOnly = true)
    public DashboardDTO getDashboard(String workspaceId) {
        log.debug("Getting dashboard for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        Workspace workspace = workspaceRepository.findByIdProperty(workspaceId)
                .orElseThrow(() -> new IllegalArgumentException("Workspace not found: " + workspaceId));

        List<ProductHealthDTO> products = getAllProductsHealth(workspaceId);

        int healthy = 0;
        int warning = 0;
        int critical = 0;

        int totalS2p = 0, openS2p = 0, criticalS2p = 0;
        int totalR2d = 0, openR2d = 0, criticalR2d = 0;
        int totalR2f = 0, openR2f = 0, criticalR2f = 0;
        int totalD2c = 0, openD2c = 0, criticalD2c = 0;

        for (ProductHealthDTO product : products) {
            switch (product.healthStatus()) {
                case ProductHealthDTO.HEALTHY -> healthy++;
                case ProductHealthDTO.WARNING -> warning++;
                case ProductHealthDTO.CRITICAL -> critical++;
            }

            totalS2p += product.s2p().total();
            openS2p += product.s2p().open();
            criticalS2p += product.s2p().critical();

            totalR2d += product.r2d().total();
            openR2d += product.r2d().open();
            criticalR2d += product.r2d().critical();

            totalR2f += product.r2f().total();
            openR2f += product.r2f().open();
            criticalR2f += product.r2f().critical();

            totalD2c += product.d2c().total();
            openD2c += product.d2c().open();
            criticalD2c += product.d2c().critical();
        }

        return DashboardDTO.builder()
                .workspaceId(workspaceId)
                .workspaceName(workspace.getName())
                .totalProducts(products.size())
                .healthyProducts(healthy)
                .warningProducts(warning)
                .criticalProducts(critical)
                .s2pSummary(new DashboardDTO.ValueStreamSummary(totalS2p, openS2p, criticalS2p))
                .r2dSummary(new DashboardDTO.ValueStreamSummary(totalR2d, openR2d, criticalR2d))
                .r2fSummary(new DashboardDTO.ValueStreamSummary(totalR2f, openR2f, criticalR2f))
                .d2cSummary(new DashboardDTO.ValueStreamSummary(totalD2c, openD2c, criticalD2c))
                .products(products)
                .build();
    }

    /**
     * Calculate health metrics for a single product.
     */
    private ProductHealthDTO calculateProductHealth(String workspaceId, DigitalProduct product) {
        String productId = product.getId();

        // D2C metrics (Incidents, Problems, Changes)
        long incidentTotal = incidentRepository.countByDigitalProductId(workspaceId, productId);
        long incidentOpen = incidentRepository.countOpenByDigitalProductId(workspaceId, productId);
        long incidentCritical = incidentRepository.countCriticalByDigitalProductId(workspaceId, productId);

        long problemTotal = problemRepository.countByDigitalProductId(workspaceId, productId);
        long problemOpen = problemRepository.countOpenByDigitalProductId(workspaceId, productId);
        long problemCritical = problemRepository.countCriticalByDigitalProductId(workspaceId, productId);

        long changeTotal = changeRepository.countByDigitalProductId(workspaceId, productId);
        long changeOpen = changeRepository.countOpenByDigitalProductId(workspaceId, productId);
        long changeCritical = changeRepository.countCriticalByDigitalProductId(workspaceId, productId);

        ValueStreamMetrics d2c = new ValueStreamMetrics(
                (int) (incidentTotal + problemTotal + changeTotal),
                (int) (incidentOpen + problemOpen + changeOpen),
                (int) (incidentCritical + problemCritical + changeCritical)
        );

        // R2D metrics (Requirements, Defects, Releases)
        long reqTotal = requirementRepository.countByDigitalProductId(workspaceId, productId);
        long reqOpen = requirementRepository.countOpenByDigitalProductId(workspaceId, productId);

        long defectTotal = defectRepository.countByDigitalProductId(workspaceId, productId);
        long defectOpen = defectRepository.countOpenByDigitalProductId(workspaceId, productId);
        long defectCritical = defectRepository.countCriticalByDigitalProductId(workspaceId, productId);

        long releaseTotal = releaseRepository.countByDigitalProductId(workspaceId, productId);
        long releasePending = releaseRepository.countPendingByDigitalProductId(workspaceId, productId);

        ValueStreamMetrics r2d = new ValueStreamMetrics(
                (int) (reqTotal + defectTotal + releaseTotal),
                (int) (reqOpen + defectOpen + releasePending),
                (int) defectCritical
        );

        // S2P and R2F placeholders (can be expanded)
        ValueStreamMetrics s2p = ValueStreamMetrics.empty();
        ValueStreamMetrics r2f = ValueStreamMetrics.empty();

        // Calculate overall score and health status
        int overallScore = calculateOverallScore(d2c, r2d, s2p, r2f);
        String healthStatus = determineHealthStatus(overallScore, d2c.critical() + r2d.critical());

        return ProductHealthDTO.builder()
                .productId(productId)
                .productName(product.getName())
                .status(product.getStatus() != null ? product.getStatus().name() : "UNKNOWN")
                .s2p(s2p)
                .r2d(r2d)
                .r2f(r2f)
                .d2c(d2c)
                .overallScore(overallScore)
                .healthStatus(healthStatus)
                .build();
    }

    /**
     * Calculate overall health score (0-100).
     */
    private int calculateOverallScore(ValueStreamMetrics d2c, ValueStreamMetrics r2d,
                                       ValueStreamMetrics s2p, ValueStreamMetrics r2f) {
        int score = 100;

        // Deduct points for critical items
        score -= (d2c.critical() * 15);
        score -= (r2d.critical() * 10);

        // Deduct points for open items
        score -= (d2c.open() * 3);
        score -= (r2d.open() * 2);

        return Math.max(0, Math.min(100, score));
    }

    /**
     * Determine health status based on score and critical count.
     */
    private String determineHealthStatus(int score, int criticalCount) {
        if (criticalCount > 0 || score < 50) {
            return ProductHealthDTO.CRITICAL;
        } else if (score < 80) {
            return ProductHealthDTO.WARNING;
        }
        return ProductHealthDTO.HEALTHY;
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }
}
