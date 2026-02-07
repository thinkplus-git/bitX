package com.bitx.wiki.controller.s2p;

import com.bitx.wiki.model.business.enums.InitiativeStatus;
import com.bitx.wiki.model.business.s2p.Initiative;
import com.bitx.wiki.service.s2p.InitiativeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for Initiative entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/s2p/initiatives")
public class InitiativeController {

    private static final Logger log = LoggerFactory.getLogger(InitiativeController.class);

    private final InitiativeService initiativeService;

    public InitiativeController(InitiativeService initiativeService) {
        this.initiativeService = initiativeService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) InitiativeStatus status,
            @RequestParam(required = false) String strategyId,
            @RequestParam(required = false) String q) {
        log.info("GET /api/workspaces/{}/s2p/initiatives - fetching", workspaceId);
        try {
            List<Initiative> initiatives;
            if (q != null && !q.trim().isEmpty()) {
                initiatives = initiativeService.search(workspaceId, q);
            } else if (strategyId != null) {
                initiatives = initiativeService.getByStrategyId(workspaceId, strategyId);
            } else if (status != null) {
                initiatives = initiativeService.getByStatus(workspaceId, status);
            } else {
                initiatives = initiativeService.getAll(workspaceId);
            }
            return ResponseEntity.ok(initiatives);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch initiatives: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/s2p/initiatives/{} - fetching", workspaceId, id);
        try {
            return initiativeService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch initiative: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        try {
            Map<String, Object> stats = initiativeService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody Initiative initiative) {
        log.info("POST /api/workspaces/{}/s2p/initiatives - creating: {}", workspaceId, initiative.getName());
        try {
            Initiative created = initiativeService.create(workspaceId, initiative);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create initiative: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Initiative initiative) {
        log.info("PUT /api/workspaces/{}/s2p/initiatives/{} - updating", workspaceId, id);
        try {
            Initiative updated = initiativeService.update(workspaceId, id, initiative);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update initiative: {}", e.getMessage());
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
        log.info("DELETE /api/workspaces/{}/s2p/initiatives/{} - deleting", workspaceId, id);
        try {
            initiativeService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete initiative: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
