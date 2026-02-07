package com.bitx.wiki.model.system.it4it;

import com.bitx.wiki.model.base.SystemEntity;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;

/**
 * IT4IT Value Stream Stage definition.
 * Represents stages within each value stream workflow.
 *
 * Examples for R2D Value Stream:
 * - Conceptualize
 * - Design
 * - Build
 * - Test
 * - Deploy
 *
 * This is system-level reference data (immutable, shared globally).
 */
@Node("IT4IT_ValueStreamStage")
public class ValueStreamStageDef extends SystemEntity {

    @Property("valueStreamId")
    private String valueStreamId;

    @Property("sortOrder")
    private Integer sortOrder;

    @Property("icon")
    private String icon;

    @Property("color")
    private String color;

    public ValueStreamStageDef() {
        super();
    }

    public ValueStreamStageDef(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                                String name, String description, String version,
                                String valueStreamId, Integer sortOrder, String icon, String color) {
        super(nodeId, id, createdAt, updatedAt, name, description, version);
        this.valueStreamId = valueStreamId;
        this.sortOrder = sortOrder;
        this.icon = icon;
        this.color = color;
    }

    // Getters and Setters
    public String getValueStreamId() { return valueStreamId; }
    public void setValueStreamId(String valueStreamId) { this.valueStreamId = valueStreamId; }

    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    // Builder
    public static ValueStreamStageDefBuilder builder() { return new ValueStreamStageDefBuilder(); }

    public static class ValueStreamStageDefBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String name;
        private String description;
        private String version = "3.0";
        private String valueStreamId;
        private Integer sortOrder;
        private String icon;
        private String color;

        public ValueStreamStageDefBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public ValueStreamStageDefBuilder id(String id) { this.id = id; return this; }
        public ValueStreamStageDefBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ValueStreamStageDefBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public ValueStreamStageDefBuilder name(String name) { this.name = name; return this; }
        public ValueStreamStageDefBuilder description(String description) { this.description = description; return this; }
        public ValueStreamStageDefBuilder version(String version) { this.version = version; return this; }
        public ValueStreamStageDefBuilder valueStreamId(String valueStreamId) { this.valueStreamId = valueStreamId; return this; }
        public ValueStreamStageDefBuilder sortOrder(Integer sortOrder) { this.sortOrder = sortOrder; return this; }
        public ValueStreamStageDefBuilder icon(String icon) { this.icon = icon; return this; }
        public ValueStreamStageDefBuilder color(String color) { this.color = color; return this; }

        public ValueStreamStageDef build() {
            return new ValueStreamStageDef(nodeId, id, createdAt, updatedAt, name, description, version,
                    valueStreamId, sortOrder, icon, color);
        }
    }
}
