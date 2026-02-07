package com.bitx.wiki.controller.s2p;

import com.bitx.wiki.model.business.enums.StakeholderType;
import com.bitx.wiki.model.business.s2p.Stakeholder;
import com.bitx.wiki.service.s2p.StakeholderService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for Stakeholder entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/s2p/stakeholders")
public class StakeholderController {

    private static final Logger log = LoggerFactory.getLogger(StakeholderController.class);

    private final StakeholderService stakeholderService;

    public StakeholderController(StakeholderService stakeholderService) {
        this.stakeholderService = stakeholderService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) StakeholderType stakeholderType,
            @RequestParam(required = false) String organization,
            @RequestParam(required = false) Boolean active,
            @RequestParam(required = false) String q) {
        try {
            List<Stakeholder> stakeholders;
            if (q != null && !q.trim().isEmpty()) {
                stakeholders = stakeholderService.search(workspaceId, q);
            } else if (stakeholderType != null) {
                stakeholders = stakeholderService.getByStakeholderType(workspaceId, stakeholderType);
            } else if (organization != null) {
                stakeholders = stakeholderService.getByOrganization(workspaceId, organization);
            } else if (active != null && active) {
                stakeholders = stakeholderService.getActive(workspaceId);
            } else {
                stakeholders = stakeholderService.getAll(workspaceId);
            }
            return ResponseEntity.ok(stakeholders);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        try {
            return stakeholderService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        try {
            Map<String, Object> stats = stakeholderService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody Stakeholder stakeholder) {
        try {
            Stakeholder created = stakeholderService.create(workspaceId, stakeholder);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Stakeholder stakeholder) {
        try {
            Stakeholder updated = stakeholderService.update(workspaceId, id, stakeholder);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        try {
            stakeholderService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
