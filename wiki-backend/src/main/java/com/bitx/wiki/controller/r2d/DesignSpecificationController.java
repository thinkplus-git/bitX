package com.bitx.wiki.controller.r2d;

import com.bitx.wiki.model.business.enums.DesignSpecStatus;
import com.bitx.wiki.model.business.r2d.DesignSpecification;
import com.bitx.wiki.service.r2d.DesignSpecificationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for DesignSpecification entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2d/design-specs")
public class DesignSpecificationController {

    private static final Logger log = LoggerFactory.getLogger(DesignSpecificationController.class);

    private final DesignSpecificationService designSpecService;

    public DesignSpecificationController(DesignSpecificationService designSpecService) {
        this.designSpecService = designSpecService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) DesignSpecStatus status,
            @RequestParam(required = false) String q) {
        log.info("GET /api/workspaces/{}/r2d/design-specs - fetching", workspaceId);
        try {
            List<DesignSpecification> items;
            if (q != null && !q.trim().isEmpty()) {
                items = designSpecService.search(workspaceId, q);
            } else if (status != null) {
                items = designSpecService.getByStatus(workspaceId, status);
            } else {
                items = designSpecService.getAll(workspaceId);
            }
            return ResponseEntity.ok(items);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch design specifications: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/r2d/design-specs/{} - fetching", workspaceId, id);
        try {
            return designSpecService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch design specification: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        log.info("GET /api/workspaces/{}/r2d/design-specs/stats - fetching statistics", workspaceId);
        try {
            Map<String, Object> stats = designSpecService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch statistics: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody DesignSpecification spec) {
        log.info("POST /api/workspaces/{}/r2d/design-specs - creating: {}", workspaceId, spec.getName());
        try {
            DesignSpecification created = designSpecService.create(workspaceId, spec);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create design specification: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody DesignSpecification spec) {
        log.info("PUT /api/workspaces/{}/r2d/design-specs/{} - updating", workspaceId, id);
        try {
            DesignSpecification updated = designSpecService.update(workspaceId, id, spec);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update design specification: {}", e.getMessage());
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
        log.info("DELETE /api/workspaces/{}/r2d/design-specs/{} - deleting", workspaceId, id);
        try {
            designSpecService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete design specification: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
