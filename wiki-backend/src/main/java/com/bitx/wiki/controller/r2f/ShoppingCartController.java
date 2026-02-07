package com.bitx.wiki.controller.r2f;

import com.bitx.wiki.model.business.r2f.ShoppingCart;
import com.bitx.wiki.model.business.enums.ShoppingCartStatus;
import com.bitx.wiki.service.r2f.ShoppingCartService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for IT4IT ShoppingCart operations.
 * Provides workspace-scoped CRUD endpoints.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2f/carts")
@CrossOrigin(origins = "*")
public class ShoppingCartController {

    private final ShoppingCartService shoppingCartService;

    public ShoppingCartController(ShoppingCartService shoppingCartService) {
        this.shoppingCartService = shoppingCartService;
    }

    @GetMapping
    public ResponseEntity<List<ShoppingCart>> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) ShoppingCartStatus status,
            @RequestParam(required = false) String userId) {
        List<ShoppingCart> result;
        if (userId != null && !userId.isEmpty()) {
            result = shoppingCartService.getByUserId(workspaceId, userId);
        } else if (status != null) {
            result = shoppingCartService.getByStatus(workspaceId, status);
        } else {
            result = shoppingCartService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShoppingCart> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        return shoppingCartService.getById(workspaceId, id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/active/{userId}")
    public ResponseEntity<ShoppingCart> getActiveCartByUserId(
            @PathVariable String workspaceId,
            @PathVariable String userId) {
        return shoppingCartService.getActiveCartByUserId(workspaceId, userId)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(shoppingCartService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<ShoppingCart> create(
            @PathVariable String workspaceId,
            @RequestBody ShoppingCart shoppingCart) {
        ShoppingCart created = shoppingCartService.create(workspaceId, shoppingCart);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ShoppingCart> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody ShoppingCart shoppingCart) {
        return shoppingCartService.update(workspaceId, id, shoppingCart)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        if (shoppingCartService.delete(workspaceId, id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
