package com.bitx.wiki.service.d2c;

import com.bitx.wiki.model.business.d2c.Workaround;
import com.bitx.wiki.model.business.enums.WorkaroundStatus;
import com.bitx.wiki.repository.d2c.WorkaroundRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class WorkaroundService {

    private final WorkaroundRepository workaroundRepository;

    public WorkaroundService(WorkaroundRepository workaroundRepository) {
        this.workaroundRepository = workaroundRepository;
    }

    public List<Workaround> getAll(String workspaceId) {
        return workaroundRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<Workaround> getById(String workspaceId, String id) {
        return workaroundRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<Workaround> getByStatus(String workspaceId, WorkaroundStatus status) {
        return workaroundRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public List<Workaround> getByKnownErrorId(String workspaceId, String knownErrorId) {
        return workaroundRepository.findByWorkspaceIdAndKnownErrorId(workspaceId, knownErrorId);
    }

    public List<Workaround> search(String workspaceId, String query) {
        return workaroundRepository.searchByQuery(workspaceId, query);
    }

    public Workaround create(String workspaceId, Workaround workaround) {
        workaround.setId(generateId());
        workaround.setWorkaroundNumber(generateWorkaroundNumber());
        workaround.setWorkspaceId(workspaceId);
        workaround.setCreatedAt(LocalDateTime.now());
        workaround.setUpdatedAt(LocalDateTime.now());
        if (workaround.getStatus() == null) workaround.setStatus(WorkaroundStatus.DRAFT);
        return workaroundRepository.save(workaround);
    }

    public Optional<Workaround> update(String workspaceId, String id, Workaround updates) {
        return workaroundRepository.findByWorkspaceIdAndId(workspaceId, id).map(existing -> {
            if (updates.getName() != null) existing.setName(updates.getName());
            if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
            if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
            if (updates.getSymptoms() != null) existing.setSymptoms(updates.getSymptoms());
            if (updates.getSteps() != null) existing.setSteps(updates.getSteps());
            if (updates.getExpectedOutcome() != null) existing.setExpectedOutcome(updates.getExpectedOutcome());
            if (updates.getLimitations() != null) existing.setLimitations(updates.getLimitations());
            if (updates.getRiskLevel() != null) existing.setRiskLevel(updates.getRiskLevel());
            if (updates.getVerifiedBy() != null) existing.setVerifiedBy(updates.getVerifiedBy());
            if (updates.getVerifiedAt() != null) existing.setVerifiedAt(updates.getVerifiedAt());
            if (updates.getTags() != null) existing.setTags(updates.getTags());
            existing.setUpdatedAt(LocalDateTime.now());
            existing.setUpdatedBy(updates.getUpdatedBy());
            return workaroundRepository.save(existing);
        });
    }

    public boolean delete(String workspaceId, String id) {
        if (workaroundRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            workaroundRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", workaroundRepository.countByWorkspaceId(workspaceId));
        for (WorkaroundStatus status : WorkaroundStatus.values()) {
            stats.put(status.name().toLowerCase(), workaroundRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "WA-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private String generateWorkaroundNumber() {
        return "WA" + System.currentTimeMillis();
    }
}
