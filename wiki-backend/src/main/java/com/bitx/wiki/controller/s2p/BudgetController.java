package com.bitx.wiki.controller.s2p;

import com.bitx.wiki.model.business.enums.BudgetStatus;
import com.bitx.wiki.model.business.s2p.Budget;
import com.bitx.wiki.service.s2p.BudgetService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for Budget entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/s2p/budgets")
public class BudgetController {

    private static final Logger log = LoggerFactory.getLogger(BudgetController.class);

    private final BudgetService budgetService;

    public BudgetController(BudgetService budgetService) {
        this.budgetService = budgetService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) BudgetStatus status,
            @RequestParam(required = false) Integer fiscalYear,
            @RequestParam(required = false) String initiativeId,
            @RequestParam(required = false) String projectId,
            @RequestParam(required = false) String q) {
        try {
            List<Budget> budgets;
            if (q != null && !q.trim().isEmpty()) {
                budgets = budgetService.search(workspaceId, q);
            } else if (fiscalYear != null) {
                budgets = budgetService.getByFiscalYear(workspaceId, fiscalYear);
            } else if (initiativeId != null) {
                budgets = budgetService.getByInitiativeId(workspaceId, initiativeId);
            } else if (projectId != null) {
                budgets = budgetService.getByProjectId(workspaceId, projectId);
            } else if (status != null) {
                budgets = budgetService.getByStatus(workspaceId, status);
            } else {
                budgets = budgetService.getAll(workspaceId);
            }
            return ResponseEntity.ok(budgets);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        try {
            return budgetService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        try {
            Map<String, Object> stats = budgetService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody Budget budget) {
        try {
            Budget created = budgetService.create(workspaceId, budget);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Budget budget) {
        try {
            Budget updated = budgetService.update(workspaceId, id, budget);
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
            budgetService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
