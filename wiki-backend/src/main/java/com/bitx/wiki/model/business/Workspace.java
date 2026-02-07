package com.bitx.wiki.model.business;

import com.bitx.wiki.model.business.enums.WorkspaceStatus;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.support.UUIDStringGenerator;

import java.time.LocalDateTime;

/**
 * Represents a workspace (tenant container) for multi-tenant isolation.
 * All business data is scoped to a workspace.
 */
@Node("Workspace")
public class Workspace {

    @Id
    @GeneratedValue(UUIDStringGenerator.class)
    private String nodeId;

    @Property("id")
    private String id;

    @Property("name")
    private String name;

    @Property("description")
    private String description;

    @Property("status")
    private WorkspaceStatus status;

    @Property("createdAt")
    private LocalDateTime createdAt;

    @Property("updatedAt")
    private LocalDateTime updatedAt;

    @Property("createdBy")
    private String createdBy;

    public Workspace() {}

    public Workspace(String nodeId, String id, String name, String description,
                     WorkspaceStatus status, LocalDateTime createdAt, LocalDateTime updatedAt,
                     String createdBy) {
        this.nodeId = nodeId;
        this.id = id;
        this.name = name;
        this.description = description;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.createdBy = createdBy;
    }

    // Getters and Setters
    public String getNodeId() { return nodeId; }
    public void setNodeId(String nodeId) { this.nodeId = nodeId; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public WorkspaceStatus getStatus() { return status; }
    public void setStatus(WorkspaceStatus status) { this.status = status; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    // Builder pattern
    public static WorkspaceBuilder builder() { return new WorkspaceBuilder(); }

    public static class WorkspaceBuilder {
        private String nodeId;
        private String id;
        private String name;
        private String description;
        private WorkspaceStatus status = WorkspaceStatus.ACTIVE;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String createdBy;

        public WorkspaceBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public WorkspaceBuilder id(String id) { this.id = id; return this; }
        public WorkspaceBuilder name(String name) { this.name = name; return this; }
        public WorkspaceBuilder description(String description) { this.description = description; return this; }
        public WorkspaceBuilder status(WorkspaceStatus status) { this.status = status; return this; }
        public WorkspaceBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public WorkspaceBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public WorkspaceBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }

        public Workspace build() {
            return new Workspace(nodeId, id, name, description, status, createdAt, updatedAt, createdBy);
        }
    }
}
