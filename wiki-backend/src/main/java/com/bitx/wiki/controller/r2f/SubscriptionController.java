package com.bitx.wiki.controller.r2f;

import com.bitx.wiki.model.business.r2f.Subscription;
import com.bitx.wiki.model.business.enums.SubscriptionStatus;
import com.bitx.wiki.service.r2f.SubscriptionService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for IT4IT Subscription operations.
 * Provides workspace-scoped CRUD endpoints.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2f/subscriptions")
@CrossOrigin(origins = "*")
public class SubscriptionController {

    private final SubscriptionService subscriptionService;

    public SubscriptionController(SubscriptionService subscriptionService) {
        this.subscriptionService = subscriptionService;
    }

    @GetMapping
    public ResponseEntity<List<Subscription>> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) SubscriptionStatus status,
            @RequestParam(required = false) String customerId,
            @RequestParam(required = false) String offerId,
            @RequestParam(required = false) String search) {
        List<Subscription> result;
        if (search != null && !search.isEmpty()) {
            result = subscriptionService.search(workspaceId, search);
        } else if (customerId != null && !customerId.isEmpty()) {
            result = subscriptionService.getByCustomerId(workspaceId, customerId);
        } else if (offerId != null && !offerId.isEmpty()) {
            result = subscriptionService.getByOfferId(workspaceId, offerId);
        } else if (status != null) {
            result = subscriptionService.getByStatus(workspaceId, status);
        } else {
            result = subscriptionService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Subscription> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        return subscriptionService.getById(workspaceId, id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(subscriptionService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<Subscription> create(
            @PathVariable String workspaceId,
            @RequestBody Subscription subscription) {
        Subscription created = subscriptionService.create(workspaceId, subscription);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Subscription> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Subscription subscription) {
        return subscriptionService.update(workspaceId, id, subscription)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        if (subscriptionService.delete(workspaceId, id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
