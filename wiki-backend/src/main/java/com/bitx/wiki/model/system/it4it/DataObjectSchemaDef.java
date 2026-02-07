package com.bitx.wiki.model.system.it4it;

import com.bitx.wiki.model.base.SystemEntity;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * IT4IT Data Object Schema definition.
 * Represents one of the 46 IT4IT data objects (schema/blueprint, not instances).
 *
 * Examples:
 * - Digital Product
 * - Requirement
 * - Incident
 * - Problem
 * - Change
 * - Test Case
 *
 * This is system-level reference data (immutable, shared globally).
 * Actual data object instances are created in workspaces based on these schemas.
 */
@Node("IT4IT_DataObjectSchema")
public class DataObjectSchemaDef extends SystemEntity {

    @Property("category")
    private String category;

    @Property("valueStreamId")
    private String valueStreamId;

    @Property("keyAttributes")
    private List<String> keyAttributes = new ArrayList<>();

    @Property("relationships")
    private List<String> relationships = new ArrayList<>();

    @Property("icon")
    private String icon;

    @Property("color")
    private String color;

    @Property("sortOrder")
    private Integer sortOrder;

    public DataObjectSchemaDef() {
        super();
    }

    public DataObjectSchemaDef(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                                String name, String description, String version,
                                String category, String valueStreamId, List<String> keyAttributes,
                                List<String> relationships, String icon, String color, Integer sortOrder) {
        super(nodeId, id, createdAt, updatedAt, name, description, version);
        this.category = category;
        this.valueStreamId = valueStreamId;
        this.keyAttributes = keyAttributes != null ? keyAttributes : new ArrayList<>();
        this.relationships = relationships != null ? relationships : new ArrayList<>();
        this.icon = icon;
        this.color = color;
        this.sortOrder = sortOrder;
    }

    // Getters and Setters
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getValueStreamId() { return valueStreamId; }
    public void setValueStreamId(String valueStreamId) { this.valueStreamId = valueStreamId; }

    public List<String> getKeyAttributes() { return keyAttributes; }
    public void setKeyAttributes(List<String> keyAttributes) { this.keyAttributes = keyAttributes; }

    public List<String> getRelationships() { return relationships; }
    public void setRelationships(List<String> relationships) { this.relationships = relationships; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }

    // Builder
    public static DataObjectSchemaDefBuilder builder() { return new DataObjectSchemaDefBuilder(); }

    public static class DataObjectSchemaDefBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String name;
        private String description;
        private String version = "3.0";
        private String category;
        private String valueStreamId;
        private List<String> keyAttributes = new ArrayList<>();
        private List<String> relationships = new ArrayList<>();
        private String icon;
        private String color;
        private Integer sortOrder;

        public DataObjectSchemaDefBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public DataObjectSchemaDefBuilder id(String id) { this.id = id; return this; }
        public DataObjectSchemaDefBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public DataObjectSchemaDefBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public DataObjectSchemaDefBuilder name(String name) { this.name = name; return this; }
        public DataObjectSchemaDefBuilder description(String description) { this.description = description; return this; }
        public DataObjectSchemaDefBuilder version(String version) { this.version = version; return this; }
        public DataObjectSchemaDefBuilder category(String category) { this.category = category; return this; }
        public DataObjectSchemaDefBuilder valueStreamId(String valueStreamId) { this.valueStreamId = valueStreamId; return this; }
        public DataObjectSchemaDefBuilder keyAttributes(List<String> keyAttributes) { this.keyAttributes = keyAttributes; return this; }
        public DataObjectSchemaDefBuilder relationships(List<String> relationships) { this.relationships = relationships; return this; }
        public DataObjectSchemaDefBuilder icon(String icon) { this.icon = icon; return this; }
        public DataObjectSchemaDefBuilder color(String color) { this.color = color; return this; }
        public DataObjectSchemaDefBuilder sortOrder(Integer sortOrder) { this.sortOrder = sortOrder; return this; }

        public DataObjectSchemaDef build() {
            return new DataObjectSchemaDef(nodeId, id, createdAt, updatedAt, name, description, version,
                    category, valueStreamId, keyAttributes, relationships, icon, color, sortOrder);
        }
    }
}
