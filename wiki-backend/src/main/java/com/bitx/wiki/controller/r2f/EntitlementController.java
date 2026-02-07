package com.bitx.wiki.controller.r2f;

import com.bitx.wiki.model.business.r2f.Entitlement;
import com.bitx.wiki.model.business.enums.EntitlementStatus;
import com.bitx.wiki.service.r2f.EntitlementService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for IT4IT Entitlement operations.
 * Provides workspace-scoped CRUD endpoints.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2f/entitlements")
@CrossOrigin(origins = "*")
public class EntitlementController {

    private final EntitlementService entitlementService;

    public EntitlementController(EntitlementService entitlementService) {
        this.entitlementService = entitlementService;
    }

    @GetMapping
    public ResponseEntity<List<Entitlement>> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) EntitlementStatus status,
            @RequestParam(required = false) String userId,
            @RequestParam(required = false) String subscriptionId,
            @RequestParam(required = false) String search) {
        List<Entitlement> result;
        if (search != null && !search.isEmpty()) {
            result = entitlementService.search(workspaceId, search);
        } else if (userId != null && !userId.isEmpty()) {
            result = entitlementService.getByUserId(workspaceId, userId);
        } else if (subscriptionId != null && !subscriptionId.isEmpty()) {
            result = entitlementService.getBySubscriptionId(workspaceId, subscriptionId);
        } else if (status != null) {
            result = entitlementService.getByStatus(workspaceId, status);
        } else {
            result = entitlementService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Entitlement> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        return entitlementService.getById(workspaceId, id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(entitlementService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<Entitlement> create(
            @PathVariable String workspaceId,
            @RequestBody Entitlement entitlement) {
        Entitlement created = entitlementService.create(workspaceId, entitlement);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Entitlement> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Entitlement entitlement) {
        return entitlementService.update(workspaceId, id, entitlement)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        if (entitlementService.delete(workspaceId, id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
