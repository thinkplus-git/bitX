package com.bitx.wiki.model.business.d2c;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.ChangeStatus;
import com.bitx.wiki.model.business.enums.ChangeType;
import com.bitx.wiki.model.business.enums.Priority;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Change - The addition, modification, or removal of anything that could affect IT services.
 * The primary objective of Change Management is to enable beneficial changes to be made
 * with minimum disruption to services.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("Change")
public class Change extends WorkspaceScopedEntity {

    @Property("title")
    private String title;

    @Property("type")
    private ChangeType type;

    @Property("status")
    private ChangeStatus status;

    @Property("priority")
    private Priority priority;

    @Property("assignee")
    private String assignee;

    @Property("approver")
    private String approver;

    @Property("affectedService")
    private String affectedService;

    @Property("digitalProductId")
    private String digitalProductId;

    @Property("justification")
    private String justification;

    @Property("riskAssessment")
    private String riskAssessment;

    @Property("backoutPlan")
    private String backoutPlan;

    @Property("implementationPlan")
    private String implementationPlan;

    @Property("scheduledStart")
    private LocalDateTime scheduledStart;

    @Property("scheduledEnd")
    private LocalDateTime scheduledEnd;

    @Property("actualStart")
    private LocalDateTime actualStart;

    @Property("actualEnd")
    private LocalDateTime actualEnd;

    @Property("category")
    private String category;

    @Relationship(type = "RELATED_TO", direction = Relationship.Direction.OUTGOING)
    private Set<Change> relatedChanges = new HashSet<>();

    public Change() {
        super();
    }

    public Change(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                  String workspaceId, String name, String description, String createdBy, String updatedBy,
                  String title, ChangeType type, ChangeStatus status, Priority priority,
                  String assignee, String approver, String affectedService, String digitalProductId,
                  String justification, String riskAssessment, String backoutPlan, String implementationPlan,
                  LocalDateTime scheduledStart, LocalDateTime scheduledEnd,
                  LocalDateTime actualStart, LocalDateTime actualEnd, String category) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.title = title;
        this.type = type;
        this.status = status;
        this.priority = priority;
        this.assignee = assignee;
        this.approver = approver;
        this.affectedService = affectedService;
        this.digitalProductId = digitalProductId;
        this.justification = justification;
        this.riskAssessment = riskAssessment;
        this.backoutPlan = backoutPlan;
        this.implementationPlan = implementationPlan;
        this.scheduledStart = scheduledStart;
        this.scheduledEnd = scheduledEnd;
        this.actualStart = actualStart;
        this.actualEnd = actualEnd;
        this.category = category;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public ChangeType getType() { return type; }
    public void setType(ChangeType type) { this.type = type; }

    public ChangeStatus getStatus() { return status; }
    public void setStatus(ChangeStatus status) { this.status = status; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public String getAssignee() { return assignee; }
    public void setAssignee(String assignee) { this.assignee = assignee; }

    public String getApprover() { return approver; }
    public void setApprover(String approver) { this.approver = approver; }

    public String getAffectedService() { return affectedService; }
    public void setAffectedService(String affectedService) { this.affectedService = affectedService; }

    public String getDigitalProductId() { return digitalProductId; }
    public void setDigitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; }

    public String getJustification() { return justification; }
    public void setJustification(String justification) { this.justification = justification; }

    public String getRiskAssessment() { return riskAssessment; }
    public void setRiskAssessment(String riskAssessment) { this.riskAssessment = riskAssessment; }

    public String getBackoutPlan() { return backoutPlan; }
    public void setBackoutPlan(String backoutPlan) { this.backoutPlan = backoutPlan; }

    public String getImplementationPlan() { return implementationPlan; }
    public void setImplementationPlan(String implementationPlan) { this.implementationPlan = implementationPlan; }

    public LocalDateTime getScheduledStart() { return scheduledStart; }
    public void setScheduledStart(LocalDateTime scheduledStart) { this.scheduledStart = scheduledStart; }

    public LocalDateTime getScheduledEnd() { return scheduledEnd; }
    public void setScheduledEnd(LocalDateTime scheduledEnd) { this.scheduledEnd = scheduledEnd; }

    public LocalDateTime getActualStart() { return actualStart; }
    public void setActualStart(LocalDateTime actualStart) { this.actualStart = actualStart; }

    public LocalDateTime getActualEnd() { return actualEnd; }
    public void setActualEnd(LocalDateTime actualEnd) { this.actualEnd = actualEnd; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public Set<Change> getRelatedChanges() { return relatedChanges; }
    public void setRelatedChanges(Set<Change> relatedChanges) { this.relatedChanges = relatedChanges; }

    // Builder
    public static ChangeBuilder builder() { return new ChangeBuilder(); }

    public static class ChangeBuilder {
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
        private ChangeType type = ChangeType.NORMAL;
        private ChangeStatus status = ChangeStatus.DRAFT;
        private Priority priority = Priority.MEDIUM;
        private String assignee;
        private String approver;
        private String affectedService;
        private String digitalProductId;
        private String justification;
        private String riskAssessment;
        private String backoutPlan;
        private String implementationPlan;
        private LocalDateTime scheduledStart;
        private LocalDateTime scheduledEnd;
        private LocalDateTime actualStart;
        private LocalDateTime actualEnd;
        private String category;

        public ChangeBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public ChangeBuilder id(String id) { this.id = id; return this; }
        public ChangeBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ChangeBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public ChangeBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public ChangeBuilder name(String name) { this.name = name; return this; }
        public ChangeBuilder description(String description) { this.description = description; return this; }
        public ChangeBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public ChangeBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public ChangeBuilder title(String title) { this.title = title; return this; }
        public ChangeBuilder type(ChangeType type) { this.type = type; return this; }
        public ChangeBuilder status(ChangeStatus status) { this.status = status; return this; }
        public ChangeBuilder priority(Priority priority) { this.priority = priority; return this; }
        public ChangeBuilder assignee(String assignee) { this.assignee = assignee; return this; }
        public ChangeBuilder approver(String approver) { this.approver = approver; return this; }
        public ChangeBuilder affectedService(String affectedService) { this.affectedService = affectedService; return this; }
        public ChangeBuilder digitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; return this; }
        public ChangeBuilder justification(String justification) { this.justification = justification; return this; }
        public ChangeBuilder riskAssessment(String riskAssessment) { this.riskAssessment = riskAssessment; return this; }
        public ChangeBuilder backoutPlan(String backoutPlan) { this.backoutPlan = backoutPlan; return this; }
        public ChangeBuilder implementationPlan(String implementationPlan) { this.implementationPlan = implementationPlan; return this; }
        public ChangeBuilder scheduledStart(LocalDateTime scheduledStart) { this.scheduledStart = scheduledStart; return this; }
        public ChangeBuilder scheduledEnd(LocalDateTime scheduledEnd) { this.scheduledEnd = scheduledEnd; return this; }
        public ChangeBuilder actualStart(LocalDateTime actualStart) { this.actualStart = actualStart; return this; }
        public ChangeBuilder actualEnd(LocalDateTime actualEnd) { this.actualEnd = actualEnd; return this; }
        public ChangeBuilder category(String category) { this.category = category; return this; }

        public Change build() {
            return new Change(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, title, type, status, priority, assignee, approver,
                    affectedService, digitalProductId, justification, riskAssessment, backoutPlan,
                    implementationPlan, scheduledStart, scheduledEnd, actualStart, actualEnd, category);
        }
    }
}
