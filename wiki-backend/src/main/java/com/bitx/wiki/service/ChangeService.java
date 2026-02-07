package com.bitx.wiki.service;

import com.bitx.wiki.model.business.d2c.Change;
import com.bitx.wiki.model.business.enums.ChangeStatus;
import com.bitx.wiki.model.business.enums.ChangeType;
import com.bitx.wiki.model.business.enums.Priority;
import com.bitx.wiki.repository.ChangeRepository;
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
 * Service for managing Change entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class ChangeService {

    private static final Logger log = LoggerFactory.getLogger(ChangeService.class);

    private final ChangeRepository changeRepository;
    private final WorkspaceRepository workspaceRepository;

    public ChangeService(ChangeRepository changeRepository,
                         WorkspaceRepository workspaceRepository) {
        this.changeRepository = changeRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<Change> getAllChanges(String workspaceId) {
        log.debug("Fetching all changes for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return changeRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<Change> getChangeById(String workspaceId, String id) {
        log.debug("Fetching change {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return changeRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<Change> getChangesByStatus(String workspaceId, ChangeStatus status) {
        log.debug("Fetching changes by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return changeRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<Change> getChangesByType(String workspaceId, ChangeType type) {
        log.debug("Fetching changes by type {} in workspace {}", type, workspaceId);
        validateWorkspaceExists(workspaceId);
        return changeRepository.findByWorkspaceIdAndType(workspaceId, type);
    }

    @Transactional(readOnly = true)
    public List<Change> searchChanges(String workspaceId, String query) {
        log.debug("Searching changes with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return changeRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public Change createChange(String workspaceId, Change change) {
        log.info("Creating change in workspace {}: {}", workspaceId, change.getTitle());
        validateWorkspaceExists(workspaceId);

        change.setWorkspaceId(workspaceId);

        if (change.getId() == null || change.getId().isEmpty()) {
            change.setId(generateChangeId(workspaceId));
        } else {
            if (changeRepository.existsByWorkspaceIdAndId(workspaceId, change.getId())) {
                throw new IllegalArgumentException("Change with ID already exists: " + change.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        change.setCreatedAt(now);
        change.setUpdatedAt(now);

        if (change.getType() == null) {
            change.setType(ChangeType.NORMAL);
        }
        if (change.getStatus() == null) {
            change.setStatus(ChangeStatus.DRAFT);
        }
        if (change.getPriority() == null) {
            change.setPriority(Priority.MEDIUM);
        }

        return changeRepository.save(change);
    }

    @Transactional
    public Change updateChange(String workspaceId, String id, Change updatedChange) {
        log.info("Updating change {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        Change existing = changeRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Change not found: " + id));

        existing.setTitle(updatedChange.getTitle());
        existing.setDescription(updatedChange.getDescription());
        existing.setType(updatedChange.getType());
        existing.setStatus(updatedChange.getStatus());
        existing.setPriority(updatedChange.getPriority());
        existing.setAssignee(updatedChange.getAssignee());
        existing.setApprover(updatedChange.getApprover());
        existing.setAffectedService(updatedChange.getAffectedService());
        existing.setDigitalProductId(updatedChange.getDigitalProductId());
        existing.setJustification(updatedChange.getJustification());
        existing.setRiskAssessment(updatedChange.getRiskAssessment());
        existing.setBackoutPlan(updatedChange.getBackoutPlan());
        existing.setImplementationPlan(updatedChange.getImplementationPlan());
        existing.setScheduledStart(updatedChange.getScheduledStart());
        existing.setScheduledEnd(updatedChange.getScheduledEnd());
        existing.setActualStart(updatedChange.getActualStart());
        existing.setActualEnd(updatedChange.getActualEnd());
        existing.setCategory(updatedChange.getCategory());
        existing.setUpdatedAt(LocalDateTime.now());

        return changeRepository.save(existing);
    }

    @Transactional
    public void deleteChange(String workspaceId, String id) {
        log.info("Deleting change {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!changeRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Change not found: " + id);
        }

        changeRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching change statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = changeRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateChangeId(String workspaceId) {
        long count = changeRepository.countByWorkspaceId(workspaceId);
        return String.format("CHG-%03d", count + 1);
    }
}
