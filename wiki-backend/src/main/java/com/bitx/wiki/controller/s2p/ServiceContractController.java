package com.bitx.wiki.controller.s2p;

import com.bitx.wiki.model.business.enums.ContractStatus;
import com.bitx.wiki.model.business.s2p.ServiceContract;
import com.bitx.wiki.service.s2p.ServiceContractService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for ServiceContract entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/s2p/contracts")
public class ServiceContractController {

    private static final Logger log = LoggerFactory.getLogger(ServiceContractController.class);

    private final ServiceContractService contractService;

    public ServiceContractController(ServiceContractService contractService) {
        this.contractService = contractService;
    }

    @GetMapping
    public ResponseEntity<?> getAll(
            @PathVariable String workspaceId,
            @RequestParam(required = false) ContractStatus status,
            @RequestParam(required = false) String conceptualServiceId,
            @RequestParam(required = false) String q) {
        try {
            List<ServiceContract> contracts;
            if (q != null && !q.trim().isEmpty()) {
                contracts = contractService.search(workspaceId, q);
            } else if (conceptualServiceId != null) {
                contracts = contractService.getByConceptualServiceId(workspaceId, conceptualServiceId);
            } else if (status != null) {
                contracts = contractService.getByStatus(workspaceId, status);
            } else {
                contracts = contractService.getAll(workspaceId);
            }
            return ResponseEntity.ok(contracts);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        try {
            return contractService.getById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        try {
            Map<String, Object> stats = contractService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> create(
            @PathVariable String workspaceId,
            @RequestBody ServiceContract contract) {
        try {
            ServiceContract created = contractService.create(workspaceId, contract);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody ServiceContract contract) {
        try {
            ServiceContract updated = contractService.update(workspaceId, id, contract);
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
            contractService.delete(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            return ResponseEntity.notFound().build();
        }
    }
}
