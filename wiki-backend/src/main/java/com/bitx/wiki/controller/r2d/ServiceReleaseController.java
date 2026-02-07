package com.bitx.wiki.controller.r2d;

import com.bitx.wiki.model.business.enums.ServiceReleaseStatus;
import com.bitx.wiki.model.business.r2d.ServiceRelease;
import com.bitx.wiki.service.r2d.ServiceReleaseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for ServiceRelease entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2d/service-releases")
public class ServiceReleaseController {

    private static final Logger log = LoggerFactory.getLogger(ServiceReleaseController.class);

    private final ServiceReleaseService serviceReleaseService;

    public ServiceReleaseController(ServiceReleaseService serviceReleaseService) {
        this.serviceReleaseService = serviceReleaseService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) ServiceReleaseStatus status,
            @RequestParam(required = false) String q) {
        log.info("GET /api/workspaces/{}/r2d/service-releases - fetching", workspaceId);
        try {
            List<ServiceRelease> items;
            if (q != null && !q.trim().isEmpty()) {
                items = serviceReleaseService.search(workspaceId, q);
            } else if (status != null) {
                items = serviceReleaseService.getByStatus(workspaceId, status);
            } else {
                items = serviceReleaseService.getAll(workspaceId);
            }
            return ResponseEntity.ok(items);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch service releases: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/r2d/service-releases/{} - fetching", workspaceId, id);
        try {
            return serviceReleaseService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch service release: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        log.info("GET /api/workspaces/{}/r2d/service-releases/stats - fetching statistics", workspaceId);
        try {
            Map<String, Object> stats = serviceReleaseService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch statistics: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody ServiceRelease serviceRelease) {
        log.info("POST /api/workspaces/{}/r2d/service-releases - creating: {}", workspaceId, serviceRelease.getName());
        try {
            ServiceRelease created = serviceReleaseService.create(workspaceId, serviceRelease);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create service release: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody ServiceRelease serviceRelease) {
        log.info("PUT /api/workspaces/{}/r2d/service-releases/{} - updating", workspaceId, id);
        try {
            ServiceRelease updated = serviceReleaseService.update(workspaceId, id, serviceRelease);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update service release: {}", e.getMessage());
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
        log.info("DELETE /api/workspaces/{}/r2d/service-releases/{} - deleting", workspaceId, id);
        try {
            serviceReleaseService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete service release: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
