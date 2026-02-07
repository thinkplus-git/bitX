package com.bitx.wiki.controller;

import com.bitx.wiki.model.business.Requirement;
import com.bitx.wiki.model.business.enums.Priority;
import com.bitx.wiki.model.business.enums.RequirementStatus;
import com.bitx.wiki.model.business.enums.RequirementType;
import com.bitx.wiki.service.RequirementService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for Requirement entities.
 * Provides CRUD operations, relationship management, and search endpoints.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/requirements")
public class RequirementController {

    private static final Logger log = LoggerFactory.getLogger(RequirementController.class);

    private final RequirementService requirementService;

    public RequirementController(RequirementService requirementService) {
        this.requirementService = requirementService;
    }

    /**
     * Get all requirements in a workspace.
     */
    @GetMapping
    public ResponseEntity<?> getAllRequirements(
            @PathVariable String workspaceId,
            @RequestParam(required = false) RequirementType type,
            @RequestParam(required = false) RequirementStatus status,
            @RequestParam(required = false) Priority priority) {
        log.info("GET /api/workspaces/{}/requirements - fetching requirements", workspaceId);
        try {
            List<Requirement> requirements;
            if (type != null) {
                requirements = requirementService.getRequirementsByType(workspaceId, type);
            } else if (status != null) {
                requirements = requirementService.getRequirementsByStatus(workspaceId, status);
            } else if (priority != null) {
                requirements = requirementService.getRequirementsByPriority(workspaceId, priority);
            } else {
                requirements = requirementService.getAllRequirements(workspaceId);
            }
            return ResponseEntity.ok(requirements);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch requirements: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Get a specific requirement by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<?> getRequirementById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/requirements/{} - fetching requirement", workspaceId, id);
        try {
            return requirementService.getRequirementById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch requirement: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Search requirements.
     */
    @GetMapping("/search")
    public ResponseEntity<?> searchRequirements(
            @PathVariable String workspaceId,
            @RequestParam String q) {
        log.info("GET /api/workspaces/{}/requirements/search?q={} - searching", workspaceId, q);
        try {
            List<Requirement> results = requirementService.searchRequirements(workspaceId, q);
            return ResponseEntity.ok(results);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to search requirements: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Get statistics for requirements in a workspace.
     */
    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        log.info("GET /api/workspaces/{}/requirements/stats - fetching statistics", workspaceId);
        try {
            Map<String, Object> stats = requirementService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch statistics: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Create a new requirement.
     */
    @PostMapping
    public ResponseEntity<?> createRequirement(
            @PathVariable String workspaceId,
            @RequestBody Requirement requirement) {
        log.info("POST /api/workspaces/{}/requirements - creating: {}", workspaceId, requirement.getTitle());
        try {
            Requirement created = requirementService.createRequirement(workspaceId, requirement);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create requirement: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Update an existing requirement.
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateRequirement(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Requirement requirement) {
        log.info("PUT /api/workspaces/{}/requirements/{} - updating", workspaceId, id);
        try {
            Requirement updated = requirementService.updateRequirement(workspaceId, id, requirement);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update requirement: {}", e.getMessage());
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Delete a requirement.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteRequirement(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("DELETE /api/workspaces/{}/requirements/{} - deleting", workspaceId, id);
        try {
            requirementService.deleteRequirement(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete requirement: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    // Relationship endpoints

    /**
     * Get traceability data for a requirement.
     */
    @GetMapping("/{id}/traceability")
    public ResponseEntity<?> getTraceability(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/requirements/{}/traceability", workspaceId, id);
        try {
            Map<String, Object> traceability = requirementService.getTraceability(workspaceId, id);
            return ResponseEntity.ok(traceability);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch traceability: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Get dependencies of a requirement.
     */
    @GetMapping("/{id}/dependencies")
    public ResponseEntity<?> getDependencies(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/requirements/{}/dependencies", workspaceId, id);
        try {
            List<Requirement> dependencies = requirementService.getDependencies(workspaceId, id);
            return ResponseEntity.ok(dependencies);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch dependencies: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Add a dependency.
     */
    @PostMapping("/{id}/dependencies")
    public ResponseEntity<?> addDependency(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Map<String, String> body) {
        String dependencyId = body.get("dependencyId");
        log.info("POST /api/workspaces/{}/requirements/{}/dependencies - adding: {}", workspaceId, id, dependencyId);
        try {
            requirementService.addDependency(workspaceId, id, dependencyId);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "message", "Dependency added successfully",
                    "requirementId", id,
                    "dependencyId", dependencyId
            ));
        } catch (IllegalArgumentException e) {
            log.warn("Failed to add dependency: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Remove a dependency.
     */
    @DeleteMapping("/{id}/dependencies/{dependencyId}")
    public ResponseEntity<?> removeDependency(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @PathVariable String dependencyId) {
        log.info("DELETE /api/workspaces/{}/requirements/{}/dependencies/{}", workspaceId, id, dependencyId);
        try {
            requirementService.removeDependency(workspaceId, id, dependencyId);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to remove dependency: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Get child requirements.
     */
    @GetMapping("/{id}/children")
    public ResponseEntity<?> getChildren(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/requirements/{}/children", workspaceId, id);
        try {
            List<Requirement> children = requirementService.getChildren(workspaceId, id);
            return ResponseEntity.ok(children);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch children: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Add a child requirement.
     */
    @PostMapping("/{id}/children")
    public ResponseEntity<?> addChild(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Map<String, String> body) {
        String childId = body.get("childId");
        log.info("POST /api/workspaces/{}/requirements/{}/children - adding: {}", workspaceId, id, childId);
        try {
            requirementService.addChild(workspaceId, id, childId);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "message", "Child added successfully",
                    "parentId", id,
                    "childId", childId
            ));
        } catch (IllegalArgumentException e) {
            log.warn("Failed to add child: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Get traced requirements.
     */
    @GetMapping("/{id}/traces")
    public ResponseEntity<?> getTraces(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/requirements/{}/traces", workspaceId, id);
        try {
            List<Requirement> traces = requirementService.getTracedRequirements(workspaceId, id);
            return ResponseEntity.ok(traces);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch traces: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    /**
     * Add a trace.
     */
    @PostMapping("/{id}/traces")
    public ResponseEntity<?> addTrace(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Map<String, String> body) {
        String targetId = body.get("targetId");
        log.info("POST /api/workspaces/{}/requirements/{}/traces - adding: {}", workspaceId, id, targetId);
        try {
            requirementService.addTrace(workspaceId, id, targetId);
            return ResponseEntity.status(HttpStatus.CREATED).body(Map.of(
                    "message", "Trace added successfully",
                    "sourceId", id,
                    "targetId", targetId
            ));
        } catch (IllegalArgumentException e) {
            log.warn("Failed to add trace: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }
}
