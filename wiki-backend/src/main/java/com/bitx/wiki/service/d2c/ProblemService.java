package com.bitx.wiki.service.d2c;

import com.bitx.wiki.model.business.d2c.Problem;
import com.bitx.wiki.model.business.enums.ProblemStatus;
import com.bitx.wiki.repository.d2c.ProblemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class ProblemService {

    private final ProblemRepository problemRepository;

    public ProblemService(ProblemRepository problemRepository) {
        this.problemRepository = problemRepository;
    }

    public List<Problem> getAll(String workspaceId) {
        return problemRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<Problem> getById(String workspaceId, String id) {
        return problemRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<Problem> getByStatus(String workspaceId, ProblemStatus status) {
        return problemRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public List<Problem> search(String workspaceId, String query) {
        return problemRepository.searchByQuery(workspaceId, query);
    }

    public Problem create(String workspaceId, Problem problem) {
        problem.setId(generateId());
        problem.setProblemNumber(generateProblemNumber());
        problem.setWorkspaceId(workspaceId);
        problem.setCreatedAt(LocalDateTime.now());
        problem.setUpdatedAt(LocalDateTime.now());
        if (problem.getStatus() == null) problem.setStatus(ProblemStatus.NEW);
        return problemRepository.save(problem);
    }

    public Optional<Problem> update(String workspaceId, String id, Problem updates) {
        return problemRepository.findByWorkspaceIdAndId(workspaceId, id).map(existing -> {
            if (updates.getName() != null) existing.setName(updates.getName());
            if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
            if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
            if (updates.getPriority() != null) existing.setPriority(updates.getPriority());
            if (updates.getImpact() != null) existing.setImpact(updates.getImpact());
            if (updates.getCategory() != null) existing.setCategory(updates.getCategory());
            if (updates.getRootCause() != null) existing.setRootCause(updates.getRootCause());
            if (updates.getRootCauseIdentifiedAt() != null) existing.setRootCauseIdentifiedAt(updates.getRootCauseIdentifiedAt());
            if (updates.getAssignedTo() != null) existing.setAssignedTo(updates.getAssignedTo());
            if (updates.getSolution() != null) existing.setSolution(updates.getSolution());
            if (updates.getWorkaroundAvailable() != null) existing.setWorkaroundAvailable(updates.getWorkaroundAvailable());
            if (updates.getTags() != null) existing.setTags(updates.getTags());
            existing.setUpdatedAt(LocalDateTime.now());
            existing.setUpdatedBy(updates.getUpdatedBy());
            return problemRepository.save(existing);
        });
    }

    public boolean delete(String workspaceId, String id) {
        if (problemRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            problemRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", problemRepository.countByWorkspaceId(workspaceId));
        for (ProblemStatus status : ProblemStatus.values()) {
            stats.put(status.name().toLowerCase(), problemRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "PRB-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private String generateProblemNumber() {
        return "PRB" + System.currentTimeMillis();
    }
}
