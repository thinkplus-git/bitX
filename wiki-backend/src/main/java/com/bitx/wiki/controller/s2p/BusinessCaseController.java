package com.bitx.wiki.controller.s2p;

import com.bitx.wiki.model.business.enums.BusinessCaseStatus;
import com.bitx.wiki.model.business.s2p.BusinessCase;
import com.bitx.wiki.service.s2p.BusinessCaseService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for BusinessCase entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/s2p/business-cases")
public class BusinessCaseController {

    private static final Logger log = LoggerFactory.getLogger(BusinessCaseController.class);

    private final BusinessCaseService businessCaseService;

    public BusinessCaseController(BusinessCaseService businessCaseService) {
        this.businessCaseService = businessCaseService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) BusinessCaseStatus status,
            @RequestParam(required = false) String proposalId,
            @RequestParam(required = false) String q) {
        try {
            List<BusinessCase> businessCases;
            if (q != null && !q.trim().isEmpty()) {
                businessCases = businessCaseService.search(workspaceId, q);
            } else if (proposalId != null) {
                businessCases = businessCaseService.getByProposalId(workspaceId, proposalId);
            } else if (status != null) {
                businessCases = businessCaseService.getByStatus(workspaceId, status);
            } else {
                businessCases = businessCaseService.getAll(workspaceId);
            }
            return ResponseEntity.ok(businessCases);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        try {
            return businessCaseService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        try {
            Map<String, Object> stats = businessCaseService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody BusinessCase businessCase) {
        try {
            BusinessCase created = businessCaseService.create(workspaceId, businessCase);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody BusinessCase businessCase) {
        try {
            BusinessCase updated = businessCaseService.update(workspaceId, id, businessCase);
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
            businessCaseService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
