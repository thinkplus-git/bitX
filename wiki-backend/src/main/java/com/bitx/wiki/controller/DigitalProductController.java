package com.bitx.wiki.controller;

import com.bitx.wiki.model.business.enums.DigitalProductStatus;
import com.bitx.wiki.model.business.r2d.DigitalProduct;
import com.bitx.wiki.service.DigitalProductService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for Digital Product entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/digital-products")
public class DigitalProductController {

    private static final Logger log = LoggerFactory.getLogger(DigitalProductController.class);

    private final DigitalProductService digitalProductService;

    public DigitalProductController(DigitalProductService digitalProductService) {
        this.digitalProductService = digitalProductService;
    }

    @GetMapping
    public ResponseEntity<?> getAllDigitalProducts(
            @PathVariable String workspaceId,
            @RequestParam(required = false) DigitalProductStatus status,
            @RequestParam(required = false) String q) {
        log.info("GET /api/workspaces/{}/digital-products - fetching", workspaceId);
        try {
            List<DigitalProduct> products;
            if (q != null && !q.trim().isEmpty()) {
                products = digitalProductService.searchDigitalProducts(workspaceId, q);
            } else if (status != null) {
                products = digitalProductService.getDigitalProductsByStatus(workspaceId, status);
            } else {
                products = digitalProductService.getAllDigitalProducts(workspaceId);
            }
            return ResponseEntity.ok(products);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch digital products: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getDigitalProductById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/digital-products/{} - fetching", workspaceId, id);
        try {
            return digitalProductService.getDigitalProductById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch digital product: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        log.info("GET /api/workspaces/{}/digital-products/stats - fetching statistics", workspaceId);
        try {
            Map<String, Object> stats = digitalProductService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch statistics: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> createDigitalProduct(
            @PathVariable String workspaceId,
            @RequestBody DigitalProduct digitalProduct) {
        log.info("POST /api/workspaces/{}/digital-products - creating: {}", workspaceId, digitalProduct.getName());
        try {
            DigitalProduct created = digitalProductService.createDigitalProduct(workspaceId, digitalProduct);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create digital product: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateDigitalProduct(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody DigitalProduct digitalProduct) {
        log.info("PUT /api/workspaces/{}/digital-products/{} - updating", workspaceId, id);
        try {
            DigitalProduct updated = digitalProductService.updateDigitalProduct(workspaceId, id, digitalProduct);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update digital product: {}", e.getMessage());
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDigitalProduct(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("DELETE /api/workspaces/{}/digital-products/{} - deleting", workspaceId, id);
        try {
            digitalProductService.deleteDigitalProduct(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete digital product: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
