package com.bitx.wiki.controller;

import com.bitx.wiki.model.business.d2c.Incident;
import com.bitx.wiki.model.business.enums.IncidentSeverity;
import com.bitx.wiki.model.business.enums.IncidentStatus;
import com.bitx.wiki.service.IncidentService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for Incident entities.
 * All operations are workspace-scoped.
 */
@RestController
@RequestMapping("/api/workspaces/{workspaceId}/incidents")
public class IncidentController {

    private static final Logger log = LoggerFactory.getLogger(IncidentController.class);

    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }

    @GetMapping
    public ResponseEntity<?> getAllIncidents(
            @PathVariable String workspaceId,
            @RequestParam(required = false) IncidentStatus status,
            @RequestParam(required = false) IncidentSeverity severity,
            @RequestParam(required = false) String q) {
        log.info("GET /api/workspaces/{}/incidents - fetching", workspaceId);
        try {
            List<Incident> incidents;
            if (q != null && !q.trim().isEmpty()) {
                incidents = incidentService.searchIncidents(workspaceId, q);
            } else if (status != null) {
                incidents = incidentService.getIncidentsByStatus(workspaceId, status);
            } else if (severity != null) {
                incidents = incidentService.getIncidentsBySeverity(workspaceId, severity);
            } else {
                incidents = incidentService.getAllIncidents(workspaceId);
            }
            return ResponseEntity.ok(incidents);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch incidents: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getIncidentById(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("GET /api/workspaces/{}/incidents/{} - fetching", workspaceId, id);
        try {
            return incidentService.getIncidentById(workspaceId, id)
                    .map(ResponseEntity::ok)
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch incident: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/stats")
    public ResponseEntity<?> getStatistics(@PathVariable String workspaceId) {
        log.info("GET /api/workspaces/{}/incidents/stats - fetching statistics", workspaceId);
        try {
            Map<String, Object> stats = incidentService.getStatistics(workspaceId);
            return ResponseEntity.ok(stats);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to fetch statistics: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<?> createIncident(
            @PathVariable String workspaceId,
            @RequestBody Incident incident) {
        log.info("POST /api/workspaces/{}/incidents - creating: {}", workspaceId, incident.getTitle());
        try {
            Incident created = incidentService.createIncident(workspaceId, incident);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create incident: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateIncident(
            @PathVariable String workspaceId,
            @PathVariable String id,
            @RequestBody Incident incident) {
        log.info("PUT /api/workspaces/{}/incidents/{} - updating", workspaceId, id);
        try {
            Incident updated = incidentService.updateIncident(workspaceId, id, incident);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update incident: {}", e.getMessage());
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteIncident(
            @PathVariable String workspaceId,
            @PathVariable String id) {
        log.info("DELETE /api/workspaces/{}/incidents/{} - deleting", workspaceId, id);
        try {
            incidentService.deleteIncident(workspaceId, id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete incident: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
