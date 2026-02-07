package com.bitx.wiki.model.base;

import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;

/**
 * Base class for workspace-scoped business entities.
 * All workspace-scoped entities have a workspaceId for multi-tenant isolation.
 *
 * Examples:
 * - Requirements
 * - Digital Products
 * - Incidents
 * - Problems
 * - Changes
 * - Test Cases
 * - Defects
 */
public abstract class WorkspaceScopedEntity extends BaseEntity {

    @Property("workspaceId")
    private String workspaceId;

    @Property("name")
    private String name;

    @Property("description")
    private String description;

    @Property("createdBy")
    private String createdBy;

    @Property("updatedBy")
    private String updatedBy;

    public WorkspaceScopedEntity() {
        super();
    }

    public WorkspaceScopedEntity(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                                  String workspaceId, String name, String description,
                                  String createdBy, String updatedBy) {
        super(nodeId, id, createdAt, updatedAt);
        this.workspaceId = workspaceId;
        this.name = name;
        this.description = description;
        this.createdBy = createdBy;
        this.updatedBy = updatedBy;
    }

    // Getters and Setters
    public String getWorkspaceId() { return workspaceId; }
    public void setWorkspaceId(String workspaceId) { this.workspaceId = workspaceId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCreatedBy() { return createdBy; }
    public void setCreatedBy(String createdBy) { this.createdBy = createdBy; }

    public String getUpdatedBy() { return updatedBy; }
    public void setUpdatedBy(String updatedBy) { this.updatedBy = updatedBy; }
}
