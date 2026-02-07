package com.bitx.wiki.controller.r2f;

import com.bitx.wiki.model.business.r2f.CatalogEntry;
import com.bitx.wiki.model.business.enums.CatalogEntryStatus;
import com.bitx.wiki.service.r2f.CatalogEntryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for IT4IT CatalogEntry operations.
 * Provides workspace-scoped CRUD endpoints.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2f/entries")
@CrossOrigin(origins = "*")
public class CatalogEntryController {

    private final CatalogEntryService catalogEntryService;

    public CatalogEntryController(CatalogEntryService catalogEntryService) {
        this.catalogEntryService = catalogEntryService;
    }

    @GetMapping
    public ResponseEntity<List<CatalogEntry>> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) CatalogEntryStatus status,
            @RequestParam(required = false) String catalogId,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) Boolean featured,
            @RequestParam(required = false) String search) {
        List<CatalogEntry> result;
        if (search != null && !search.isEmpty()) {
            result = catalogEntryService.search(workspaceId, search);
        } else if (featured != null && featured) {
            result = catalogEntryService.getFeatured(workspaceId);
        } else if (catalogId != null && !catalogId.isEmpty()) {
            result = catalogEntryService.getByCatalogId(workspaceId, catalogId);
        } else if (category != null && !category.isEmpty()) {
            result = catalogEntryService.getByCategory(workspaceId, category);
        } else if (status != null) {
            result = catalogEntryService.getByStatus(workspaceId, status);
        } else {
            result = catalogEntryService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<CatalogEntry> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        return catalogEntryService.getById(workspaceId, id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(catalogEntryService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<CatalogEntry> create(
            @PathVariable String workspaceId,
            @RequestBody CatalogEntry catalogEntry) {
        CatalogEntry created = catalogEntryService.create(workspaceId, catalogEntry);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<CatalogEntry> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody CatalogEntry catalogEntry) {
        return catalogEntryService.update(workspaceId, id, catalogEntry)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        if (catalogEntryService.delete(workspaceId, id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
