package com.bitx.wiki.controller.d2c;

import com.bitx.wiki.model.business.d2c.Incident;
import com.bitx.wiki.model.business.enums.IncidentStatus;
import com.bitx.wiki.service.d2c.IncidentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/workspaces/{workspaceId}/d2c/incidents")
@CrossOrigin(origins = "*")
public class IncidentController {

    private final IncidentService incidentService;

    public IncidentController(IncidentService incidentService) {
        this.incidentService = incidentService;
    }

    @GetMapping
    public ResponseEntity<List<Incident>> getAll(@PathVariable String workspaceId,
            @RequestParam(required = false) IncidentStatus status,
            @RequestParam(required = false) String assignedTo,
            @RequestParam(required = false) String search) {
        List<Incident> result;
        if (search != null && !search.isEmpty()) {
            result = incidentService.search(workspaceId, search);
        } else if (assignedTo != null && !assignedTo.isEmpty()) {
            result = incidentService.getByAssignedTo(workspaceId, assignedTo);
        } else if (status != null) {
            result = incidentService.getByStatus(workspaceId, status);
        } else {
            result = incidentService.getAll(workspaceId);
        }
        return ResponseEntity.ok(result);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Incident> getById(@PathVariable String workspaceId, @PathVariable String id) {
        return incidentService.getById(workspaceId, id).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics(@PathVariable String workspaceId) {
        return ResponseEntity.ok(incidentService.getStatistics(workspaceId));
    }

    @PostMapping
    public ResponseEntity<Incident> create(@PathVariable String workspaceId, @RequestBody Incident incident) {
        return ResponseEntity.status(HttpStatus.CREATED).body(incidentService.create(workspaceId, incident));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Incident> update(@PathVariable String workspaceId, @PathVariable String id, @RequestBody Incident incident) {
        return incidentService.update(workspaceId, id, incident).map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String workspaceId, @PathVariable String id) {
        return incidentService.delete(workspaceId, id) ? ResponseEntity.noContent().build() : ResponseEntity.notFound().build();
    }
}
