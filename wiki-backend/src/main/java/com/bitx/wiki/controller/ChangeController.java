package com.bitx.wiki.controller;

import com.bitx.wiki.model.business.d2c.Change;
import com.bitx.wiki.model.business.enums.ChangeStatus;
import com.bitx.wiki.model.business.enums.ChangeType;
import com.bitx.wiki.service.ChangeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for Change entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/changes")
public class ChangeController {

    private static final Logger log = LoggerFactory.getLogger(ChangeController.class);

    private final ChangeService changeService;

    public ChangeController(ChangeService changeService) {
        this.changeService = changeService;
    }

    @GetMapping
    public ResponseEntity<?> getAllChanges(
            @PathVariable String workspaceId,
            @RequestParam(required = false) ChangeStatus status,
            @RequestParam(required = false) ChangeType type,
            @RequestParam(required = false) String q) {
        log.info("GET /api/workspaces/{}/changes - fetching", workspaceId);
        try {
            List<Change> changes;
            if (q != null && !q.trim().isEmpty()) {
                changes = changeService.searchChanges(workspaceId, q);
            } else if (status != null) {
                changes = changeService.getChangesByStatus(workspaceId, status);
            } else if (type != null) {
                changes = changeService.getChangesByType(workspaceId, type);
            } else {
                changes = changeService.getAllChanges(workspaceId);
            }
            return ResponseEntity.ok(changes);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch changes: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getChangeById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/changes/{} - fetching", workspaceId, id);
        try {
            return changeService.getChangeById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch change: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        log.info("GET /api/workspaces/{}/changes/stats - fetching statistics", workspaceId);
        try {
            Map<String, Object> stats = changeService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch statistics: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> createChange(
            @PathVariable String workspaceId,
            @RequestBody Change change) {
        log.info("POST /api/workspaces/{}/changes - creating: {}", workspaceId, change.getTitle());
        try {
            Change created = changeService.createChange(workspaceId, change);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create change: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateChange(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Change change) {
        log.info("PUT /api/workspaces/{}/changes/{} - updating", workspaceId, id);
        try {
            Change updated = changeService.updateChange(workspaceId, id, change);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update change: {}", e.getMessage());
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteChange(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("DELETE /api/workspaces/{}/changes/{} - deleting", workspaceId, id);
        try {
            changeService.deleteChange(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete change: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
