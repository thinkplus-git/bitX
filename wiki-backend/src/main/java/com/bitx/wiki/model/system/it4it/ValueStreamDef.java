package com.bitx.wiki.model.system.it4it;

import com.bitx.wiki.model.base.SystemEntity;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * IT4IT Value Stream definition.
 * Represents the four IT4IT value streams:
 * - S2P (Strategy to Portfolio)
 * - R2D (Requirement to Deploy)
 * - R2F (Request to Fulfill)
 * - D2C (Detect to Correct)
 *
 * This is system-level reference data (immutable, shared globally).
 */
@Node("IT4IT_ValueStream")
public class ValueStreamDef extends SystemEntity {

    @Property("abbreviation")
    private String abbreviation;

    @Property("sortOrder")
    private Integer sortOrder;

    @Property("color")
    private String color;

    @Property("icon")
    private String icon;

    @Relationship(type = "HAS_CAPABILITY", direction = Relationship.Direction.OUTGOING)
    private List<CapabilityDef> capabilities = new ArrayList<>();

    @Relationship(type = "HAS_STAGE", direction = Relationship.Direction.OUTGOING)
    private List<ValueStreamStageDef> stages = new ArrayList<>();

    public ValueStreamDef() {
        super();
    }

    public ValueStreamDef(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                          String name, String description, String version,
                          String abbreviation, Integer sortOrder, String color, String icon) {
        super(nodeId, id, createdAt, updatedAt, name, description, version);
        this.abbreviation = abbreviation;
        this.sortOrder = sortOrder;
        this.color = color;
        this.icon = icon;
    }

    // Getters and Setters
    public String getAbbreviation() { return abbreviation; }
    public void setAbbreviation(String abbreviation) { this.abbreviation = abbreviation; }

    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }

    public String getColor() { return color; }
    public void setColor(String color) { this.color = color; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public List<CapabilityDef> getCapabilities() { return capabilities; }
    public void setCapabilities(List<CapabilityDef> capabilities) { this.capabilities = capabilities; }

    public List<ValueStreamStageDef> getStages() { return stages; }
    public void setStages(List<ValueStreamStageDef> stages) { this.stages = stages; }

    // Builder
    public static ValueStreamDefBuilder builder() { return new ValueStreamDefBuilder(); }

    public static class ValueStreamDefBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String name;
        private String description;
        private String version = "3.0";
        private String abbreviation;
        private Integer sortOrder;
        private String color;
        private String icon;

        public ValueStreamDefBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public ValueStreamDefBuilder id(String id) { this.id = id; return this; }
        public ValueStreamDefBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ValueStreamDefBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public ValueStreamDefBuilder name(String name) { this.name = name; return this; }
        public ValueStreamDefBuilder description(String description) { this.description = description; return this; }
        public ValueStreamDefBuilder version(String version) { this.version = version; return this; }
        public ValueStreamDefBuilder abbreviation(String abbreviation) { this.abbreviation = abbreviation; return this; }
        public ValueStreamDefBuilder sortOrder(Integer sortOrder) { this.sortOrder = sortOrder; return this; }
        public ValueStreamDefBuilder color(String color) { this.color = color; return this; }
        public ValueStreamDefBuilder icon(String icon) { this.icon = icon; return this; }

        public ValueStreamDef build() {
            return new ValueStreamDef(nodeId, id, createdAt, updatedAt, name, description, version,
                    abbreviation, sortOrder, color, icon);
        }
    }
}
