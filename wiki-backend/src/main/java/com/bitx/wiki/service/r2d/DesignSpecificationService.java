package com.bitx.wiki.service.r2d;

import com.bitx.wiki.model.business.enums.DesignSpecStatus;
import com.bitx.wiki.model.business.r2d.DesignSpecification;
import com.bitx.wiki.repository.r2d.DesignSpecificationRepository;
import com.bitx.wiki.repository.WorkspaceRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service for managing DesignSpecification entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class DesignSpecificationService {

    private static final Logger log = LoggerFactory.getLogger(DesignSpecificationService.class);

    private final DesignSpecificationRepository designSpecRepository;
    private final WorkspaceRepository workspaceRepository;

    public DesignSpecificationService(DesignSpecificationRepository designSpecRepository,
                                       WorkspaceRepository workspaceRepository) {
        this.designSpecRepository = designSpecRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<DesignSpecification> getAll(String workspaceId) {
        log.debug("Fetching all design specifications for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return designSpecRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<DesignSpecification> getById(String workspaceId, String id) {
        log.debug("Fetching design specification {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return designSpecRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<DesignSpecification> getByStatus(String workspaceId, DesignSpecStatus status) {
        log.debug("Fetching design specifications by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return designSpecRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<DesignSpecification> getByRequirementId(String workspaceId, String requirementId) {
        log.debug("Fetching design specifications for requirement {} in workspace {}", requirementId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return designSpecRepository.findByWorkspaceIdAndRequirementId(workspaceId, requirementId);
    }

    @Transactional(readOnly = true)
    public List<DesignSpecification> search(String workspaceId, String query) {
        log.debug("Searching design specifications with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return designSpecRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public DesignSpecification create(String workspaceId, DesignSpecification spec) {
        log.info("Creating design specification in workspace {}: {}", workspaceId, spec.getName());
        validateWorkspaceExists(workspaceId);

        spec.setWorkspaceId(workspaceId);

        if (spec.getId() == null || spec.getId().isEmpty()) {
            spec.setId(generateId(workspaceId));
        } else {
            if (designSpecRepository.existsByWorkspaceIdAndId(workspaceId, spec.getId())) {
                throw new IllegalArgumentException("Design specification with ID already exists: " + spec.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        spec.setCreatedAt(now);
        spec.setUpdatedAt(now);

        if (spec.getStatus() == null) {
            spec.setStatus(DesignSpecStatus.DRAFT);
        }

        return designSpecRepository.save(spec);
    }

    @Transactional
    public DesignSpecification update(String workspaceId, String id, DesignSpecification updated) {
        log.info("Updating design specification {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        DesignSpecification existing = designSpecRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Design specification not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setStatus(updated.getStatus());
        existing.setVersion(updated.getVersion());
        existing.setType(updated.getType());
        existing.setArchitect(updated.getArchitect());
        existing.setReviewedBy(updated.getReviewedBy());
        existing.setReviewedAt(updated.getReviewedAt());
        existing.setDocumentUrl(updated.getDocumentUrl());
        existing.setDiagramUrl(updated.getDiagramUrl());
        existing.setRequirementId(updated.getRequirementId());
        existing.setDigitalProductId(updated.getDigitalProductId());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());

        return designSpecRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting design specification {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!designSpecRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Design specification not found: " + id);
        }

        designSpecRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching design specification statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = designSpecRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = designSpecRepository.countByWorkspaceId(workspaceId);
        return String.format("DS-%03d", count + 1);
    }
}
