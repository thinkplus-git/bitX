package com.bitx.wiki.controller.s2p;

import com.bitx.wiki.model.business.enums.StrategyStatus;
import com.bitx.wiki.model.business.s2p.Strategy;
import com.bitx.wiki.service.s2p.StrategyService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for Strategy entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/s2p/strategies")
public class StrategyController {

    private static final Logger log = LoggerFactory.getLogger(StrategyController.class);

    private final StrategyService strategyService;

    public StrategyController(StrategyService strategyService) {
        this.strategyService = strategyService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) StrategyStatus status,
            @RequestParam(required = false) String q) {
        log.info("GET /api/workspaces/{}/s2p/strategies - fetching", workspaceId);
        try {
            List<Strategy> strategies;
            if (q != null && !q.trim().isEmpty()) {
                strategies = strategyService.search(workspaceId, q);
            } else if (status != null) {
                strategies = strategyService.getByStatus(workspaceId, status);
            } else {
                strategies = strategyService.getAll(workspaceId);
            }
            return ResponseEntity.ok(strategies);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch strategies: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/s2p/strategies/{} - fetching", workspaceId, id);
        try {
            return strategyService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch strategy: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        log.info("GET /api/workspaces/{}/s2p/strategies/stats - fetching statistics", workspaceId);
        try {
            Map<String, Object> stats = strategyService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch statistics: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody Strategy strategy) {
        log.info("POST /api/workspaces/{}/s2p/strategies - creating: {}", workspaceId, strategy.getName());
        try {
            Strategy created = strategyService.create(workspaceId, strategy);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create strategy: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Strategy strategy) {
        log.info("PUT /api/workspaces/{}/s2p/strategies/{} - updating", workspaceId, id);
        try {
            Strategy updated = strategyService.update(workspaceId, id, strategy);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update strategy: {}", e.getMessage());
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
        log.info("DELETE /api/workspaces/{}/s2p/strategies/{} - deleting", workspaceId, id);
        try {
            strategyService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete strategy: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
