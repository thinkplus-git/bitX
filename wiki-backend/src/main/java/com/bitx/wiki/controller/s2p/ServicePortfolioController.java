package com.bitx.wiki.controller.s2p;

import com.bitx.wiki.model.business.enums.ServicePortfolioStatus;
import com.bitx.wiki.model.business.s2p.ServicePortfolio;
import com.bitx.wiki.service.s2p.ServicePortfolioService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for ServicePortfolio entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/s2p/portfolios")
public class ServicePortfolioController {

    private static final Logger log = LoggerFactory.getLogger(ServicePortfolioController.class);

    private final ServicePortfolioService portfolioService;

    public ServicePortfolioController(ServicePortfolioService portfolioService) {
        this.portfolioService = portfolioService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) ServicePortfolioStatus status,
            @RequestParam(required = false) String q) {
        try {
            List<ServicePortfolio> portfolios;
            if (q != null && !q.trim().isEmpty()) {
                portfolios = portfolioService.search(workspaceId, q);
            } else if (status != null) {
                portfolios = portfolioService.getByStatus(workspaceId, status);
            } else {
                portfolios = portfolioService.getAll(workspaceId);
            }
            return ResponseEntity.ok(portfolios);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        try {
            return portfolioService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        try {
            Map<String, Object> stats = portfolioService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody ServicePortfolio portfolio) {
        try {
            ServicePortfolio created = portfolioService.create(workspaceId, portfolio);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody ServicePortfolio portfolio) {
        try {
            ServicePortfolio updated = portfolioService.update(workspaceId, id, portfolio);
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
            portfolioService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
