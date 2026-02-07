package com.bitx.wiki.controller.r2d;

import com.bitx.wiki.model.business.enums.TestCaseStatus;
import com.bitx.wiki.model.business.r2d.TestCase;
import com.bitx.wiki.service.r2d.TestCaseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for TestCase entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2d/test-cases")
public class TestCaseController {

    private static final Logger log = LoggerFactory.getLogger(TestCaseController.class);

    private final TestCaseService testCaseService;

    public TestCaseController(TestCaseService testCaseService) {
        this.testCaseService = testCaseService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) TestCaseStatus status,
            @RequestParam(required = false) String q) {
        log.info("GET /api/workspaces/{}/r2d/test-cases - fetching", workspaceId);
        try {
            List<TestCase> items;
            if (q != null && !q.trim().isEmpty()) {
                items = testCaseService.search(workspaceId, q);
            } else if (status != null) {
                items = testCaseService.getByStatus(workspaceId, status);
            } else {
                items = testCaseService.getAll(workspaceId);
            }
            return ResponseEntity.ok(items);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch test cases: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/r2d/test-cases/{} - fetching", workspaceId, id);
        try {
            return testCaseService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch test case: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        log.info("GET /api/workspaces/{}/r2d/test-cases/stats - fetching statistics", workspaceId);
        try {
            Map<String, Object> stats = testCaseService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch statistics: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody TestCase testCase) {
        log.info("POST /api/workspaces/{}/r2d/test-cases - creating: {}", workspaceId, testCase.getName());
        try {
            TestCase created = testCaseService.create(workspaceId, testCase);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create test case: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody TestCase testCase) {
        log.info("PUT /api/workspaces/{}/r2d/test-cases/{} - updating", workspaceId, id);
        try {
            TestCase updated = testCaseService.update(workspaceId, id, testCase);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update test case: {}", e.getMessage());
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
        log.info("DELETE /api/workspaces/{}/r2d/test-cases/{} - deleting", workspaceId, id);
        try {
            testCaseService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete test case: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
