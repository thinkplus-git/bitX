package com.bitx.wiki.model.business.r2d;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.Priority;
import com.bitx.wiki.model.business.enums.RequirementStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;

/**
 * IT4IT Requirement Item - Individual requirement within a Requirement.
 * Granular requirement specifications that can be independently tracked.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("RequirementItem")
public class RequirementItem extends WorkspaceScopedEntity {

    @Property("requirementId")
    private String requirementId;

    @Property("status")
    private RequirementStatus status;

    @Property("priority")
    private Priority priority;

    @Property("sequence")
    private Integer sequence;

    @Property("acceptanceCriteria")
    private String acceptanceCriteria;

    @Property("testable")
    private Boolean testable;

    @Property("verified")
    private Boolean verified;

    public RequirementItem() {
        super();
    }

    public RequirementItem(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                           String workspaceId, String name, String description, String createdBy, String updatedBy,
                           String requirementId, RequirementStatus status, Priority priority, Integer sequence,
                           String acceptanceCriteria, Boolean testable, Boolean verified) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.requirementId = requirementId;
        this.status = status;
        this.priority = priority;
        this.sequence = sequence;
        this.acceptanceCriteria = acceptanceCriteria;
        this.testable = testable;
        this.verified = verified;
    }

    // Getters and Setters
    public String getRequirementId() { return requirementId; }
    public void setRequirementId(String requirementId) { this.requirementId = requirementId; }

    public RequirementStatus getStatus() { return status; }
    public void setStatus(RequirementStatus status) { this.status = status; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public Integer getSequence() { return sequence; }
    public void setSequence(Integer sequence) { this.sequence = sequence; }

    public String getAcceptanceCriteria() { return acceptanceCriteria; }
    public void setAcceptanceCriteria(String acceptanceCriteria) { this.acceptanceCriteria = acceptanceCriteria; }

    public Boolean getTestable() { return testable; }
    public void setTestable(Boolean testable) { this.testable = testable; }

    public Boolean getVerified() { return verified; }
    public void setVerified(Boolean verified) { this.verified = verified; }

    // Builder
    public static RequirementItemBuilder builder() { return new RequirementItemBuilder(); }

    public static class RequirementItemBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String requirementId;
        private RequirementStatus status = RequirementStatus.DRAFT;
        private Priority priority = Priority.MEDIUM;
        private Integer sequence = 1;
        private String acceptanceCriteria;
        private Boolean testable = true;
        private Boolean verified = false;

        public RequirementItemBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public RequirementItemBuilder id(String id) { this.id = id; return this; }
        public RequirementItemBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public RequirementItemBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public RequirementItemBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public RequirementItemBuilder name(String name) { this.name = name; return this; }
        public RequirementItemBuilder description(String description) { this.description = description; return this; }
        public RequirementItemBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public RequirementItemBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public RequirementItemBuilder requirementId(String requirementId) { this.requirementId = requirementId; return this; }
        public RequirementItemBuilder status(RequirementStatus status) { this.status = status; return this; }
        public RequirementItemBuilder priority(Priority priority) { this.priority = priority; return this; }
        public RequirementItemBuilder sequence(Integer sequence) { this.sequence = sequence; return this; }
        public RequirementItemBuilder acceptanceCriteria(String acceptanceCriteria) { this.acceptanceCriteria = acceptanceCriteria; return this; }
        public RequirementItemBuilder testable(Boolean testable) { this.testable = testable; return this; }
        public RequirementItemBuilder verified(Boolean verified) { this.verified = verified; return this; }

        public RequirementItem build() {
            return new RequirementItem(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, requirementId, status, priority, sequence, acceptanceCriteria,
                    testable, verified);
        }
    }
}
