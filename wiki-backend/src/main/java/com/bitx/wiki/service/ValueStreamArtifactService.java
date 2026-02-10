package com.bitx.wiki.service;

import com.bitx.wiki.model.business.d2c.Change;
import com.bitx.wiki.model.business.d2c.Incident;
import com.bitx.wiki.model.business.d2c.Problem;
import com.bitx.wiki.model.business.r2d.Defect;
import com.bitx.wiki.model.business.r2d.Release;
import com.bitx.wiki.model.business.r2d.Requirement;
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

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Service for retrieving value stream artifacts linked to a digital product.
 */
@Service
public class ValueStreamArtifactService {

    private static final Logger log = LoggerFactory.getLogger(ValueStreamArtifactService.class);

    private final DigitalProductRepository digitalProductRepository;
    private final WorkspaceRepository workspaceRepository;
    private final IncidentRepository incidentRepository;
    private final ProblemRepository problemRepository;
    private final ChangeRepository changeRepository;
    private final RequirementRepository requirementRepository;
    private final DefectRepository defectRepository;
    private final ReleaseRepository releaseRepository;

    public ValueStreamArtifactService(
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
     * Get all artifacts for a specific value stream linked to a digital product.
     */
    @Transactional(readOnly = true)
    public Map<String, Object> getArtifacts(String workspaceId, String productId, String valueStream) {
        log.debug("Getting {} artifacts for product {} in workspace {}", valueStream, productId, workspaceId);
        validateWorkspaceExists(workspaceId);
        validateProductExists(workspaceId, productId);

        return switch (valueStream.toLowerCase()) {
            case "s2p" -> getS2PArtifacts(workspaceId, productId);
            case "r2d" -> getR2DArtifacts(workspaceId, productId);
            case "r2f" -> getR2FArtifacts(workspaceId, productId);
            case "d2c" -> getD2CArtifacts(workspaceId, productId);
            default -> throw new IllegalArgumentException("Unknown value stream: " + valueStream);
        };
    }

    /**
     * Strategy to Portfolio artifacts.
     */
    private Map<String, Object> getS2PArtifacts(String workspaceId, String productId) {
        // S2P artifacts - placeholder for strategies, initiatives, policies
        Map<String, Object> result = new HashMap<>();
        result.put("valueStream", "s2p");
        result.put("productId", productId);
        result.put("strategies", List.of());
        result.put("initiatives", List.of());
        result.put("demands", List.of());
        result.put("policies", List.of());
        return result;
    }

    /**
     * Requirement to Deploy artifacts.
     */
    private Map<String, Object> getR2DArtifacts(String workspaceId, String productId) {
        List<Requirement> requirements = requirementRepository.findByWorkspaceIdAndDigitalProductId(workspaceId, productId);
        List<Defect> defects = defectRepository.findByWorkspaceIdAndDigitalProductId(workspaceId, productId);
        List<Release> releases = releaseRepository.findByWorkspaceIdAndDigitalProductId(workspaceId, productId);

        Map<String, Object> result = new HashMap<>();
        result.put("valueStream", "r2d");
        result.put("productId", productId);
        result.put("requirements", requirements);
        result.put("defects", defects);
        result.put("releases", releases);
        return result;
    }

    /**
     * Request to Fulfill artifacts.
     */
    private Map<String, Object> getR2FArtifacts(String workspaceId, String productId) {
        // R2F artifacts - placeholder for offers, subscriptions, usage records
        Map<String, Object> result = new HashMap<>();
        result.put("valueStream", "r2f");
        result.put("productId", productId);
        result.put("offers", List.of());
        result.put("subscriptions", List.of());
        result.put("usageRecords", List.of());
        return result;
    }

    /**
     * Detect to Correct artifacts.
     */
    private Map<String, Object> getD2CArtifacts(String workspaceId, String productId) {
        List<Incident> incidents = incidentRepository.findByWorkspaceIdAndDigitalProductId(workspaceId, productId);
        List<Problem> problems = problemRepository.findByWorkspaceIdAndDigitalProductId(workspaceId, productId);
        List<Change> changes = changeRepository.findByWorkspaceIdAndDigitalProductId(workspaceId, productId);

        Map<String, Object> result = new HashMap<>();
        result.put("valueStream", "d2c");
        result.put("productId", productId);
        result.put("incidents", incidents);
        result.put("problems", problems);
        result.put("changes", changes);
        return result;
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private void validateProductExists(String workspaceId, String productId) {
        if (!digitalProductRepository.existsByWorkspaceIdAndId(workspaceId, productId)) {
            throw new IllegalArgumentException("Digital product not found: " + productId);
        }
    }
}
