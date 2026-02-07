package com.bitx.wiki.controller.r2f;

import com.bitx.wiki.model.business.r2f.FulfillmentRequest;
import com.bitx.wiki.model.business.enums.FulfillmentRequestStatus;
import com.bitx.wiki.service.r2f.FulfillmentRequestService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for IT4IT FulfillmentRequest operations.
 * Provides workspace-scoped CRUD endpoints.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2f/requests")
@CrossOrigin(origins = "*")
public class FulfillmentRequestController {

    private final FulfillmentRequestService fulfillmentRequestService;

    public FulfillmentRequestController(FulfillmentRequestService fulfillmentRequestService) {
        this.fulfillmentRequestService = fulfillmentRequestService;
    }

    @GetMapping
    public ResponseEntity<List<FulfillmentRequest>> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) FulfillmentRequestStatus status,
            @RequestParam(required = false) String requesterId,
            @RequestParam(required = false) String catalogEntryId,
            @RequestParam(required = false) String search) {
        List<FulfillmentRequest> result;
        if (search != null && !search.isEmpty()) {
            result = fulfillmentRequestService.search(workspaceId, search);
        } else if (requesterId != null && !requesterId.isEmpty()) {
            result = fulfillmentRequestService.getByRequesterId(workspaceId, requesterId);
        } else if (catalogEntryId != null && !catalogEntryId.isEmpty()) {
            result = fulfillmentRequestService.getByCatalogEntryId(workspaceId, catalogEntryId);
        } else if (status != null) {
            result = fulfillmentRequestService.getByStatus(workspaceId, status);
        } else {
            result = fulfillmentRequestService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<FulfillmentRequest> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        return fulfillmentRequestService.getById(workspaceId, id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(fulfillmentRequestService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<FulfillmentRequest> create(
            @PathVariable String workspaceId,
            @RequestBody FulfillmentRequest fulfillmentRequest) {
        FulfillmentRequest created = fulfillmentRequestService.create(workspaceId, fulfillmentRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FulfillmentRequest> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody FulfillmentRequest fulfillmentRequest) {
        return fulfillmentRequestService.update(workspaceId, id, fulfillmentRequest)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        if (fulfillmentRequestService.delete(workspaceId, id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
