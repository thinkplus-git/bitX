package com.bitx.wiki.controller;

import com.bitx.wiki.model.business.Workspace;
import com.bitx.wiki.model.business.enums.WorkspaceStatus;
import com.bitx.wiki.service.WorkspaceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for Workspace entities.
 * Provides CRUD operations and search endpoints for workspace management.
 */
@RestController
@RequestMapping("/api/workspaces")
public class WorkspaceController {

    private static final Logger log = LoggerFactory.getLogger(WorkspaceController.class);

    private final WorkspaceService workspaceService;

    public WorkspaceController(WorkspaceService workspaceService) {
        this.workspaceService = workspaceService;
    }

    /**
     * Get all workspaces ordered by name.
     */
    @GetMapping
    public ResponseEntity<List<Workspace>> getAllWorkspaces(
            @RequestParam(required = false) Boolean activeOnly) {
        log.info("GET /api/workspaces - fetching all workspaces, activeOnly={}", activeOnly);
        List<Workspace> workspaces = Boolean.TRUE.equals(activeOnly)
                ? workspaceService.getActiveWorkspaces()
                : workspaceService.getAllWorkspaces();
        return ResponseEntity.ok(workspaces);
    }

    /**
     * Get a specific workspace by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Workspace> getWorkspaceById(@PathVariable String id) {
        log.info("GET /api/workspaces/{} - fetching workspace by id", id);
        return workspaceService.getWorkspaceById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Search workspaces by query.
     */
    @GetMapping("/search")
    public ResponseEntity<List<Workspace>> searchWorkspaces(@RequestParam String q) {
        log.info("GET /api/workspaces/search?q={} - searching workspaces", q);
        List<Workspace> results = workspaceService.searchWorkspaces(q);
        return ResponseEntity.ok(results);
    }

    /**
     * Get workspaces by status.
     */
    @GetMapping("/status/{status}")
    public ResponseEntity<List<Workspace>> getWorkspacesByStatus(@PathVariable WorkspaceStatus status) {
        log.info("GET /api/workspaces/status/{} - fetching workspaces by status", status);
        List<Workspace> workspaces = workspaceService.getWorkspacesByStatus(status);
        return ResponseEntity.ok(workspaces);
    }

    /**
     * Get statistics.
     */
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics() {
        log.info("GET /api/workspaces/stats - fetching statistics");
        long total = workspaceService.countWorkspaces();
        long active = workspaceService.countActiveWorkspaces();
        return ResponseEntity.ok(Map.of(
                "total", total,
                "active", active
        ));
    }

    /**
     * Create a new workspace.
     */
    @PostMapping
    public ResponseEntity<?> createWorkspace(@RequestBody Workspace workspace) {
        log.info("POST /api/workspaces - creating workspace: {}", workspace.getName());
        try {
            Workspace created = workspaceService.createWorkspace(workspace);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create workspace: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Update an existing workspace.
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateWorkspace(@PathVariable String id, @RequestBody Workspace workspace) {
        log.info("PUT /api/workspaces/{} - updating workspace", id);
        try {
            Workspace updated = workspaceService.updateWorkspace(id, workspace);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update workspace: {}", e.getMessage());
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Archive a workspace.
     */
    @PostMapping("/{id}/archive")
    public ResponseEntity<?> archiveWorkspace(@PathVariable String id) {
        log.info("POST /api/workspaces/{}/archive - archiving workspace", id);
        try {
            Workspace archived = workspaceService.archiveWorkspace(id);
            return ResponseEntity.ok(archived);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to archive workspace: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Activate a workspace.
     */
    @PostMapping("/{id}/activate")
    public ResponseEntity<?> activateWorkspace(@PathVariable String id) {
        log.info("POST /api/workspaces/{}/activate - activating workspace", id);
        try {
            Workspace activated = workspaceService.activateWorkspace(id);
            return ResponseEntity.ok(activated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to activate workspace: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Delete a workspace.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteWorkspace(@PathVariable String id) {
        log.info("DELETE /api/workspaces/{} - deleting workspace", id);
        try {
            workspaceService.deleteWorkspace(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete workspace: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
