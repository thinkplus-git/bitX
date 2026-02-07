package com.bitx.wiki.controller.r2d;

import com.bitx.wiki.model.business.enums.RequirementStatus;
import com.bitx.wiki.model.business.r2d.RequirementItem;
import com.bitx.wiki.service.r2d.RequirementItemService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for RequirementItem entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2d/requirement-items")
public class RequirementItemController {

    private static final Logger log = LoggerFactory.getLogger(RequirementItemController.class);

    private final RequirementItemService requirementItemService;

    public RequirementItemController(RequirementItemService requirementItemService) {
        this.requirementItemService = requirementItemService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) RequirementStatus status,
            @RequestParam(required = false) String q) {
        log.info("GET /api/workspaces/{}/r2d/requirement-items - fetching", workspaceId);
        try {
            List<RequirementItem> items;
            if (q != null && !q.trim().isEmpty()) {
                items = requirementItemService.search(workspaceId, q);
            } else if (status != null) {
                items = requirementItemService.getByStatus(workspaceId, status);
            } else {
                items = requirementItemService.getAll(workspaceId);
            }
            return ResponseEntity.ok(items);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch requirement items: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/r2d/requirement-items/{} - fetching", workspaceId, id);
        try {
            return requirementItemService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch requirement item: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        log.info("GET /api/workspaces/{}/r2d/requirement-items/stats - fetching statistics", workspaceId);
        try {
            Map<String, Object> stats = requirementItemService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch statistics: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody RequirementItem item) {
        log.info("POST /api/workspaces/{}/r2d/requirement-items - creating: {}", workspaceId, item.getName());
        try {
            RequirementItem created = requirementItemService.create(workspaceId, item);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create requirement item: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody RequirementItem item) {
        log.info("PUT /api/workspaces/{}/r2d/requirement-items/{} - updating", workspaceId, id);
        try {
            RequirementItem updated = requirementItemService.update(workspaceId, id, item);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update requirement item: {}", e.getMessage());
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
        log.info("DELETE /api/workspaces/{}/r2d/requirement-items/{} - deleting", workspaceId, id);
        try {
            requirementItemService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete requirement item: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
