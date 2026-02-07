package com.bitx.wiki.controller.r2f;

import com.bitx.wiki.model.business.r2f.Offer;
import com.bitx.wiki.model.business.enums.OfferStatus;
import com.bitx.wiki.service.r2f.OfferService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for IT4IT Offer operations.
 * Provides workspace-scoped CRUD endpoints.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/r2f/offers")
@CrossOrigin(origins = "*")
public class OfferController {

    private final OfferService offerService;

    public OfferController(OfferService offerService) {
        this.offerService = offerService;
    }

    @GetMapping
    public ResponseEntity<List<Offer>> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) OfferStatus status,
            @RequestParam(required = false) String catalogEntryId,
            @RequestParam(required = false) String search) {
        List<Offer> result;
        if (search != null && !search.isEmpty()) {
            result = offerService.search(workspaceId, search);
        } else if (catalogEntryId != null && !catalogEntryId.isEmpty()) {
            result = offerService.getByCatalogEntryId(workspaceId, catalogEntryId);
        } else if (status != null) {
            result = offerService.getByStatus(workspaceId, status);
        } else {
            result = offerService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Offer> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        return offerService.getById(workspaceId, id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(offerService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<Offer> create(
            @PathVariable String workspaceId,
            @RequestBody Offer offer) {
        Offer created = offerService.create(workspaceId, offer);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Offer> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Offer offer) {
        return offerService.update(workspaceId, id, offer)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        if (offerService.delete(workspaceId, id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
