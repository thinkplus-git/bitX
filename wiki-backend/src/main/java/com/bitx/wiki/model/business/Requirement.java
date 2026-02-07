package com.bitx.wiki.model.business;

import com.bitx.wiki.model.business.enums.Priority;
import com.bitx.wiki.model.business.enums.RequirementStatus;
import com.bitx.wiki.model.business.enums.RequirementType;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;
import org.springframework.data.neo4j.core.support.UUIDStringGenerator;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * Represents a requirement as a first-class business object.
 * Requirements are scoped to a workspace and support various relationships.
 */
@Node("Requirement")
public class Requirement {

    @Id
    @GeneratedValue(UUIDStringGenerator.class)
    private String nodeId;

    @Property("id")
    private String id;

    @Property("workspaceId")
    private String workspaceId;

    @Property("title")
    private String title;

    @Property("description")
    private String description;

    @Property("type")
    private RequirementType type;

    @Property("status")
    private RequirementStatus status;

    @Property("priority")
    private Priority priority;

    @Property("acceptanceCriteria")
    private String acceptanceCriteria;

    @Property("rationale")
    private String rationale;

    @Property("createdAt")
    private LocalDateTime createdAt;

    @Property("updatedAt")
    private LocalDateTime updatedAt;

    @Property("createdBy")
    private String createdBy;

    @Property("assignedTo")
    private String assignedTo;

    // Relationships
    @Relationship(type = "DEPENDS_ON", direction = Relationship.Direction.OUTGOING)
    private Set<Requirement> dependsOn = new HashSet<>();

    @Relationship(type = "PARENT_OF", direction = Relationship.Direction.OUTGOING)
    private Set<Requirement> children = new HashSet<>();

    @Relationship(type = "TRACES_TO", direction = Relationship.Direction.OUTGOING)
    private Set<Requirement> tracesTo = new HashSet<>();

    public Requirement() {}

    public Requirement(String nodeId, String id, String workspaceId, String title, String description,
                       RequirementType type, RequirementStatus status, Priority priority,
                       String acceptanceCriteria, String rationale, LocalDateTime createdAt,
                       LocalDateTime updatedAt, String createdBy, String assignedTo) {
        this.nodeId = nodeId;
        this.id = id;
        this.workspaceId = workspaceId;
        this.title = title;
        this.description = description;
        this.type = type;
        this.status = status;
        this.priority = priority;
        this.acceptanceCriteria = acceptanceCriteria;
        this.rationale = rationale;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.createdBy = createdBy;
        this.assignedTo = assignedTo;
    }

    // Getters and Setters
    public String getNodeId() { return nodeId; }
    public void setNodeId(String nodeId) { this.nodeId = nodeId; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getWorkspaceId() { return workspaceId; }
    public void setWorkspaceId(String workspaceId) { this.workspaceId = workspaceId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public RequirementType getType() { return type; }
    public void setType(RequirementType type) { this.type = type; }

    public RequirementStatus getStatus() { return status; }
    public void setStatus(RequirementStatus status) { this.status = status; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public String getAcceptanceCriteria() { return acceptanceCriteria; }
    public void setAcceptanceCriteria(String acceptanceCriteria) { this.acceptanceCriteria = acceptanceCriteria; }

    public String getRationale() { return rationale; }
    public void setRationale(String rationale) { this.rationale = rationale; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    public String getAssignedTo() { return assignedTo; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }

    public Set<Requirement> getDependsOn() { return dependsOn; }
    public void setDependsOn(Set<Requirement> dependsOn) { this.dependsOn = dependsOn; }

    public Set<Requirement> getChildren() { return children; }
    public void setChildren(Set<Requirement> children) { this.children = children; }

    public Set<Requirement> getTracesTo() { return tracesTo; }
    public void setTracesTo(Set<Requirement> tracesTo) { this.tracesTo = tracesTo; }

    // Relationship helpers
    public void addDependency(Requirement requirement) {
        this.dependsOn.add(requirement);
    }

    public void removeDependency(Requirement requirement) {
        this.dependsOn.remove(requirement);
    }

    public void addChild(Requirement requirement) {
        this.children.add(requirement);
    }

    public void removeChild(Requirement requirement) {
        this.children.remove(requirement);
    }

    public void addTrace(Requirement requirement) {
        this.tracesTo.add(requirement);
    }

    public void removeTrace(Requirement requirement) {
        this.tracesTo.remove(requirement);
    }

    // Builder pattern
    public static RequirementBuilder builder() { return new RequirementBuilder(); }

    public static class RequirementBuilder {
        private String nodeId;
        private String id;
        private String workspaceId;
        private String title;
        private String description;
        private RequirementType type = RequirementType.FUNCTIONAL;
        private RequirementStatus status = RequirementStatus.DRAFT;
        private Priority priority = Priority.MEDIUM;
        private String acceptanceCriteria;
        private String rationale;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String createdBy;
        private String assignedTo;

        public RequirementBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public RequirementBuilder id(String id) { this.id = id; return this; }
        public RequirementBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public RequirementBuilder title(String title) { this.title = title; return this; }
        public RequirementBuilder description(String description) { this.description = description; return this; }
        public RequirementBuilder type(RequirementType type) { this.type = type; return this; }
        public RequirementBuilder status(RequirementStatus status) { this.status = status; return this; }
        public RequirementBuilder priority(Priority priority) { this.priority = priority; return this; }
        public RequirementBuilder acceptanceCriteria(String acceptanceCriteria) { this.acceptanceCriteria = acceptanceCriteria; return this; }
        public RequirementBuilder rationale(String rationale) { this.rationale = rationale; return this; }
        public RequirementBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public RequirementBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public RequirementBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public RequirementBuilder assignedTo(String assignedTo) { this.assignedTo = assignedTo; return this; }

        public Requirement build() {
            return new Requirement(nodeId, id, workspaceId, title, description, type, status,
                    priority, acceptanceCriteria, rationale, createdAt, updatedAt, createdBy, assignedTo);
        }
    }
}
