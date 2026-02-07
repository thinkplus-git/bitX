package com.bitx.wiki.service;

import com.bitx.wiki.context.WorkspaceContext;
import com.bitx.wiki.model.business.Requirement;
import com.bitx.wiki.model.business.enums.Priority;
import com.bitx.wiki.model.business.enums.RequirementStatus;
import com.bitx.wiki.model.business.enums.RequirementType;
import com.bitx.wiki.repository.RequirementRepository;
import com.bitx.wiki.repository.WorkspaceRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Service for managing Requirement entities.
 * Handles CRUD operations, relationships, and validation for requirements.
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

    /**
     * Get all requirements in a workspace.
     */
    @Transactional(readOnly = true)
    public List<Requirement> getAllRequirements(String workspaceId) {
        log.debug("Fetching all requirements for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return requirementRepository.findByWorkspaceId(workspaceId);
    }

    /**
     * Get all requirements in a workspace ordered by creation date (newest first).
     */
    @Transactional(readOnly = true)
    public List<Requirement> getRequirementsOrderByCreatedAt(String workspaceId) {
        log.debug("Fetching requirements ordered by creation date for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return requirementRepository.findByWorkspaceIdOrderByCreatedAtDesc(workspaceId);
    }

    /**
     * Get a requirement by its ID.
     */
    @Transactional(readOnly = true)
    public Optional<Requirement> getRequirementById(String workspaceId, String id) {
        log.debug("Fetching requirement {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return requirementRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    /**
     * Get requirements by type.
     */
    @Transactional(readOnly = true)
    public List<Requirement> getRequirementsByType(String workspaceId, RequirementType type) {
        log.debug("Fetching requirements by type {} in workspace {}", type, workspaceId);
        validateWorkspaceExists(workspaceId);
        return requirementRepository.findByWorkspaceIdAndType(workspaceId, type);
    }

    /**
     * Get requirements by status.
     */
    @Transactional(readOnly = true)
    public List<Requirement> getRequirementsByStatus(String workspaceId, RequirementStatus status) {
        log.debug("Fetching requirements by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return requirementRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    /**
     * Get requirements by priority.
     */
    @Transactional(readOnly = true)
    public List<Requirement> getRequirementsByPriority(String workspaceId, Priority priority) {
        log.debug("Fetching requirements by priority {} in workspace {}", priority, workspaceId);
        validateWorkspaceExists(workspaceId);
        return requirementRepository.findByWorkspaceIdAndPriority(workspaceId, priority);
    }

    /**
     * Search requirements by query.
     */
    @Transactional(readOnly = true)
    public List<Requirement> searchRequirements(String workspaceId, String query) {
        log.debug("Searching requirements with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return requirementRepository.searchByQuery(workspaceId, query.trim());
    }

    /**
     * Create a new requirement.
     */
    @Transactional
    public Requirement createRequirement(String workspaceId, Requirement requirement) {
        log.info("Creating requirement in workspace {}: {}", workspaceId, requirement.getTitle());
        validateWorkspaceExists(workspaceId);

        // Set workspace ID
        requirement.setWorkspaceId(workspaceId);

        // Generate business ID if not provided
        if (requirement.getId() == null || requirement.getId().isEmpty()) {
            requirement.setId(generateRequirementId(workspaceId));
        } else {
            // Validate ID uniqueness within workspace
            if (requirementRepository.existsByWorkspaceIdAndId(workspaceId, requirement.getId())) {
                throw new IllegalArgumentException("Requirement with ID already exists in workspace: " + requirement.getId());
            }
        }

        // Set timestamps
        LocalDateTime now = LocalDateTime.now();
        requirement.setCreatedAt(now);
        requirement.setUpdatedAt(now);

        // Set defaults
        if (requirement.getType() == null) {
            requirement.setType(RequirementType.FUNCTIONAL);
        }
        if (requirement.getStatus() == null) {
            requirement.setStatus(RequirementStatus.DRAFT);
        }
        if (requirement.getPriority() == null) {
            requirement.setPriority(Priority.MEDIUM);
        }

        return requirementRepository.save(requirement);
    }

    /**
     * Update an existing requirement.
     */
    @Transactional
    public Requirement updateRequirement(String workspaceId, String id, Requirement updatedRequirement) {
        log.info("Updating requirement {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        Requirement existing = requirementRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Requirement not found: " + id));

        // Update fields
        existing.setTitle(updatedRequirement.getTitle());
        existing.setDescription(updatedRequirement.getDescription());
        existing.setType(updatedRequirement.getType());
        existing.setStatus(updatedRequirement.getStatus());
        existing.setPriority(updatedRequirement.getPriority());
        existing.setAcceptanceCriteria(updatedRequirement.getAcceptanceCriteria());
        existing.setRationale(updatedRequirement.getRationale());
        existing.setAssignedTo(updatedRequirement.getAssignedTo());
        existing.setUpdatedAt(LocalDateTime.now());

        return requirementRepository.save(existing);
    }

    /**
     * Delete a requirement by its ID.
     */
    @Transactional
    public void deleteRequirement(String workspaceId, String id) {
        log.info("Deleting requirement {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!requirementRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Requirement not found: " + id);
        }

        requirementRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    /**
     * Add a dependency relationship between requirements.
     */
    @Transactional
    public void addDependency(String workspaceId, String requirementId, String dependencyId) {
        log.info("Adding dependency: {} -> {} in workspace {}", requirementId, dependencyId, workspaceId);
        validateWorkspaceExists(workspaceId);
        validateRequirementExists(workspaceId, requirementId);
        validateRequirementExists(workspaceId, dependencyId);

        requirementRepository.addDependency(workspaceId, requirementId, dependencyId);
    }

    /**
     * Remove a dependency relationship between requirements.
     */
    @Transactional
    public void removeDependency(String workspaceId, String requirementId, String dependencyId) {
        log.info("Removing dependency: {} -> {} in workspace {}", requirementId, dependencyId, workspaceId);
        validateWorkspaceExists(workspaceId);

        requirementRepository.removeDependency(workspaceId, requirementId, dependencyId);
    }

    /**
     * Add a parent-child relationship between requirements.
     */
    @Transactional
    public void addChild(String workspaceId, String parentId, String childId) {
        log.info("Adding child: {} -> {} in workspace {}", parentId, childId, workspaceId);
        validateWorkspaceExists(workspaceId);
        validateRequirementExists(workspaceId, parentId);
        validateRequirementExists(workspaceId, childId);

        requirementRepository.addChild(workspaceId, parentId, childId);
    }

    /**
     * Add a trace relationship between requirements.
     */
    @Transactional
    public void addTrace(String workspaceId, String sourceId, String targetId) {
        log.info("Adding trace: {} -> {} in workspace {}", sourceId, targetId, workspaceId);
        validateWorkspaceExists(workspaceId);
        validateRequirementExists(workspaceId, sourceId);
        validateRequirementExists(workspaceId, targetId);

        requirementRepository.addTrace(workspaceId, sourceId, targetId);
    }

    /**
     * Get dependencies of a requirement.
     */
    @Transactional(readOnly = true)
    public List<Requirement> getDependencies(String workspaceId, String requirementId) {
        log.debug("Fetching dependencies of {} in workspace {}", requirementId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return requirementRepository.findDependencies(workspaceId, requirementId);
    }

    /**
     * Get requirements that depend on a specific requirement.
     */
    @Transactional(readOnly = true)
    public List<Requirement> getDependentRequirements(String workspaceId, String requirementId) {
        log.debug("Fetching dependent requirements of {} in workspace {}", requirementId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return requirementRepository.findDependentRequirements(workspaceId, requirementId);
    }

    /**
     * Get child requirements of a parent.
     */
    @Transactional(readOnly = true)
    public List<Requirement> getChildren(String workspaceId, String parentId) {
        log.debug("Fetching children of {} in workspace {}", parentId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return requirementRepository.findChildren(workspaceId, parentId);
    }

    /**
     * Get traced requirements.
     */
    @Transactional(readOnly = true)
    public List<Requirement> getTracedRequirements(String workspaceId, String requirementId) {
        log.debug("Fetching traced requirements of {} in workspace {}", requirementId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return requirementRepository.findTracedRequirements(workspaceId, requirementId);
    }

    /**
     * Get traceability data for a requirement.
     */
    @Transactional(readOnly = true)
    public Map<String, Object> getTraceability(String workspaceId, String requirementId) {
        log.debug("Fetching traceability for {} in workspace {}", requirementId, workspaceId);
        validateWorkspaceExists(workspaceId);

        Requirement requirement = requirementRepository.findByWorkspaceIdAndId(workspaceId, requirementId)
                .orElseThrow(() -> new IllegalArgumentException("Requirement not found: " + requirementId));

        List<Requirement> dependencies = requirementRepository.findDependencies(workspaceId, requirementId);
        List<Requirement> dependents = requirementRepository.findDependentRequirements(workspaceId, requirementId);
        List<Requirement> children = requirementRepository.findChildren(workspaceId, requirementId);
        List<Requirement> traces = requirementRepository.findTracedRequirements(workspaceId, requirementId);

        return Map.of(
                "requirement", requirement,
                "dependencies", dependencies,
                "dependents", dependents,
                "children", children,
                "traces", traces
        );
    }

    /**
     * Get statistics for requirements in a workspace.
     */
    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching requirement statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = requirementRepository.countByWorkspaceId(workspaceId);
        long draft = requirementRepository.countByWorkspaceIdAndStatus(workspaceId, RequirementStatus.DRAFT);
        long approved = requirementRepository.countByWorkspaceIdAndStatus(workspaceId, RequirementStatus.APPROVED);
        long implemented = requirementRepository.countByWorkspaceIdAndStatus(workspaceId, RequirementStatus.IMPLEMENTED);
        long verified = requirementRepository.countByWorkspaceIdAndStatus(workspaceId, RequirementStatus.VERIFIED);

        return Map.of(
                "total", total,
                "byStatus", Map.of(
                        "draft", draft,
                        "approved", approved,
                        "implemented", implemented,
                        "verified", verified
                )
        );
    }

    /**
     * Validate that a workspace exists.
     */
    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    /**
     * Validate that a requirement exists in a workspace.
     */
    private void validateRequirementExists(String workspaceId, String requirementId) {
        if (!requirementRepository.existsByWorkspaceIdAndId(workspaceId, requirementId)) {
            throw new IllegalArgumentException("Requirement not found: " + requirementId);
        }
    }

    /**
     * Generate a unique requirement ID.
     */
    private String generateRequirementId(String workspaceId) {
        long count = requirementRepository.countByWorkspaceId(workspaceId);
        return String.format("REQ-%03d", count + 1);
    }
}
