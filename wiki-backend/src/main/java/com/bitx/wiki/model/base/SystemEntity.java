package com.bitx.wiki.model.base;

import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;

/**
 * Base class for system-level entities (global, read-only reference data).
 * System entities are shared across all workspaces and represent immutable
 * reference data such as IT4IT schema definitions.
 *
 * Examples:
 * - IT4IT Value Streams
 * - IT4IT Capabilities
 * - IT4IT Data Object Schemas
 * - Navigation templates (Phase, Category, WikiPage)
 */
public abstract class SystemEntity extends BaseEntity {

    @Property("name")
    private String name;

    @Property("description")
    private String description;

    @Property("version")
    private String version;

    public SystemEntity() {
        super();
    }

    public SystemEntity(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                        String name, String description, String version) {
        super(nodeId, id, createdAt, updatedAt);
        this.name = name;
        this.description = description;
        this.version = version;
    }

    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }
}
