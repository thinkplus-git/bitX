package com.bitx.wiki.service;

import com.bitx.wiki.model.business.d2c.Incident;
import com.bitx.wiki.model.business.enums.IncidentSeverity;
import com.bitx.wiki.model.business.enums.IncidentStatus;
import com.bitx.wiki.repository.IncidentRepository;
import com.bitx.wiki.repository.WorkspaceRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service for managing Incident entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class IncidentService {

    private static final Logger log = LoggerFactory.getLogger(IncidentService.class);

    private final IncidentRepository incidentRepository;
    private final WorkspaceRepository workspaceRepository;

    public IncidentService(IncidentRepository incidentRepository,
                           WorkspaceRepository workspaceRepository) {
        this.incidentRepository = incidentRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<Incident> getAllIncidents(String workspaceId) {
        log.debug("Fetching all incidents for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return incidentRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<Incident> getIncidentById(String workspaceId, String id) {
        log.debug("Fetching incident {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return incidentRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<Incident> getIncidentsByStatus(String workspaceId, IncidentStatus status) {
        log.debug("Fetching incidents by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return incidentRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<Incident> getIncidentsBySeverity(String workspaceId, IncidentSeverity severity) {
        log.debug("Fetching incidents by severity {} in workspace {}", severity, workspaceId);
        validateWorkspaceExists(workspaceId);
        return incidentRepository.findByWorkspaceIdAndSeverity(workspaceId, severity);
    }

    @Transactional(readOnly = true)
    public List<Incident> searchIncidents(String workspaceId, String query) {
        log.debug("Searching incidents with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return incidentRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public Incident createIncident(String workspaceId, Incident incident) {
        log.info("Creating incident in workspace {}: {}", workspaceId, incident.getTitle());
        validateWorkspaceExists(workspaceId);

        incident.setWorkspaceId(workspaceId);

        if (incident.getId() == null || incident.getId().isEmpty()) {
            incident.setId(generateIncidentId(workspaceId));
        } else {
            if (incidentRepository.existsByWorkspaceIdAndId(workspaceId, incident.getId())) {
                throw new IllegalArgumentException("Incident with ID already exists: " + incident.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        incident.setCreatedAt(now);
        incident.setUpdatedAt(now);
        incident.setReportedAt(now);

        if (incident.getSeverity() == null) {
            incident.setSeverity(IncidentSeverity.MEDIUM);
        }
        if (incident.getStatus() == null) {
            incident.setStatus(IncidentStatus.NEW);
        }

        return incidentRepository.save(incident);
    }

    @Transactional
    public Incident updateIncident(String workspaceId, String id, Incident updatedIncident) {
        log.info("Updating incident {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        Incident existing = incidentRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Incident not found: " + id));

        existing.setTitle(updatedIncident.getTitle());
        existing.setDescription(updatedIncident.getDescription());
        existing.setSeverity(updatedIncident.getSeverity());
        existing.setStatus(updatedIncident.getStatus());
        existing.setAssignee(updatedIncident.getAssignee());
        existing.setAffectedService(updatedIncident.getAffectedService());
        existing.setDigitalProductId(updatedIncident.getDigitalProductId());
        existing.setResolutionNotes(updatedIncident.getResolutionNotes());
        existing.setCategory(updatedIncident.getCategory());
        existing.setImpact(updatedIncident.getImpact());
        existing.setUrgency(updatedIncident.getUrgency());
        existing.setUpdatedAt(LocalDateTime.now());

        if (updatedIncident.getStatus() == IncidentStatus.RESOLVED && existing.getResolvedAt() == null) {
            existing.setResolvedAt(LocalDateTime.now());
        }

        return incidentRepository.save(existing);
    }

    @Transactional
    public void deleteIncident(String workspaceId, String id) {
        log.info("Deleting incident {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!incidentRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Incident not found: " + id);
        }

        incidentRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching incident statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = incidentRepository.countByWorkspaceId(workspaceId);
        long open = incidentRepository.countByWorkspaceIdAndStatus(workspaceId, IncidentStatus.NEW) +
                    incidentRepository.countByWorkspaceIdAndStatus(workspaceId, IncidentStatus.ASSIGNED) +
                    incidentRepository.countByWorkspaceIdAndStatus(workspaceId, IncidentStatus.IN_PROGRESS);
        long resolved = incidentRepository.countByWorkspaceIdAndStatus(workspaceId, IncidentStatus.RESOLVED);
        long closed = incidentRepository.countByWorkspaceIdAndStatus(workspaceId, IncidentStatus.CLOSED);

        return Map.of(
                "total", total,
                "open", open,
                "resolved", resolved,
                "closed", closed
        );
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateIncidentId(String workspaceId) {
        long count = incidentRepository.countByWorkspaceId(workspaceId);
        return String.format("INC-%03d", count + 1);
    }
}
