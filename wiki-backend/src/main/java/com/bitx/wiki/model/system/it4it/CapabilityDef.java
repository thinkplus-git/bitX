package com.bitx.wiki.model.system.it4it;

import com.bitx.wiki.model.base.SystemEntity;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * IT4IT Capability definition.
 * Represents one of the 35 IT4IT capabilities organized under value streams.
 *
 * Examples:
 * - Strategy Management (S2P)
 * - Requirements Management (R2D)
 * - Request Management (R2F)
 * - Incident Management (D2C)
 *
 * This is system-level reference data (immutable, shared globally).
 */
@Node("IT4IT_Capability")
public class CapabilityDef extends SystemEntity {

    @Property("valueStreamId")
    private String valueStreamId;

    @Property("category")
    private String category;

    @Property("sortOrder")
    private Integer sortOrder;

    @Property("icon")
    private String icon;

    @Relationship(type = "PRODUCES", direction = Relationship.Direction.OUTGOING)
    private List<DataObjectSchemaDef> producedDataObjects = new ArrayList<>();

    @Relationship(type = "CONSUMES", direction = Relationship.Direction.INCOMING)
    private List<DataObjectSchemaDef> consumedDataObjects = new ArrayList<>();

    public CapabilityDef() {
        super();
    }

    public CapabilityDef(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                         String name, String description, String version,
                         String valueStreamId, String category, Integer sortOrder, String icon) {
        super(nodeId, id, createdAt, updatedAt, name, description, version);
        this.valueStreamId = valueStreamId;
        this.category = category;
        this.sortOrder = sortOrder;
        this.icon = icon;
    }

    // Getters and Setters
    public String getValueStreamId() { return valueStreamId; }
    public void setValueStreamId(String valueStreamId) { this.valueStreamId = valueStreamId; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public List<DataObjectSchemaDef> getProducedDataObjects() { return producedDataObjects; }
    public void setProducedDataObjects(List<DataObjectSchemaDef> producedDataObjects) { this.producedDataObjects = producedDataObjects; }

    public List<DataObjectSchemaDef> getConsumedDataObjects() { return consumedDataObjects; }
    public void setConsumedDataObjects(List<DataObjectSchemaDef> consumedDataObjects) { this.consumedDataObjects = consumedDataObjects; }

    // Builder
    public static CapabilityDefBuilder builder() { return new CapabilityDefBuilder(); }

    public static class CapabilityDefBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String name;
        private String description;
        private String version = "3.0";
        private String valueStreamId;
        private String category;
        private Integer sortOrder;
        private String icon;

        public CapabilityDefBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public CapabilityDefBuilder id(String id) { this.id = id; return this; }
        public CapabilityDefBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public CapabilityDefBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public CapabilityDefBuilder name(String name) { this.name = name; return this; }
        public CapabilityDefBuilder description(String description) { this.description = description; return this; }
        public CapabilityDefBuilder version(String version) { this.version = version; return this; }
        public CapabilityDefBuilder valueStreamId(String valueStreamId) { this.valueStreamId = valueStreamId; return this; }
        public CapabilityDefBuilder category(String category) { this.category = category; return this; }
        public CapabilityDefBuilder sortOrder(Integer sortOrder) { this.sortOrder = sortOrder; return this; }
        public CapabilityDefBuilder icon(String icon) { this.icon = icon; return this; }

        public CapabilityDef build() {
            return new CapabilityDef(nodeId, id, createdAt, updatedAt, name, description, version,
                    valueStreamId, category, sortOrder, icon);
        }
    }
}
