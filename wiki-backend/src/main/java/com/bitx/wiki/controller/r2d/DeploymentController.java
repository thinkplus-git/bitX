package com.bitx.wiki.controller.r2d;

import com.bitx.wiki.model.business.enums.DeploymentStatus;
import com.bitx.wiki.model.business.r2d.Deployment;
import com.bitx.wiki.service.r2d.DeploymentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for Deployment entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2d/deployments")
public class DeploymentController {

    private static final Logger log = LoggerFactory.getLogger(DeploymentController.class);

    private final DeploymentService deploymentService;

    public DeploymentController(DeploymentService deploymentService) {
        this.deploymentService = deploymentService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) DeploymentStatus status,
            @RequestParam(required = false) String q) {
        log.info("GET /api/workspaces/{}/r2d/deployments - fetching", workspaceId);
        try {
            List<Deployment> items;
            if (q != null && !q.trim().isEmpty()) {
                items = deploymentService.search(workspaceId, q);
            } else if (status != null) {
                items = deploymentService.getByStatus(workspaceId, status);
            } else {
                items = deploymentService.getAll(workspaceId);
            }
            return ResponseEntity.ok(items);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch deployments: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/r2d/deployments/{} - fetching", workspaceId, id);
        try {
            return deploymentService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch deployment: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        log.info("GET /api/workspaces/{}/r2d/deployments/stats - fetching statistics", workspaceId);
        try {
            Map<String, Object> stats = deploymentService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch statistics: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody Deployment deployment) {
        log.info("POST /api/workspaces/{}/r2d/deployments - creating: {}", workspaceId, deployment.getName());
        try {
            Deployment created = deploymentService.create(workspaceId, deployment);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create deployment: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Deployment deployment) {
        log.info("PUT /api/workspaces/{}/r2d/deployments/{} - updating", workspaceId, id);
        try {
            Deployment updated = deploymentService.update(workspaceId, id, deployment);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update deployment: {}", e.getMessage());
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
        log.info("DELETE /api/workspaces/{}/r2d/deployments/{} - deleting", workspaceId, id);
        try {
            deploymentService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete deployment: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
