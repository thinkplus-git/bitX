package com.bitx.wiki.service;

import com.bitx.wiki.model.business.d2c.Problem;
import com.bitx.wiki.model.business.enums.Priority;
import com.bitx.wiki.model.business.enums.ProblemStatus;
import com.bitx.wiki.repository.ProblemRepository;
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
 * Service for managing Problem entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class ProblemService {

    private static final Logger log = LoggerFactory.getLogger(ProblemService.class);

    private final ProblemRepository problemRepository;
    private final WorkspaceRepository workspaceRepository;

    public ProblemService(ProblemRepository problemRepository,
                          WorkspaceRepository workspaceRepository) {
        this.problemRepository = problemRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<Problem> getAllProblems(String workspaceId) {
        log.debug("Fetching all problems for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return problemRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<Problem> getProblemById(String workspaceId, String id) {
        log.debug("Fetching problem {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return problemRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<Problem> getProblemsByStatus(String workspaceId, ProblemStatus status) {
        log.debug("Fetching problems by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return problemRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<Problem> searchProblems(String workspaceId, String query) {
        log.debug("Searching problems with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return problemRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public Problem createProblem(String workspaceId, Problem problem) {
        log.info("Creating problem in workspace {}: {}", workspaceId, problem.getTitle());
        validateWorkspaceExists(workspaceId);

        problem.setWorkspaceId(workspaceId);

        if (problem.getId() == null || problem.getId().isEmpty()) {
            problem.setId(generateProblemId(workspaceId));
        } else {
            if (problemRepository.existsByWorkspaceIdAndId(workspaceId, problem.getId())) {
                throw new IllegalArgumentException("Problem with ID already exists: " + problem.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        problem.setCreatedAt(now);
        problem.setUpdatedAt(now);

        if (problem.getStatus() == null) {
            problem.setStatus(ProblemStatus.NEW);
        }
        if (problem.getPriority() == null) {
            problem.setPriority(Priority.MEDIUM);
        }

        return problemRepository.save(problem);
    }

    @Transactional
    public Problem updateProblem(String workspaceId, String id, Problem updatedProblem) {
        log.info("Updating problem {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        Problem existing = problemRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Problem not found: " + id));

        existing.setTitle(updatedProblem.getTitle());
        existing.setDescription(updatedProblem.getDescription());
        existing.setStatus(updatedProblem.getStatus());
        existing.setPriority(updatedProblem.getPriority());
        existing.setAssignee(updatedProblem.getAssignee());
        existing.setRootCause(updatedProblem.getRootCause());
        existing.setWorkaround(updatedProblem.getWorkaround());
        existing.setAffectedService(updatedProblem.getAffectedService());
        existing.setDigitalProductId(updatedProblem.getDigitalProductId());
        existing.setCategory(updatedProblem.getCategory());
        existing.setKnownErrorId(updatedProblem.getKnownErrorId());
        existing.setUpdatedAt(LocalDateTime.now());

        if (updatedProblem.getStatus() == ProblemStatus.RESOLVED && existing.getResolvedAt() == null) {
            existing.setResolvedAt(LocalDateTime.now());
        }

        return problemRepository.save(existing);
    }

    @Transactional
    public void deleteProblem(String workspaceId, String id) {
        log.info("Deleting problem {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!problemRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Problem not found: " + id);
        }

        problemRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching problem statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = problemRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateProblemId(String workspaceId) {
        long count = problemRepository.countByWorkspaceId(workspaceId);
        return String.format("PRB-%03d", count + 1);
    }
}
