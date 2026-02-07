package com.bitx.wiki.model.business.d2c;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.IncidentSeverity;
import com.bitx.wiki.model.business.enums.IncidentStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Incident - Unplanned interruption to an IT service.
 * The primary objective of Incident Management is to return the IT Service
 * to customers as quickly as possible.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("Incident")
public class Incident extends WorkspaceScopedEntity {

    @Property("title")
    private String title;

    @Property("severity")
    private IncidentSeverity severity;

    @Property("status")
    private IncidentStatus status;

    @Property("assignee")
    private String assignee;

    @Property("affectedService")
    private String affectedService;

    @Property("digitalProductId")
    private String digitalProductId;

    @Property("reportedAt")
    private LocalDateTime reportedAt;

    @Property("resolvedAt")
    private LocalDateTime resolvedAt;

    @Property("resolutionNotes")
    private String resolutionNotes;

    @Property("category")
    private String category;

    @Property("impact")
    private String impact;

    @Property("urgency")
    private String urgency;

    @Relationship(type = "ESCALATES_TO", direction = Relationship.Direction.OUTGOING)
    private Set<Problem> escalatedProblems = new HashSet<>();

    @Relationship(type = "RELATED_TO", direction = Relationship.Direction.OUTGOING)
    private Set<Incident> relatedIncidents = new HashSet<>();

    public Incident() {
        super();
    }

    public Incident(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                    String workspaceId, String name, String description, String createdBy, String updatedBy,
                    String title, IncidentSeverity severity, IncidentStatus status, String assignee,
                    String affectedService, String digitalProductId, LocalDateTime reportedAt,
                    LocalDateTime resolvedAt, String resolutionNotes, String category, String impact, String urgency) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.title = title;
        this.severity = severity;
        this.status = status;
        this.assignee = assignee;
        this.affectedService = affectedService;
        this.digitalProductId = digitalProductId;
        this.reportedAt = reportedAt;
        this.resolvedAt = resolvedAt;
        this.resolutionNotes = resolutionNotes;
        this.category = category;
        this.impact = impact;
        this.urgency = urgency;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public IncidentSeverity getSeverity() { return severity; }
    public void setSeverity(IncidentSeverity severity) { this.severity = severity; }

    public IncidentStatus getStatus() { return status; }
    public void setStatus(IncidentStatus status) { this.status = status; }

    public String getAssignee() { return assignee; }
    public void setAssignee(String assignee) { this.assignee = assignee; }

    public String getAffectedService() { return affectedService; }
    public void setAffectedService(String affectedService) { this.affectedService = affectedService; }

    public String getDigitalProductId() { return digitalProductId; }
    public void setDigitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; }

    public LocalDateTime getReportedAt() { return reportedAt; }
    public void setReportedAt(LocalDateTime reportedAt) { this.reportedAt = reportedAt; }

    public LocalDateTime getResolvedAt() { return resolvedAt; }
    public void setResolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; }

    public String getResolutionNotes() { return resolutionNotes; }
    public void setResolutionNotes(String resolutionNotes) { this.resolutionNotes = resolutionNotes; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getImpact() { return impact; }
    public void setImpact(String impact) { this.impact = impact; }

    public String getUrgency() { return urgency; }
    public void setUrgency(String urgency) { this.urgency = urgency; }

    public Set<Problem> getEscalatedProblems() { return escalatedProblems; }
    public void setEscalatedProblems(Set<Problem> escalatedProblems) { this.escalatedProblems = escalatedProblems; }

    public Set<Incident> getRelatedIncidents() { return relatedIncidents; }
    public void setRelatedIncidents(Set<Incident> relatedIncidents) { this.relatedIncidents = relatedIncidents; }

    // Builder
    public static IncidentBuilder builder() { return new IncidentBuilder(); }

    public static class IncidentBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String title;
        private IncidentSeverity severity = IncidentSeverity.MEDIUM;
        private IncidentStatus status = IncidentStatus.NEW;
        private String assignee;
        private String affectedService;
        private String digitalProductId;
        private LocalDateTime reportedAt;
        private LocalDateTime resolvedAt;
        private String resolutionNotes;
        private String category;
        private String impact;
        private String urgency;

        public IncidentBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public IncidentBuilder id(String id) { this.id = id; return this; }
        public IncidentBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public IncidentBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public IncidentBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public IncidentBuilder name(String name) { this.name = name; return this; }
        public IncidentBuilder description(String description) { this.description = description; return this; }
        public IncidentBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public IncidentBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public IncidentBuilder title(String title) { this.title = title; return this; }
        public IncidentBuilder severity(IncidentSeverity severity) { this.severity = severity; return this; }
        public IncidentBuilder status(IncidentStatus status) { this.status = status; return this; }
        public IncidentBuilder assignee(String assignee) { this.assignee = assignee; return this; }
        public IncidentBuilder affectedService(String affectedService) { this.affectedService = affectedService; return this; }
        public IncidentBuilder digitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; return this; }
        public IncidentBuilder reportedAt(LocalDateTime reportedAt) { this.reportedAt = reportedAt; return this; }
        public IncidentBuilder resolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; return this; }
        public IncidentBuilder resolutionNotes(String resolutionNotes) { this.resolutionNotes = resolutionNotes; return this; }
        public IncidentBuilder category(String category) { this.category = category; return this; }
        public IncidentBuilder impact(String impact) { this.impact = impact; return this; }
        public IncidentBuilder urgency(String urgency) { this.urgency = urgency; return this; }

        public Incident build() {
            return new Incident(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, title, severity, status, assignee, affectedService,
                    digitalProductId, reportedAt, resolvedAt, resolutionNotes, category, impact, urgency);
        }
    }
}
