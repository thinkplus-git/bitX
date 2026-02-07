package com.bitx.wiki.service.d2c;

import com.bitx.wiki.model.business.d2c.Runbook;
import com.bitx.wiki.model.business.enums.RunbookStatus;
import com.bitx.wiki.repository.d2c.RunbookRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class RunbookService {

    private final RunbookRepository runbookRepository;

    public RunbookService(RunbookRepository runbookRepository) {
        this.runbookRepository = runbookRepository;
    }

    public List<Runbook> getAll(String workspaceId) {
        return runbookRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<Runbook> getById(String workspaceId, String id) {
        return runbookRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<Runbook> getByStatus(String workspaceId, RunbookStatus status) {
        return runbookRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public List<Runbook> search(String workspaceId, String query) {
        return runbookRepository.searchByQuery(workspaceId, query);
    }

    public Runbook create(String workspaceId, Runbook runbook) {
        runbook.setId(generateId());
        runbook.setRunbookNumber(generateRunbookNumber());
        runbook.setWorkspaceId(workspaceId);
        runbook.setCreatedAt(LocalDateTime.now());
        runbook.setUpdatedAt(LocalDateTime.now());
        if (runbook.getStatus() == null) runbook.setStatus(RunbookStatus.DRAFT);
        return runbookRepository.save(runbook);
    }

    public Optional<Runbook> update(String workspaceId, String id, Runbook updates) {
        return runbookRepository.findByWorkspaceIdAndId(workspaceId, id).map(existing -> {
            if (updates.getName() != null) existing.setName(updates.getName());
            if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
            if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
            if (updates.getRunbookType() != null) existing.setRunbookType(updates.getRunbookType());
            if (updates.getCategory() != null) existing.setCategory(updates.getCategory());
            if (updates.getVersion() != null) existing.setVersion(updates.getVersion());
            if (updates.getSteps() != null) existing.setSteps(updates.getSteps());
            if (updates.getPrerequisites() != null) existing.setPrerequisites(updates.getPrerequisites());
            if (updates.getExpectedOutcome() != null) existing.setExpectedOutcome(updates.getExpectedOutcome());
            if (updates.getApprovedBy() != null) existing.setApprovedBy(updates.getApprovedBy());
            if (updates.getTags() != null) existing.setTags(updates.getTags());
            existing.setUpdatedAt(LocalDateTime.now());
            existing.setUpdatedBy(updates.getUpdatedBy());
            return runbookRepository.save(existing);
        });
    }

    public boolean delete(String workspaceId, String id) {
        if (runbookRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            runbookRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", runbookRepository.countByWorkspaceId(workspaceId));
        for (RunbookStatus status : RunbookStatus.values()) {
            stats.put(status.name().toLowerCase(), runbookRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "RB-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private String generateRunbookNumber() {
        return "RB" + System.currentTimeMillis();
    }
}
