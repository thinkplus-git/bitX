package com.bitx.wiki.controller.r2f;

import com.bitx.wiki.model.business.r2f.Order;
import com.bitx.wiki.model.business.enums.OrderStatus;
import com.bitx.wiki.service.r2f.OrderService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for IT4IT Order operations.
 * Provides workspace-scoped CRUD endpoints.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2f/orders")
@CrossOrigin(origins = "*")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public ResponseEntity<List<Order>> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) OrderStatus status,
            @RequestParam(required = false) String customerId,
            @RequestParam(required = false) String search) {
        List<Order> result;
        if (search != null && !search.isEmpty()) {
            result = orderService.search(workspaceId, search);
        } else if (customerId != null && !customerId.isEmpty()) {
            result = orderService.getByCustomerId(workspaceId, customerId);
        } else if (status != null) {
            result = orderService.getByStatus(workspaceId, status);
        } else {
            result = orderService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Order> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        return orderService.getById(workspaceId, id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/by-number/{orderNumber}")
    public ResponseEntity<Order> getByOrderNumber(
            @PathVariable String workspaceId,
            @PathVariable String orderNumber) {
        return orderService.getByOrderNumber(workspaceId, orderNumber)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(orderService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<Order> create(
            @PathVariable String workspaceId,
            @RequestBody Order order) {
        Order created = orderService.create(workspaceId, order);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Order> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Order order) {
        return orderService.update(workspaceId, id, order)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        if (orderService.delete(workspaceId, id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
