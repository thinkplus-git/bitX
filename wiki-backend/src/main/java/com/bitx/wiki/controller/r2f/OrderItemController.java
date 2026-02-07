package com.bitx.wiki.controller.r2f;

import com.bitx.wiki.model.business.r2f.OrderItem;
import com.bitx.wiki.model.business.enums.OrderItemStatus;
import com.bitx.wiki.service.r2f.OrderItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for IT4IT OrderItem operations.
 * Provides workspace-scoped CRUD endpoints.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2f/order-items")
@CrossOrigin(origins = "*")
public class OrderItemController {

    private final OrderItemService orderItemService;

    public OrderItemController(OrderItemService orderItemService) {
        this.orderItemService = orderItemService;
    }

    @GetMapping
    public ResponseEntity<List<OrderItem>> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) OrderItemStatus status,
            @RequestParam(required = false) String orderId,
            @RequestParam(required = false) String catalogEntryId,
            @RequestParam(required = false) String search) {
        List<OrderItem> result;
        if (search != null && !search.isEmpty()) {
            result = orderItemService.search(workspaceId, search);
        } else if (orderId != null && !orderId.isEmpty()) {
            result = orderItemService.getByOrderId(workspaceId, orderId);
        } else if (catalogEntryId != null && !catalogEntryId.isEmpty()) {
            result = orderItemService.getByCatalogEntryId(workspaceId, catalogEntryId);
        } else if (status != null) {
            result = orderItemService.getByStatus(workspaceId, status);
        } else {
            result = orderItemService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderItem> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        return orderItemService.getById(workspaceId, id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(orderItemService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<OrderItem> create(
            @PathVariable String workspaceId,
            @RequestBody OrderItem orderItem) {
        OrderItem created = orderItemService.create(workspaceId, orderItem);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderItem> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody OrderItem orderItem) {
        return orderItemService.update(workspaceId, id, orderItem)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        if (orderItemService.delete(workspaceId, id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
