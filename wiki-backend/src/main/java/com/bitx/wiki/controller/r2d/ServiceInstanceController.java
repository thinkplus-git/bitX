package com.bitx.wiki.controller.r2d;

import com.bitx.wiki.model.business.enums.ServiceInstanceStatus;
import com.bitx.wiki.model.business.r2d.ServiceInstance;
import com.bitx.wiki.service.r2d.ServiceInstanceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for ServiceInstance entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2d/service-instances")
public class ServiceInstanceController {

    private static final Logger log = LoggerFactory.getLogger(ServiceInstanceController.class);

    private final ServiceInstanceService serviceInstanceService;

    public ServiceInstanceController(ServiceInstanceService serviceInstanceService) {
        this.serviceInstanceService = serviceInstanceService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) ServiceInstanceStatus status,
            @RequestParam(required = false) String q) {
        log.info("GET /api/workspaces/{}/r2d/service-instances - fetching", workspaceId);
        try {
            List<ServiceInstance> items;
            if (q != null && !q.trim().isEmpty()) {
                items = serviceInstanceService.search(workspaceId, q);
            } else if (status != null) {
                items = serviceInstanceService.getByStatus(workspaceId, status);
            } else {
                items = serviceInstanceService.getAll(workspaceId);
            }
            return ResponseEntity.ok(items);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch service instances: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/r2d/service-instances/{} - fetching", workspaceId, id);
        try {
            return serviceInstanceService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch service instance: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        log.info("GET /api/workspaces/{}/r2d/service-instances/stats - fetching statistics", workspaceId);
        try {
            Map<String, Object> stats = serviceInstanceService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch statistics: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody ServiceInstance instance) {
        log.info("POST /api/workspaces/{}/r2d/service-instances - creating: {}", workspaceId, instance.getName());
        try {
            ServiceInstance created = serviceInstanceService.create(workspaceId, instance);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create service instance: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody ServiceInstance instance) {
        log.info("PUT /api/workspaces/{}/r2d/service-instances/{} - updating", workspaceId, id);
        try {
            ServiceInstance updated = serviceInstanceService.update(workspaceId, id, instance);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update service instance: {}", e.getMessage());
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
        log.info("DELETE /api/workspaces/{}/r2d/service-instances/{} - deleting", workspaceId, id);
        try {
            serviceInstanceService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete service instance: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
