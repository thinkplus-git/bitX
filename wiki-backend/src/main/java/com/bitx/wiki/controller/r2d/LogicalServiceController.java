package com.bitx.wiki.controller.r2d;

import com.bitx.wiki.model.business.enums.LogicalServiceStatus;
import com.bitx.wiki.model.business.r2d.LogicalService;
import com.bitx.wiki.service.r2d.LogicalServiceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for LogicalService entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2d/logical-services")
public class LogicalServiceController {

    private static final Logger log = LoggerFactory.getLogger(LogicalServiceController.class);

    private final LogicalServiceService logicalServiceService;

    public LogicalServiceController(LogicalServiceService logicalServiceService) {
        this.logicalServiceService = logicalServiceService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) LogicalServiceStatus status,
            @RequestParam(required = false) String q) {
        log.info("GET /api/workspaces/{}/r2d/logical-services - fetching", workspaceId);
        try {
            List<LogicalService> items;
            if (q != null && !q.trim().isEmpty()) {
                items = logicalServiceService.search(workspaceId, q);
            } else if (status != null) {
                items = logicalServiceService.getByStatus(workspaceId, status);
            } else {
                items = logicalServiceService.getAll(workspaceId);
            }
            return ResponseEntity.ok(items);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch logical services: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/r2d/logical-services/{} - fetching", workspaceId, id);
        try {
            return logicalServiceService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch logical service: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        log.info("GET /api/workspaces/{}/r2d/logical-services/stats - fetching statistics", workspaceId);
        try {
            Map<String, Object> stats = logicalServiceService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch statistics: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody LogicalService logicalService) {
        log.info("POST /api/workspaces/{}/r2d/logical-services - creating: {}", workspaceId, logicalService.getName());
        try {
            LogicalService created = logicalServiceService.create(workspaceId, logicalService);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create logical service: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody LogicalService logicalService) {
        log.info("PUT /api/workspaces/{}/r2d/logical-services/{} - updating", workspaceId, id);
        try {
            LogicalService updated = logicalServiceService.update(workspaceId, id, logicalService);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update logical service: {}", e.getMessage());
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
        log.info("DELETE /api/workspaces/{}/r2d/logical-services/{} - deleting", workspaceId, id);
        try {
            logicalServiceService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete logical service: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
