package com.bitx.wiki.service.r2d;

import com.bitx.wiki.model.business.enums.TestCaseStatus;
import com.bitx.wiki.model.business.r2d.TestCase;
import com.bitx.wiki.repository.r2d.TestCaseRepository;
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
 * Service for managing TestCase entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class TestCaseService {

    private static final Logger log = LoggerFactory.getLogger(TestCaseService.class);

    private final TestCaseRepository testCaseRepository;
    private final WorkspaceRepository workspaceRepository;

    public TestCaseService(TestCaseRepository testCaseRepository,
                           WorkspaceRepository workspaceRepository) {
        this.testCaseRepository = testCaseRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<TestCase> getAll(String workspaceId) {
        log.debug("Fetching all test cases for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return testCaseRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<TestCase> getById(String workspaceId, String id) {
        log.debug("Fetching test case {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return testCaseRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<TestCase> getByStatus(String workspaceId, TestCaseStatus status) {
        log.debug("Fetching test cases by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return testCaseRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<TestCase> getByRequirementId(String workspaceId, String requirementId) {
        log.debug("Fetching test cases for requirement {} in workspace {}", requirementId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return testCaseRepository.findByWorkspaceIdAndRequirementId(workspaceId, requirementId);
    }

    @Transactional(readOnly = true)
    public List<TestCase> getByDigitalProductId(String workspaceId, String digitalProductId) {
        log.debug("Fetching test cases for digital product {} in workspace {}", digitalProductId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return testCaseRepository.findByWorkspaceIdAndDigitalProductId(workspaceId, digitalProductId);
    }

    @Transactional(readOnly = true)
    public List<TestCase> search(String workspaceId, String query) {
        log.debug("Searching test cases with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return testCaseRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public TestCase create(String workspaceId, TestCase testCase) {
        log.info("Creating test case in workspace {}: {}", workspaceId, testCase.getName());
        validateWorkspaceExists(workspaceId);

        testCase.setWorkspaceId(workspaceId);

        if (testCase.getId() == null || testCase.getId().isEmpty()) {
            testCase.setId(generateId(workspaceId));
        } else {
            if (testCaseRepository.existsByWorkspaceIdAndId(workspaceId, testCase.getId())) {
                throw new IllegalArgumentException("Test case with ID already exists: " + testCase.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        testCase.setCreatedAt(now);
        testCase.setUpdatedAt(now);

        if (testCase.getStatus() == null) {
            testCase.setStatus(TestCaseStatus.DRAFT);
        }

        return testCaseRepository.save(testCase);
    }

    @Transactional
    public TestCase update(String workspaceId, String id, TestCase updated) {
        log.info("Updating test case {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        TestCase existing = testCaseRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Test case not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setStatus(updated.getStatus());
        existing.setPriority(updated.getPriority());
        existing.setType(updated.getType());
        existing.setCategory(updated.getCategory());
        existing.setPreconditions(updated.getPreconditions());
        existing.setTestSteps(updated.getTestSteps());
        existing.setExpectedResult(updated.getExpectedResult());
        existing.setTestData(updated.getTestData());
        existing.setAutomated(updated.getAutomated());
        existing.setAutomationScript(updated.getAutomationScript());
        existing.setEstimatedDuration(updated.getEstimatedDuration());
        existing.setAuthor(updated.getAuthor());
        existing.setReviewer(updated.getReviewer());
        existing.setLastExecutedAt(updated.getLastExecutedAt());
        existing.setLastResult(updated.getLastResult());
        existing.setRequirementId(updated.getRequirementId());
        existing.setDigitalProductId(updated.getDigitalProductId());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());

        return testCaseRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting test case {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!testCaseRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Test case not found: " + id);
        }

        testCaseRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching test case statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = testCaseRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = testCaseRepository.countByWorkspaceId(workspaceId);
        return String.format("TC-%03d", count + 1);
    }
}
