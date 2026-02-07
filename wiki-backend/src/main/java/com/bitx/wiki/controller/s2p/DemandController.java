package com.bitx.wiki.controller.s2p;

import com.bitx.wiki.model.business.enums.DemandStatus;
import com.bitx.wiki.model.business.s2p.Demand;
import com.bitx.wiki.service.s2p.DemandService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for Demand entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/s2p/demands")
public class DemandController {

    private static final Logger log = LoggerFactory.getLogger(DemandController.class);

    private final DemandService demandService;

    public DemandController(DemandService demandService) {
        this.demandService = demandService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) DemandStatus status,
            @RequestParam(required = false) String initiativeId,
            @RequestParam(required = false) String q) {
        log.info("GET /api/workspaces/{}/s2p/demands - fetching", workspaceId);
        try {
            List<Demand> demands;
            if (q != null && !q.trim().isEmpty()) {
                demands = demandService.search(workspaceId, q);
            } else if (initiativeId != null) {
                demands = demandService.getByInitiativeId(workspaceId, initiativeId);
            } else if (status != null) {
                demands = demandService.getByStatus(workspaceId, status);
            } else {
                demands = demandService.getAll(workspaceId);
            }
            return ResponseEntity.ok(demands);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch demands: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        try {
            return demandService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        try {
            Map<String, Object> stats = demandService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody Demand demand) {
        log.info("POST /api/workspaces/{}/s2p/demands - creating: {}", workspaceId, demand.getName());
        try {
            Demand created = demandService.create(workspaceId, demand);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Demand demand) {
        try {
            Demand updated = demandService.update(workspaceId, id, demand);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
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
        try {
            demandService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
