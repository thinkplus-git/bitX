package com.bitx.wiki.model.business.r2d;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.DigitalProductStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Digital Product - Central entity across value streams.
 * A packaged set of IT capabilities that delivers value to customers and business stakeholders.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("DigitalProduct")
public class DigitalProduct extends WorkspaceScopedEntity {

    @Property("version")
    private String version;

    @Property("status")
    private DigitalProductStatus status;

    @Property("owner")
    private String owner;

    @Property("productManager")
    private String productManager;

    @Property("valueStreamId")
    private String valueStreamId;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "HAS_BACKLOG_ITEM", direction = Relationship.Direction.OUTGOING)
    private Set<ProductBacklogItem> backlogItems = new HashSet<>();

    public DigitalProduct() {
        super();
    }

    public DigitalProduct(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                          String workspaceId, String name, String description, String createdBy, String updatedBy,
                          String version, DigitalProductStatus status, String owner, String productManager,
                          String valueStreamId) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.version = version;
        this.status = status;
        this.owner = owner;
        this.productManager = productManager;
        this.valueStreamId = valueStreamId;
    }

    // Getters and Setters
    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public DigitalProductStatus getStatus() { return status; }
    public void setStatus(DigitalProductStatus status) { this.status = status; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public String getProductManager() { return productManager; }
    public void setProductManager(String productManager) { this.productManager = productManager; }

    public String getValueStreamId() { return valueStreamId; }
    public void setValueStreamId(String valueStreamId) { this.valueStreamId = valueStreamId; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<ProductBacklogItem> getBacklogItems() { return backlogItems; }
    public void setBacklogItems(Set<ProductBacklogItem> backlogItems) { this.backlogItems = backlogItems; }

    // Builder
    public static DigitalProductBuilder builder() { return new DigitalProductBuilder(); }

    public static class DigitalProductBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String version;
        private DigitalProductStatus status = DigitalProductStatus.CONCEPTUAL;
        private String owner;
        private String productManager;
        private String valueStreamId;

        public DigitalProductBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public DigitalProductBuilder id(String id) { this.id = id; return this; }
        public DigitalProductBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public DigitalProductBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public DigitalProductBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public DigitalProductBuilder name(String name) { this.name = name; return this; }
        public DigitalProductBuilder description(String description) { this.description = description; return this; }
        public DigitalProductBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public DigitalProductBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public DigitalProductBuilder version(String version) { this.version = version; return this; }
        public DigitalProductBuilder status(DigitalProductStatus status) { this.status = status; return this; }
        public DigitalProductBuilder owner(String owner) { this.owner = owner; return this; }
        public DigitalProductBuilder productManager(String productManager) { this.productManager = productManager; return this; }
        public DigitalProductBuilder valueStreamId(String valueStreamId) { this.valueStreamId = valueStreamId; return this; }

        public DigitalProduct build() {
            return new DigitalProduct(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, version, status, owner, productManager, valueStreamId);
        }
    }
}
