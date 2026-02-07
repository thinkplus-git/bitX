package com.bitx.wiki.controller.s2p;

import com.bitx.wiki.model.business.enums.ProposalStatus;
import com.bitx.wiki.model.business.s2p.Proposal;
import com.bitx.wiki.service.s2p.ProposalService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for Proposal entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/s2p/proposals")
public class ProposalController {

    private static final Logger log = LoggerFactory.getLogger(ProposalController.class);

    private final ProposalService proposalService;

    public ProposalController(ProposalService proposalService) {
        this.proposalService = proposalService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) ProposalStatus status,
            @RequestParam(required = false) String demandId,
            @RequestParam(required = false) String initiativeId,
            @RequestParam(required = false) String q) {
        try {
            List<Proposal> proposals;
            if (q != null && !q.trim().isEmpty()) {
                proposals = proposalService.search(workspaceId, q);
            } else if (demandId != null) {
                proposals = proposalService.getByDemandId(workspaceId, demandId);
            } else if (initiativeId != null) {
                proposals = proposalService.getByInitiativeId(workspaceId, initiativeId);
            } else if (status != null) {
                proposals = proposalService.getByStatus(workspaceId, status);
            } else {
                proposals = proposalService.getAll(workspaceId);
            }
            return ResponseEntity.ok(proposals);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        try {
            return proposalService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        try {
            Map<String, Object> stats = proposalService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody Proposal proposal) {
        try {
            Proposal created = proposalService.create(workspaceId, proposal);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Proposal proposal) {
        try {
            Proposal updated = proposalService.update(workspaceId, id, proposal);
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
            proposalService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
