package com.bitx.wiki.controller;

import com.bitx.wiki.dto.DashboardDTO;
import com.bitx.wiki.dto.ProductHealthDTO;
import com.bitx.wiki.model.business.enums.DigitalProductStatus;
import com.bitx.wiki.model.business.r2d.DigitalProduct;
import com.bitx.wiki.service.DigitalProductService;
import com.bitx.wiki.service.ProductHealthService;
import com.bitx.wiki.service.ValueStreamArtifactService;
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
    private final ProductHealthService productHealthService;
    private final ValueStreamArtifactService valueStreamArtifactService;

    public DigitalProductController(
            DigitalProductService digitalProductService,
            ProductHealthService productHealthService,
            ValueStreamArtifactService valueStreamArtifactService
    ) {
        this.digitalProductService = digitalProductService;
        this.productHealthService = productHealthService;
        this.valueStreamArtifactService = valueStreamArtifactService;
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

    @GetMapping("/{id}/health")
    public ResponseEntity<?> getHealth(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/digital-products/{}/health - fetching health", workspaceId, id);
        try {
            ProductHealthDTO health = productHealthService.getProductHealth(workspaceId, id);
            return ResponseEntity.ok(health);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch product health: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}/artifacts/{valueStream}")
    public ResponseEntity<?> getArtifacts(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @PathVariable String valueStream) {
        log.info("GET /api/workspaces/{}/digital-products/{}/artifacts/{} - fetching artifacts", workspaceId, id, valueStream);
        try {
            Object artifacts = valueStreamArtifactService.getArtifacts(workspaceId, id, valueStream);
            return ResponseEntity.ok(artifacts);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch artifacts: {}", e.getMessage());
            if (e.getMessage().contains("Unknown value stream")) {
                return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
            }
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/dashboard")
    public ResponseEntity<?> getDashboard(@PathVariable String workspaceId) {
        log.info("GET /api/workspaces/{}/digital-products/dashboard - fetching dashboard", workspaceId);
        try {
            DashboardDTO dashboard = productHealthService.getDashboard(workspaceId);
            return ResponseEntity.ok(dashboard);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch dashboard: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/health")
    public ResponseEntity<?> getAllHealth(@PathVariable String workspaceId) {
        log.info("GET /api/workspaces/{}/digital-products/health - fetching all products health", workspaceId);
        try {
            List<ProductHealthDTO> health = productHealthService.getAllProductsHealth(workspaceId);
            return ResponseEntity.ok(health);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch products health: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
