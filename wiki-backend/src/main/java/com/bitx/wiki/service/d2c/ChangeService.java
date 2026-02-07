package com.bitx.wiki.service.d2c;

import com.bitx.wiki.model.business.d2c.Change;
import com.bitx.wiki.model.business.enums.ChangeStatus;
import com.bitx.wiki.repository.d2c.ChangeRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class ChangeService {

    private final ChangeRepository changeRepository;

    public ChangeService(ChangeRepository changeRepository) {
        this.changeRepository = changeRepository;
    }

    public List<Change> getAll(String workspaceId) {
        return changeRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<Change> getById(String workspaceId, String id) {
        return changeRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<Change> getByStatus(String workspaceId, ChangeStatus status) {
        return changeRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public List<Change> search(String workspaceId, String query) {
        return changeRepository.searchByQuery(workspaceId, query);
    }

    public Change create(String workspaceId, Change change) {
        change.setId(generateId());
        change.setChangeNumber(generateChangeNumber());
        change.setWorkspaceId(workspaceId);
        change.setCreatedAt(LocalDateTime.now());
        change.setUpdatedAt(LocalDateTime.now());
        change.setRequestedAt(LocalDateTime.now());
        if (change.getStatus() == null) change.setStatus(ChangeStatus.DRAFT);
        return changeRepository.save(change);
    }

    public Optional<Change> update(String workspaceId, String id, Change updates) {
        return changeRepository.findByWorkspaceIdAndId(workspaceId, id).map(existing -> {
            if (updates.getName() != null) existing.setName(updates.getName());
            if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
            if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
            if (updates.getChangeType() != null) existing.setChangeType(updates.getChangeType());
            if (updates.getPriority() != null) existing.setPriority(updates.getPriority());
            if (updates.getRisk() != null) existing.setRisk(updates.getRisk());
            if (updates.getImpact() != null) existing.setImpact(updates.getImpact());
            if (updates.getAssignedTo() != null) existing.setAssignedTo(updates.getAssignedTo());
            if (updates.getScheduledStart() != null) existing.setScheduledStart(updates.getScheduledStart());
            if (updates.getScheduledEnd() != null) existing.setScheduledEnd(updates.getScheduledEnd());
            if (updates.getApprovedBy() != null) existing.setApprovedBy(updates.getApprovedBy());
            if (updates.getApprovedAt() != null) existing.setApprovedAt(updates.getApprovedAt());
            if (updates.getRollbackPlan() != null) existing.setRollbackPlan(updates.getRollbackPlan());
            if (updates.getTags() != null) existing.setTags(updates.getTags());
            existing.setUpdatedAt(LocalDateTime.now());
            existing.setUpdatedBy(updates.getUpdatedBy());
            return changeRepository.save(existing);
        });
    }

    public boolean delete(String workspaceId, String id) {
        if (changeRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            changeRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", changeRepository.countByWorkspaceId(workspaceId));
        for (ChangeStatus status : ChangeStatus.values()) {
            stats.put(status.name().toLowerCase(), changeRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "CHG-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private String generateChangeNumber() {
        return "CHG" + System.currentTimeMillis();
    }
}
