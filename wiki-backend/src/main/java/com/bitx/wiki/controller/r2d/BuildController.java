package com.bitx.wiki.controller.r2d;

import com.bitx.wiki.model.business.enums.BuildStatus;
import com.bitx.wiki.model.business.r2d.Build;
import com.bitx.wiki.service.r2d.BuildService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for Build entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2d/builds")
public class BuildController {

    private static final Logger log = LoggerFactory.getLogger(BuildController.class);

    private final BuildService buildService;

    public BuildController(BuildService buildService) {
        this.buildService = buildService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) BuildStatus status,
            @RequestParam(required = false) String q) {
        log.info("GET /api/workspaces/{}/r2d/builds - fetching", workspaceId);
        try {
            List<Build> items;
            if (q != null && !q.trim().isEmpty()) {
                items = buildService.search(workspaceId, q);
            } else if (status != null) {
                items = buildService.getByStatus(workspaceId, status);
            } else {
                items = buildService.getAll(workspaceId);
            }
            return ResponseEntity.ok(items);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch builds: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/r2d/builds/{} - fetching", workspaceId, id);
        try {
            return buildService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch build: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        log.info("GET /api/workspaces/{}/r2d/builds/stats - fetching statistics", workspaceId);
        try {
            Map<String, Object> stats = buildService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch statistics: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody Build build) {
        log.info("POST /api/workspaces/{}/r2d/builds - creating: {}", workspaceId, build.getName());
        try {
            Build created = buildService.create(workspaceId, build);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create build: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Build build) {
        log.info("PUT /api/workspaces/{}/r2d/builds/{} - updating", workspaceId, id);
        try {
            Build updated = buildService.update(workspaceId, id, build);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update build: {}", e.getMessage());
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
        log.info("DELETE /api/workspaces/{}/r2d/builds/{} - deleting", workspaceId, id);
        try {
            buildService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete build: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
