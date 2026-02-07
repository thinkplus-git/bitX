package com.bitx.wiki.service.d2c;

import com.bitx.wiki.model.business.d2c.Event;
import com.bitx.wiki.model.business.enums.EventStatus;
import com.bitx.wiki.repository.d2c.EventRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

@Service
@Transactional
public class EventService {

    private final EventRepository eventRepository;

    public EventService(EventRepository eventRepository) {
        this.eventRepository = eventRepository;
    }

    public List<Event> getAll(String workspaceId) {
        return eventRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<Event> getById(String workspaceId, String id) {
        return eventRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<Event> getByStatus(String workspaceId, EventStatus status) {
        return eventRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public List<Event> search(String workspaceId, String query) {
        return eventRepository.searchByQuery(workspaceId, query);
    }

    public Event create(String workspaceId, Event event) {
        event.setId(generateId());
        event.setWorkspaceId(workspaceId);
        event.setCreatedAt(LocalDateTime.now());
        event.setUpdatedAt(LocalDateTime.now());
        if (event.getDetectedAt() == null) event.setDetectedAt(LocalDateTime.now());
        if (event.getStatus() == null) event.setStatus(EventStatus.NEW);
        return eventRepository.save(event);
    }

    public Optional<Event> update(String workspaceId, String id, Event updates) {
        return eventRepository.findByWorkspaceIdAndId(workspaceId, id).map(existing -> {
            if (updates.getName() != null) existing.setName(updates.getName());
            if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
            if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
            if (updates.getSeverity() != null) existing.setSeverity(updates.getSeverity());
            if (updates.getPriority() != null) existing.setPriority(updates.getPriority());
            if (updates.getMessage() != null) existing.setMessage(updates.getMessage());
            if (updates.getAcknowledgedAt() != null) existing.setAcknowledgedAt(updates.getAcknowledgedAt());
            if (updates.getAcknowledgedBy() != null) existing.setAcknowledgedBy(updates.getAcknowledgedBy());
            if (updates.getResolvedAt() != null) existing.setResolvedAt(updates.getResolvedAt());
            if (updates.getIncidentId() != null) existing.setIncidentId(updates.getIncidentId());
            if (updates.getTags() != null) existing.setTags(updates.getTags());
            existing.setUpdatedAt(LocalDateTime.now());
            existing.setUpdatedBy(updates.getUpdatedBy());
            return eventRepository.save(existing);
        });
    }

    public boolean delete(String workspaceId, String id) {
        if (eventRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            eventRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", eventRepository.countByWorkspaceId(workspaceId));
        for (EventStatus status : EventStatus.values()) {
            stats.put(status.name().toLowerCase(), eventRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "EVT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
