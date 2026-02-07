package com.bitx.wiki.service.d2c;

import com.bitx.wiki.model.business.d2c.KnownError;
import com.bitx.wiki.model.business.enums.KnownErrorStatus;
import com.bitx.wiki.repository.d2c.KnownErrorRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class KnownErrorService {

    private final KnownErrorRepository knownErrorRepository;

    public KnownErrorService(KnownErrorRepository knownErrorRepository) {
        this.knownErrorRepository = knownErrorRepository;
    }

    public List<KnownError> getAll(String workspaceId) {
        return knownErrorRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<KnownError> getById(String workspaceId, String id) {
        return knownErrorRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<KnownError> getByStatus(String workspaceId, KnownErrorStatus status) {
        return knownErrorRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public List<KnownError> search(String workspaceId, String query) {
        return knownErrorRepository.searchByQuery(workspaceId, query);
    }

    public KnownError create(String workspaceId, KnownError knownError) {
        knownError.setId(generateId());
        knownError.setErrorNumber(generateErrorNumber());
        knownError.setWorkspaceId(workspaceId);
        knownError.setCreatedAt(LocalDateTime.now());
        knownError.setUpdatedAt(LocalDateTime.now());
        if (knownError.getStatus() == null) knownError.setStatus(KnownErrorStatus.DRAFT);
        return knownErrorRepository.save(knownError);
    }

    public Optional<KnownError> update(String workspaceId, String id, KnownError updates) {
        return knownErrorRepository.findByWorkspaceIdAndId(workspaceId, id).map(existing -> {
            if (updates.getName() != null) existing.setName(updates.getName());
            if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
            if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
            if (updates.getRootCause() != null) existing.setRootCause(updates.getRootCause());
            if (updates.getSymptoms() != null) existing.setSymptoms(updates.getSymptoms());
            if (updates.getWorkaroundDescription() != null) existing.setWorkaroundDescription(updates.getWorkaroundDescription());
            if (updates.getPermanentSolution() != null) existing.setPermanentSolution(updates.getPermanentSolution());
            if (updates.getPublishedAt() != null) existing.setPublishedAt(updates.getPublishedAt());
            if (updates.getTags() != null) existing.setTags(updates.getTags());
            existing.setUpdatedAt(LocalDateTime.now());
            existing.setUpdatedBy(updates.getUpdatedBy());
            return knownErrorRepository.save(existing);
        });
    }

    public boolean delete(String workspaceId, String id) {
        if (knownErrorRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            knownErrorRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", knownErrorRepository.countByWorkspaceId(workspaceId));
        for (KnownErrorStatus status : KnownErrorStatus.values()) {
            stats.put(status.name().toLowerCase(), knownErrorRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "KE-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private String generateErrorNumber() {
        return "KE" + System.currentTimeMillis();
    }
}
