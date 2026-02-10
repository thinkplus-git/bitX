package com.bitx.wiki.service.d2c;

import com.bitx.wiki.model.business.d2c.Incident;
import com.bitx.wiki.model.business.enums.IncidentStatus;
import com.bitx.wiki.repository.d2c.IncidentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class IncidentService {

    private final IncidentRepository incidentRepository;

    public IncidentService(IncidentRepository incidentRepository) {
        this.incidentRepository = incidentRepository;
    }

    public List<Incident> getAll(String workspaceId) {
        return incidentRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<Incident> getById(String workspaceId, String id) {
        return incidentRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<Incident> getByStatus(String workspaceId, IncidentStatus status) {
        return incidentRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public List<Incident> getByAssignedTo(String workspaceId, String assignedTo) {
        return incidentRepository.findByWorkspaceIdAndAssignedTo(workspaceId, assignedTo);
    }

    public List<Incident> search(String workspaceId, String query) {
        return incidentRepository.searchByQuery(workspaceId, query);
    }

    public Incident create(String workspaceId, Incident incident) {
        incident.setId(generateId());
        incident.setWorkspaceId(workspaceId);
        incident.setCreatedAt(LocalDateTime.now());
        incident.setUpdatedAt(LocalDateTime.now());
        incident.setReportedAt(LocalDateTime.now());
        if (incident.getStatus() == null) incident.setStatus(IncidentStatus.NEW);
        return incidentRepository.save(incident);
    }

    public Optional<Incident> update(String workspaceId, String id, Incident updates) {
        return incidentRepository.findByWorkspaceIdAndId(workspaceId, id).map(existing -> {
            if (updates.getName() != null) existing.setName(updates.getName());
            if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
            if (updates.getTitle() != null) existing.setTitle(updates.getTitle());
            if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
            if (updates.getSeverity() != null) existing.setSeverity(updates.getSeverity());
            if (updates.getImpact() != null) existing.setImpact(updates.getImpact());
            if (updates.getUrgency() != null) existing.setUrgency(updates.getUrgency());
            if (updates.getCategory() != null) existing.setCategory(updates.getCategory());
            if (updates.getAssignee() != null) existing.setAssignee(updates.getAssignee());
            if (updates.getAffectedService() != null) existing.setAffectedService(updates.getAffectedService());
            if (updates.getDigitalProductId() != null) existing.setDigitalProductId(updates.getDigitalProductId());
            if (updates.getResolvedAt() != null) existing.setResolvedAt(updates.getResolvedAt());
            if (updates.getResolutionNotes() != null) existing.setResolutionNotes(updates.getResolutionNotes());
            existing.setUpdatedAt(LocalDateTime.now());
            existing.setUpdatedBy(updates.getUpdatedBy());
            return incidentRepository.save(existing);
        });
    }

    public boolean delete(String workspaceId, String id) {
        if (incidentRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            incidentRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", incidentRepository.countByWorkspaceId(workspaceId));
        for (IncidentStatus status : IncidentStatus.values()) {
            stats.put(status.name().toLowerCase(), incidentRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "INC-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private String generateIncidentNumber() {
        return "INC" + System.currentTimeMillis();
    }
}
