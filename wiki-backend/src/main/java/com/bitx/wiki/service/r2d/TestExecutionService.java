package com.bitx.wiki.service.r2d;

import com.bitx.wiki.model.business.enums.TestExecutionStatus;
import com.bitx.wiki.model.business.r2d.TestExecution;
import com.bitx.wiki.repository.r2d.TestExecutionRepository;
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
 * Service for managing TestExecution entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class TestExecutionService {

    private static final Logger log = LoggerFactory.getLogger(TestExecutionService.class);

    private final TestExecutionRepository testExecutionRepository;
    private final WorkspaceRepository workspaceRepository;

    public TestExecutionService(TestExecutionRepository testExecutionRepository,
                                 WorkspaceRepository workspaceRepository) {
        this.testExecutionRepository = testExecutionRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<TestExecution> getAll(String workspaceId) {
        log.debug("Fetching all test executions for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return testExecutionRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<TestExecution> getById(String workspaceId, String id) {
        log.debug("Fetching test execution {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return testExecutionRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<TestExecution> getByStatus(String workspaceId, TestExecutionStatus status) {
        log.debug("Fetching test executions by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return testExecutionRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<TestExecution> getByTestCaseId(String workspaceId, String testCaseId) {
        log.debug("Fetching test executions for test case {} in workspace {}", testCaseId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return testExecutionRepository.findByWorkspaceIdAndTestCaseId(workspaceId, testCaseId);
    }

    @Transactional(readOnly = true)
    public List<TestExecution> getByBuildId(String workspaceId, String buildId) {
        log.debug("Fetching test executions for build {} in workspace {}", buildId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return testExecutionRepository.findByWorkspaceIdAndBuildId(workspaceId, buildId);
    }

    @Transactional(readOnly = true)
    public List<TestExecution> getByReleaseId(String workspaceId, String releaseId) {
        log.debug("Fetching test executions for release {} in workspace {}", releaseId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return testExecutionRepository.findByWorkspaceIdAndReleaseId(workspaceId, releaseId);
    }

    @Transactional(readOnly = true)
    public List<TestExecution> search(String workspaceId, String query) {
        log.debug("Searching test executions with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return testExecutionRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public TestExecution create(String workspaceId, TestExecution execution) {
        log.info("Creating test execution in workspace {}: {}", workspaceId, execution.getName());
        validateWorkspaceExists(workspaceId);

        execution.setWorkspaceId(workspaceId);

        if (execution.getId() == null || execution.getId().isEmpty()) {
            execution.setId(generateId(workspaceId));
        } else {
            if (testExecutionRepository.existsByWorkspaceIdAndId(workspaceId, execution.getId())) {
                throw new IllegalArgumentException("Test execution with ID already exists: " + execution.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        execution.setCreatedAt(now);
        execution.setUpdatedAt(now);

        if (execution.getStatus() == null) {
            execution.setStatus(TestExecutionStatus.PENDING);
        }

        return testExecutionRepository.save(execution);
    }

    @Transactional
    public TestExecution update(String workspaceId, String id, TestExecution updated) {
        log.info("Updating test execution {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        TestExecution existing = testExecutionRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Test execution not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setStatus(updated.getStatus());
        existing.setExecutedBy(updated.getExecutedBy());
        existing.setExecutedAt(updated.getExecutedAt());
        existing.setStartedAt(updated.getStartedAt());
        existing.setCompletedAt(updated.getCompletedAt());
        existing.setDuration(updated.getDuration());
        existing.setActualResult(updated.getActualResult());
        existing.setComments(updated.getComments());
        existing.setLogs(updated.getLogs());
        existing.setScreenshots(updated.getScreenshots());
        existing.setAutomated(updated.getAutomated());
        existing.setPipelineUrl(updated.getPipelineUrl());
        existing.setTestCaseId(updated.getTestCaseId());
        existing.setBuildId(updated.getBuildId());
        existing.setEnvironmentId(updated.getEnvironmentId());
        existing.setReleaseId(updated.getReleaseId());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());

        return testExecutionRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting test execution {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!testExecutionRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Test execution not found: " + id);
        }

        testExecutionRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching test execution statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = testExecutionRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = testExecutionRepository.countByWorkspaceId(workspaceId);
        return String.format("TE-%03d", count + 1);
    }
}
