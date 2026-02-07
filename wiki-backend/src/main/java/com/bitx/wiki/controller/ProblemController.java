package com.bitx.wiki.controller;

import com.bitx.wiki.model.business.d2c.Problem;
import com.bitx.wiki.model.business.enums.ProblemStatus;
import com.bitx.wiki.service.ProblemService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for Problem entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/problems")
public class ProblemController {

    private static final Logger log = LoggerFactory.getLogger(ProblemController.class);

    private final ProblemService problemService;

    public ProblemController(ProblemService problemService) {
        this.problemService = problemService;
    }

    @GetMapping
    public ResponseEntity<?> getAllProblems(
            @PathVariable String workspaceId,
            @RequestParam(required = false) ProblemStatus status,
            @RequestParam(required = false) String q) {
        log.info("GET /api/workspaces/{}/problems - fetching", workspaceId);
        try {
            List<Problem> problems;
            if (q != null && !q.trim().isEmpty()) {
                problems = problemService.searchProblems(workspaceId, q);
            } else if (status != null) {
                problems = problemService.getProblemsByStatus(workspaceId, status);
            } else {
                problems = problemService.getAllProblems(workspaceId);
            }
            return ResponseEntity.ok(problems);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch problems: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getProblemById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/problems/{} - fetching", workspaceId, id);
        try {
            return problemService.getProblemById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch problem: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        log.info("GET /api/workspaces/{}/problems/stats - fetching statistics", workspaceId);
        try {
            Map<String, Object> stats = problemService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch statistics: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> createProblem(
            @PathVariable String workspaceId,
            @RequestBody Problem problem) {
        log.info("POST /api/workspaces/{}/problems - creating: {}", workspaceId, problem.getTitle());
        try {
            Problem created = problemService.createProblem(workspaceId, problem);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create problem: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateProblem(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Problem problem) {
        log.info("PUT /api/workspaces/{}/problems/{} - updating", workspaceId, id);
        try {
            Problem updated = problemService.updateProblem(workspaceId, id, problem);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update problem: {}", e.getMessage());
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteProblem(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("DELETE /api/workspaces/{}/problems/{} - deleting", workspaceId, id);
        try {
            problemService.deleteProblem(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete problem: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
