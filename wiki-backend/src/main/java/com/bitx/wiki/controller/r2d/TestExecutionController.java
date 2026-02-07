package com.bitx.wiki.controller.r2d;

import com.bitx.wiki.model.business.enums.TestExecutionStatus;
import com.bitx.wiki.model.business.r2d.TestExecution;
import com.bitx.wiki.service.r2d.TestExecutionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for TestExecution entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2d/test-executions")
public class TestExecutionController {

    private static final Logger log = LoggerFactory.getLogger(TestExecutionController.class);

    private final TestExecutionService testExecutionService;

    public TestExecutionController(TestExecutionService testExecutionService) {
        this.testExecutionService = testExecutionService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) TestExecutionStatus status,
            @RequestParam(required = false) String q) {
        log.info("GET /api/workspaces/{}/r2d/test-executions - fetching", workspaceId);
        try {
            List<TestExecution> items;
            if (q != null && !q.trim().isEmpty()) {
                items = testExecutionService.search(workspaceId, q);
            } else if (status != null) {
                items = testExecutionService.getByStatus(workspaceId, status);
            } else {
                items = testExecutionService.getAll(workspaceId);
            }
            return ResponseEntity.ok(items);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch test executions: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/r2d/test-executions/{} - fetching", workspaceId, id);
        try {
            return testExecutionService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch test execution: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        log.info("GET /api/workspaces/{}/r2d/test-executions/stats - fetching statistics", workspaceId);
        try {
            Map<String, Object> stats = testExecutionService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch statistics: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody TestExecution execution) {
        log.info("POST /api/workspaces/{}/r2d/test-executions - creating: {}", workspaceId, execution.getName());
        try {
            TestExecution created = testExecutionService.create(workspaceId, execution);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create test execution: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody TestExecution execution) {
        log.info("PUT /api/workspaces/{}/r2d/test-executions/{} - updating", workspaceId, id);
        try {
            TestExecution updated = testExecutionService.update(workspaceId, id, execution);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update test execution: {}", e.getMessage());
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("DELETE /api/workspaces/{}/r2d/test-executions/{} - deleting", workspaceId, id);
        try {
            testExecutionService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete test execution: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
