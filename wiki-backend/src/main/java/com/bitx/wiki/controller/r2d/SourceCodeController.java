package com.bitx.wiki.controller.r2d;

import com.bitx.wiki.model.business.enums.SourceCodeStatus;
import com.bitx.wiki.model.business.r2d.SourceCode;
import com.bitx.wiki.service.r2d.SourceCodeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for SourceCode entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2d/source-code")
public class SourceCodeController {

    private static final Logger log = LoggerFactory.getLogger(SourceCodeController.class);

    private final SourceCodeService sourceCodeService;

    public SourceCodeController(SourceCodeService sourceCodeService) {
        this.sourceCodeService = sourceCodeService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) SourceCodeStatus status,
            @RequestParam(required = false) String q) {
        log.info("GET /api/workspaces/{}/r2d/source-code - fetching", workspaceId);
        try {
            List<SourceCode> items;
            if (q != null && !q.trim().isEmpty()) {
                items = sourceCodeService.search(workspaceId, q);
            } else if (status != null) {
                items = sourceCodeService.getByStatus(workspaceId, status);
            } else {
                items = sourceCodeService.getAll(workspaceId);
            }
            return ResponseEntity.ok(items);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch source codes: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/r2d/source-code/{} - fetching", workspaceId, id);
        try {
            return sourceCodeService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch source code: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        log.info("GET /api/workspaces/{}/r2d/source-code/stats - fetching statistics", workspaceId);
        try {
            Map<String, Object> stats = sourceCodeService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch statistics: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody SourceCode sourceCode) {
        log.info("POST /api/workspaces/{}/r2d/source-code - creating: {}", workspaceId, sourceCode.getName());
        try {
            SourceCode created = sourceCodeService.create(workspaceId, sourceCode);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create source code: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody SourceCode sourceCode) {
        log.info("PUT /api/workspaces/{}/r2d/source-code/{} - updating", workspaceId, id);
        try {
            SourceCode updated = sourceCodeService.update(workspaceId, id, sourceCode);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update source code: {}", e.getMessage());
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
        log.info("DELETE /api/workspaces/{}/r2d/source-code/{} - deleting", workspaceId, id);
        try {
            sourceCodeService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete source code: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
