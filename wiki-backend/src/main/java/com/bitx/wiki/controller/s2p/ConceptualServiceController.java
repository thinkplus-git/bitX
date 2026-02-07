package com.bitx.wiki.controller.s2p;

import com.bitx.wiki.model.business.enums.ConceptualServiceStatus;
import com.bitx.wiki.model.business.s2p.ConceptualService;
import com.bitx.wiki.service.s2p.ConceptualServiceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for ConceptualService entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/s2p/conceptual-services")
public class ConceptualServiceController {

    private static final Logger log = LoggerFactory.getLogger(ConceptualServiceController.class);

    private final ConceptualServiceService conceptualServiceService;

    public ConceptualServiceController(ConceptualServiceService conceptualServiceService) {
        this.conceptualServiceService = conceptualServiceService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) ConceptualServiceStatus status,
            @RequestParam(required = false) String portfolioId,
            @RequestParam(required = false) String q) {
        try {
            List<ConceptualService> services;
            if (q != null && !q.trim().isEmpty()) {
                services = conceptualServiceService.search(workspaceId, q);
            } else if (portfolioId != null) {
                services = conceptualServiceService.getByPortfolioId(workspaceId, portfolioId);
            } else if (status != null) {
                services = conceptualServiceService.getByStatus(workspaceId, status);
            } else {
                services = conceptualServiceService.getAll(workspaceId);
            }
            return ResponseEntity.ok(services);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        try {
            return conceptualServiceService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        try {
            Map<String, Object> stats = conceptualServiceService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody ConceptualService service) {
        try {
            ConceptualService created = conceptualServiceService.create(workspaceId, service);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody ConceptualService service) {
        try {
            ConceptualService updated = conceptualServiceService.update(workspaceId, id, service);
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
            conceptualServiceService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
