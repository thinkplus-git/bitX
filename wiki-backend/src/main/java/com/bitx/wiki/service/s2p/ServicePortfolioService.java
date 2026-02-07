package com.bitx.wiki.service.s2p;

import com.bitx.wiki.model.business.enums.ServicePortfolioStatus;
import com.bitx.wiki.model.business.s2p.ServicePortfolio;
import com.bitx.wiki.repository.WorkspaceRepository;
import com.bitx.wiki.repository.s2p.ServicePortfolioRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service for managing ServicePortfolio entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class ServicePortfolioService {

    private static final Logger log = LoggerFactory.getLogger(ServicePortfolioService.class);

    private final ServicePortfolioRepository portfolioRepository;
    private final WorkspaceRepository workspaceRepository;

    public ServicePortfolioService(ServicePortfolioRepository portfolioRepository, WorkspaceRepository workspaceRepository) {
        this.portfolioRepository = portfolioRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<ServicePortfolio> getAll(String workspaceId) {
        validateWorkspaceExists(workspaceId);
        return portfolioRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<ServicePortfolio> getById(String workspaceId, String id) {
        validateWorkspaceExists(workspaceId);
        return portfolioRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<ServicePortfolio> getByStatus(String workspaceId, ServicePortfolioStatus status) {
        validateWorkspaceExists(workspaceId);
        return portfolioRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<ServicePortfolio> search(String workspaceId, String query) {
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return portfolioRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public ServicePortfolio create(String workspaceId, ServicePortfolio portfolio) {
        log.info("Creating service portfolio in workspace {}: {}", workspaceId, portfolio.getName());
        validateWorkspaceExists(workspaceId);

        portfolio.setWorkspaceId(workspaceId);

        if (portfolio.getId() == null || portfolio.getId().isEmpty()) {
            portfolio.setId(generateId(workspaceId));
        } else {
            if (portfolioRepository.existsByWorkspaceIdAndId(workspaceId, portfolio.getId())) {
                throw new IllegalArgumentException("Service Portfolio with ID already exists: " + portfolio.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        portfolio.setCreatedAt(now);
        portfolio.setUpdatedAt(now);

        if (portfolio.getStatus() == null) {
            portfolio.setStatus(ServicePortfolioStatus.DRAFT);
        }

        return portfolioRepository.save(portfolio);
    }

    @Transactional
    public ServicePortfolio update(String workspaceId, String id, ServicePortfolio updated) {
        log.info("Updating service portfolio {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        ServicePortfolio existing = portfolioRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Service Portfolio not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setStatus(updated.getStatus());
        existing.setOwner(updated.getOwner());
        existing.setPortfolioManager(updated.getPortfolioManager());
        existing.setCategory(updated.getCategory());
        existing.setBusinessDomain(updated.getBusinessDomain());
        existing.setStrategicAlignment(updated.getStrategicAlignment());
        existing.setInvestmentProfile(updated.getInvestmentProfile());
        existing.setRiskProfile(updated.getRiskProfile());
        existing.setVersion(updated.getVersion());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());
        existing.setUpdatedBy(updated.getUpdatedBy());

        return portfolioRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting service portfolio {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!portfolioRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Service Portfolio not found: " + id);
        }

        portfolioRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        validateWorkspaceExists(workspaceId);
        long total = portfolioRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = portfolioRepository.countByWorkspaceId(workspaceId);
        return String.format("SPRT-%03d", count + 1);
    }
}
