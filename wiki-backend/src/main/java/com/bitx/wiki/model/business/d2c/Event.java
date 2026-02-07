package com.bitx.wiki.model.business.d2c;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.EventStatus;
import com.bitx.wiki.model.business.enums.Priority;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Event - System or monitoring event.
 * Represents events detected by monitoring systems that may lead to incidents.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("Event")
public class Event extends WorkspaceScopedEntity {

    @Property("sourceSystem")
    private String sourceSystem;

    @Property("eventType")
    private String eventType;

    @Property("status")
    private EventStatus status;

    @Property("severity")
    private String severity;

    @Property("priority")
    private Priority priority;

    @Property("configurationItemId")
    private String configurationItemId;

    @Property("serviceInstanceId")
    private String serviceInstanceId;

    @Property("occurredAt")
    private LocalDateTime occurredAt;

    @Property("detectedAt")
    private LocalDateTime detectedAt;

    @Property("acknowledgedAt")
    private LocalDateTime acknowledgedAt;

    @Property("acknowledgedBy")
    private String acknowledgedBy;

    @Property("resolvedAt")
    private LocalDateTime resolvedAt;

    @Property("message")
    private String message;

    @Property("rawData")
    private String rawData;

    @Property("correlationId")
    private String correlationId;

    @Property("incidentId")
    private String incidentId;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public Event() {
        super();
    }

    public Event(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                 String workspaceId, String name, String description, String createdBy, String updatedBy,
                 String sourceSystem, String eventType, EventStatus status, String severity, Priority priority,
                 String configurationItemId, String serviceInstanceId, LocalDateTime occurredAt,
                 LocalDateTime detectedAt, LocalDateTime acknowledgedAt, String acknowledgedBy,
                 LocalDateTime resolvedAt, String message, String rawData, String correlationId, String incidentId) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.sourceSystem = sourceSystem;
        this.eventType = eventType;
        this.status = status;
        this.severity = severity;
        this.priority = priority;
        this.configurationItemId = configurationItemId;
        this.serviceInstanceId = serviceInstanceId;
        this.occurredAt = occurredAt;
        this.detectedAt = detectedAt;
        this.acknowledgedAt = acknowledgedAt;
        this.acknowledgedBy = acknowledgedBy;
        this.resolvedAt = resolvedAt;
        this.message = message;
        this.rawData = rawData;
        this.correlationId = correlationId;
        this.incidentId = incidentId;
    }

    // Getters and Setters
    public String getSourceSystem() { return sourceSystem; }
    public void setSourceSystem(String sourceSystem) { this.sourceSystem = sourceSystem; }

    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }

    public EventStatus getStatus() { return status; }
    public void setStatus(EventStatus status) { this.status = status; }

    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public String getConfigurationItemId() { return configurationItemId; }
    public void setConfigurationItemId(String configurationItemId) { this.configurationItemId = configurationItemId; }

    public String getServiceInstanceId() { return serviceInstanceId; }
    public void setServiceInstanceId(String serviceInstanceId) { this.serviceInstanceId = serviceInstanceId; }

    public LocalDateTime getOccurredAt() { return occurredAt; }
    public void setOccurredAt(LocalDateTime occurredAt) { this.occurredAt = occurredAt; }

    public LocalDateTime getDetectedAt() { return detectedAt; }
    public void setDetectedAt(LocalDateTime detectedAt) { this.detectedAt = detectedAt; }

    public LocalDateTime getAcknowledgedAt() { return acknowledgedAt; }
    public void setAcknowledgedAt(LocalDateTime acknowledgedAt) { this.acknowledgedAt = acknowledgedAt; }

    public String getAcknowledgedBy() { return acknowledgedBy; }
    public void setAcknowledgedBy(String acknowledgedBy) { this.acknowledgedBy = acknowledgedBy; }

    public LocalDateTime getResolvedAt() { return resolvedAt; }
    public void setResolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public String getRawData() { return rawData; }
    public void setRawData(String rawData) { this.rawData = rawData; }

    public String getCorrelationId() { return correlationId; }
    public void setCorrelationId(String correlationId) { this.correlationId = correlationId; }

    public String getIncidentId() { return incidentId; }
    public void setIncidentId(String incidentId) { this.incidentId = incidentId; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static EventBuilder builder() { return new EventBuilder(); }

    public static class EventBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String sourceSystem;
        private String eventType = "Alert";
        private EventStatus status = EventStatus.NEW;
        private String severity = "Medium";
        private Priority priority = Priority.MEDIUM;
        private String configurationItemId;
        private String serviceInstanceId;
        private LocalDateTime occurredAt;
        private LocalDateTime detectedAt;
        private LocalDateTime acknowledgedAt;
        private String acknowledgedBy;
        private LocalDateTime resolvedAt;
        private String message;
        private String rawData;
        private String correlationId;
        private String incidentId;

        public EventBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public EventBuilder id(String id) { this.id = id; return this; }
        public EventBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public EventBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public EventBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public EventBuilder name(String name) { this.name = name; return this; }
        public EventBuilder description(String description) { this.description = description; return this; }
        public EventBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public EventBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public EventBuilder sourceSystem(String sourceSystem) { this.sourceSystem = sourceSystem; return this; }
        public EventBuilder eventType(String eventType) { this.eventType = eventType; return this; }
        public EventBuilder status(EventStatus status) { this.status = status; return this; }
        public EventBuilder severity(String severity) { this.severity = severity; return this; }
        public EventBuilder priority(Priority priority) { this.priority = priority; return this; }
        public EventBuilder configurationItemId(String configurationItemId) { this.configurationItemId = configurationItemId; return this; }
        public EventBuilder serviceInstanceId(String serviceInstanceId) { this.serviceInstanceId = serviceInstanceId; return this; }
        public EventBuilder occurredAt(LocalDateTime occurredAt) { this.occurredAt = occurredAt; return this; }
        public EventBuilder detectedAt(LocalDateTime detectedAt) { this.detectedAt = detectedAt; return this; }
        public EventBuilder acknowledgedAt(LocalDateTime acknowledgedAt) { this.acknowledgedAt = acknowledgedAt; return this; }
        public EventBuilder acknowledgedBy(String acknowledgedBy) { this.acknowledgedBy = acknowledgedBy; return this; }
        public EventBuilder resolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; return this; }
        public EventBuilder message(String message) { this.message = message; return this; }
        public EventBuilder rawData(String rawData) { this.rawData = rawData; return this; }
        public EventBuilder correlationId(String correlationId) { this.correlationId = correlationId; return this; }
        public EventBuilder incidentId(String incidentId) { this.incidentId = incidentId; return this; }

        public Event build() {
            return new Event(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, sourceSystem, eventType, status, severity, priority,
                    configurationItemId, serviceInstanceId, occurredAt, detectedAt, acknowledgedAt,
                    acknowledgedBy, resolvedAt, message, rawData, correlationId, incidentId);
        }
    }
}
