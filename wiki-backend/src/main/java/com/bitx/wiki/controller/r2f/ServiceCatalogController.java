package com.bitx.wiki.controller.r2f;

import com.bitx.wiki.model.business.r2f.ServiceCatalog;
import com.bitx.wiki.model.business.enums.ServiceCatalogStatus;
import com.bitx.wiki.service.r2f.ServiceCatalogService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for IT4IT ServiceCatalog operations.
 * Provides workspace-scoped CRUD endpoints.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2f/catalogs")
@CrossOrigin(origins = "*")
public class ServiceCatalogController {

    private final ServiceCatalogService serviceCatalogService;

    public ServiceCatalogController(ServiceCatalogService serviceCatalogService) {
        this.serviceCatalogService = serviceCatalogService;
    }

    @GetMapping
    public ResponseEntity<List<ServiceCatalog>> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) ServiceCatalogStatus status,
            @RequestParam(required = false) String search) {
        List<ServiceCatalog> result;
        if (search != null && !search.isEmpty()) {
            result = serviceCatalogService.search(workspaceId, search);
        } else if (status != null) {
            result = serviceCatalogService.getByStatus(workspaceId, status);
        } else {
            result = serviceCatalogService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ServiceCatalog> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        return serviceCatalogService.getById(workspaceId, id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(serviceCatalogService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<ServiceCatalog> create(
            @PathVariable String workspaceId,
            @RequestBody ServiceCatalog serviceCatalog) {
        ServiceCatalog created = serviceCatalogService.create(workspaceId, serviceCatalog);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ServiceCatalog> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody ServiceCatalog serviceCatalog) {
        return serviceCatalogService.update(workspaceId, id, serviceCatalog)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        if (serviceCatalogService.delete(workspaceId, id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
