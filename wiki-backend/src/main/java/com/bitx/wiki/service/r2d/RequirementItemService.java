package com.bitx.wiki.service.r2d;

import com.bitx.wiki.model.business.enums.RequirementStatus;
import com.bitx.wiki.model.business.r2d.RequirementItem;
import com.bitx.wiki.repository.r2d.RequirementItemRepository;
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
 * Service for managing RequirementItem entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class RequirementItemService {

    private static final Logger log = LoggerFactory.getLogger(RequirementItemService.class);

    private final RequirementItemRepository requirementItemRepository;
    private final WorkspaceRepository workspaceRepository;

    public RequirementItemService(RequirementItemRepository requirementItemRepository,
                                  WorkspaceRepository workspaceRepository) {
        this.requirementItemRepository = requirementItemRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<RequirementItem> getAll(String workspaceId) {
        log.debug("Fetching all requirement items for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return requirementItemRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<RequirementItem> getById(String workspaceId, String id) {
        log.debug("Fetching requirement item {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return requirementItemRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<RequirementItem> getByStatus(String workspaceId, RequirementStatus status) {
        log.debug("Fetching requirement items by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return requirementItemRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<RequirementItem> getByRequirementId(String workspaceId, String requirementId) {
        log.debug("Fetching requirement items for requirement {} in workspace {}", requirementId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return requirementItemRepository.findByWorkspaceIdAndRequirementId(workspaceId, requirementId);
    }

    @Transactional(readOnly = true)
    public List<RequirementItem> search(String workspaceId, String query) {
        log.debug("Searching requirement items with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return requirementItemRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public RequirementItem create(String workspaceId, RequirementItem item) {
        log.info("Creating requirement item in workspace {}: {}", workspaceId, item.getName());
        validateWorkspaceExists(workspaceId);

        item.setWorkspaceId(workspaceId);

        if (item.getId() == null || item.getId().isEmpty()) {
            item.setId(generateId(workspaceId));
        } else {
            if (requirementItemRepository.existsByWorkspaceIdAndId(workspaceId, item.getId())) {
                throw new IllegalArgumentException("Requirement item with ID already exists: " + item.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        item.setCreatedAt(now);
        item.setUpdatedAt(now);

        if (item.getStatus() == null) {
            item.setStatus(RequirementStatus.DRAFT);
        }

        return requirementItemRepository.save(item);
    }

    @Transactional
    public RequirementItem update(String workspaceId, String id, RequirementItem updated) {
        log.info("Updating requirement item {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        RequirementItem existing = requirementItemRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Requirement item not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setStatus(updated.getStatus());
        existing.setPriority(updated.getPriority());
        existing.setSequence(updated.getSequence());
        existing.setAcceptanceCriteria(updated.getAcceptanceCriteria());
        existing.setTestable(updated.getTestable());
        existing.setVerified(updated.getVerified());
        existing.setUpdatedAt(LocalDateTime.now());

        return requirementItemRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting requirement item {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!requirementItemRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Requirement item not found: " + id);
        }

        requirementItemRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching requirement item statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = requirementItemRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = requirementItemRepository.countByWorkspaceId(workspaceId);
        return String.format("RI-%03d", count + 1);
    }
}
