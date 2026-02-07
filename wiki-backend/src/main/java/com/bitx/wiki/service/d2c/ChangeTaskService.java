package com.bitx.wiki.service.d2c;

import com.bitx.wiki.model.business.d2c.ChangeTask;
import com.bitx.wiki.model.business.enums.ChangeTaskStatus;
import com.bitx.wiki.repository.d2c.ChangeTaskRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class ChangeTaskService {

    private final ChangeTaskRepository changeTaskRepository;

    public ChangeTaskService(ChangeTaskRepository changeTaskRepository) {
        this.changeTaskRepository = changeTaskRepository;
    }

    public List<ChangeTask> getAll(String workspaceId) {
        return changeTaskRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<ChangeTask> getById(String workspaceId, String id) {
        return changeTaskRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<ChangeTask> getByStatus(String workspaceId, ChangeTaskStatus status) {
        return changeTaskRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public List<ChangeTask> getByChangeId(String workspaceId, String changeId) {
        return changeTaskRepository.findByWorkspaceIdAndChangeId(workspaceId, changeId);
    }

    public List<ChangeTask> search(String workspaceId, String query) {
        return changeTaskRepository.searchByQuery(workspaceId, query);
    }

    public ChangeTask create(String workspaceId, ChangeTask changeTask) {
        changeTask.setId(generateId());
        changeTask.setTaskNumber(generateTaskNumber());
        changeTask.setWorkspaceId(workspaceId);
        changeTask.setCreatedAt(LocalDateTime.now());
        changeTask.setUpdatedAt(LocalDateTime.now());
        if (changeTask.getStatus() == null) changeTask.setStatus(ChangeTaskStatus.PENDING);
        return changeTaskRepository.save(changeTask);
    }

    public Optional<ChangeTask> update(String workspaceId, String id, ChangeTask updates) {
        return changeTaskRepository.findByWorkspaceIdAndId(workspaceId, id).map(existing -> {
            if (updates.getName() != null) existing.setName(updates.getName());
            if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
            if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
            if (updates.getTaskType() != null) existing.setTaskType(updates.getTaskType());
            if (updates.getSequence() != null) existing.setSequence(updates.getSequence());
            if (updates.getAssignedTo() != null) existing.setAssignedTo(updates.getAssignedTo());
            if (updates.getPlannedStart() != null) existing.setPlannedStart(updates.getPlannedStart());
            if (updates.getPlannedEnd() != null) existing.setPlannedEnd(updates.getPlannedEnd());
            if (updates.getActualStart() != null) existing.setActualStart(updates.getActualStart());
            if (updates.getActualEnd() != null) existing.setActualEnd(updates.getActualEnd());
            if (updates.getCompletionNotes() != null) existing.setCompletionNotes(updates.getCompletionNotes());
            if (updates.getTags() != null) existing.setTags(updates.getTags());
            existing.setUpdatedAt(LocalDateTime.now());
            existing.setUpdatedBy(updates.getUpdatedBy());
            return changeTaskRepository.save(existing);
        });
    }

    public boolean delete(String workspaceId, String id) {
        if (changeTaskRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            changeTaskRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", changeTaskRepository.countByWorkspaceId(workspaceId));
        for (ChangeTaskStatus status : ChangeTaskStatus.values()) {
            stats.put(status.name().toLowerCase(), changeTaskRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "CTSK-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private String generateTaskNumber() {
        return "CTSK" + System.currentTimeMillis();
    }
}
