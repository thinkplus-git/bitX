package com.bitx.wiki.service.r2d;

import com.bitx.wiki.model.business.enums.RequirementStatus;
import com.bitx.wiki.model.business.r2d.Requirement;
import com.bitx.wiki.repository.r2d.RequirementRepository;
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
 * Service for managing Requirement entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class RequirementService {

    private static final Logger log = LoggerFactory.getLogger(RequirementService.class);

    private final RequirementRepository requirementRepository;
    private final WorkspaceRepository workspaceRepository;

    public RequirementService(RequirementRepository requirementRepository,
                              WorkspaceRepository workspaceRepository) {
        this.requirementRepository = requirementRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<Requirement> getAll(String workspaceId) {
        log.debug("Fetching all requirements for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return requirementRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<Requirement> getById(String workspaceId, String id) {
        log.debug("Fetching requirement {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return requirementRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<Requirement> getByStatus(String workspaceId, RequirementStatus status) {
        log.debug("Fetching requirements by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return requirementRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<Requirement> getByDigitalProductId(String workspaceId, String digitalProductId) {
        log.debug("Fetching requirements for digital product {} in workspace {}", digitalProductId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return requirementRepository.findByWorkspaceIdAndDigitalProductId(workspaceId, digitalProductId);
    }

    @Transactional(readOnly = true)
    public List<Requirement> search(String workspaceId, String query) {
        log.debug("Searching requirements with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return requirementRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public Requirement create(String workspaceId, Requirement requirement) {
        log.info("Creating requirement in workspace {}: {}", workspaceId, requirement.getName());
        validateWorkspaceExists(workspaceId);

        requirement.setWorkspaceId(workspaceId);

        if (requirement.getId() == null || requirement.getId().isEmpty()) {
            requirement.setId(generateId(workspaceId));
        } else {
            if (requirementRepository.existsByWorkspaceIdAndId(workspaceId, requirement.getId())) {
                throw new IllegalArgumentException("Requirement with ID already exists: " + requirement.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        requirement.setCreatedAt(now);
        requirement.setUpdatedAt(now);

        if (requirement.getStatus() == null) {
            requirement.setStatus(RequirementStatus.DRAFT);
        }

        return requirementRepository.save(requirement);
    }

    @Transactional
    public Requirement update(String workspaceId, String id, Requirement updated) {
        log.info("Updating requirement {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        Requirement existing = requirementRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Requirement not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setStatus(updated.getStatus());
        existing.setType(updated.getType());
        existing.setPriority(updated.getPriority());
        existing.setSource(updated.getSource());
        existing.setRationale(updated.getRationale());
        existing.setAcceptanceCriteria(updated.getAcceptanceCriteria());
        existing.setVersion(updated.getVersion());
        existing.setDigitalProductId(updated.getDigitalProductId());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());

        return requirementRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting requirement {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!requirementRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Requirement not found: " + id);
        }

        requirementRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching requirement statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = requirementRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = requirementRepository.countByWorkspaceId(workspaceId);
        return String.format("REQ-%03d", count + 1);
    }
}
