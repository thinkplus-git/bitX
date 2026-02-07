package com.bitx.wiki.model.business.r2f;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.ServiceCatalogStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Service Catalog - Published catalog of available services.
 * Container for catalog entries that can be browsed and ordered.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("ServiceCatalog")
public class ServiceCatalog extends WorkspaceScopedEntity {

    @Property("status")
    private ServiceCatalogStatus status;

    @Property("version")
    private String version;

    @Property("owner")
    private String owner;

    @Property("publishedAt")
    private LocalDateTime publishedAt;

    @Property("effectiveDate")
    private LocalDateTime effectiveDate;

    @Property("expirationDate")
    private LocalDateTime expirationDate;

    @Property("audience")
    private String audience;

    @Property("category")
    private String category;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "HAS_ENTRY", direction = Relationship.Direction.OUTGOING)
    private Set<CatalogEntry> entries = new HashSet<>();

    public ServiceCatalog() {
        super();
    }

    public ServiceCatalog(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                          String workspaceId, String name, String description, String createdBy, String updatedBy,
                          ServiceCatalogStatus status, String version, String owner, LocalDateTime publishedAt,
                          LocalDateTime effectiveDate, LocalDateTime expirationDate, String audience, String category) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.status = status;
        this.version = version;
        this.owner = owner;
        this.publishedAt = publishedAt;
        this.effectiveDate = effectiveDate;
        this.expirationDate = expirationDate;
        this.audience = audience;
        this.category = category;
    }

    // Getters and Setters
    public ServiceCatalogStatus getStatus() { return status; }
    public void setStatus(ServiceCatalogStatus status) { this.status = status; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public LocalDateTime getPublishedAt() { return publishedAt; }
    public void setPublishedAt(LocalDateTime publishedAt) { this.publishedAt = publishedAt; }

    public LocalDateTime getEffectiveDate() { return effectiveDate; }
    public void setEffectiveDate(LocalDateTime effectiveDate) { this.effectiveDate = effectiveDate; }

    public LocalDateTime getExpirationDate() { return expirationDate; }
    public void setExpirationDate(LocalDateTime expirationDate) { this.expirationDate = expirationDate; }

    public String getAudience() { return audience; }
    public void setAudience(String audience) { this.audience = audience; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<CatalogEntry> getEntries() { return entries; }
    public void setEntries(Set<CatalogEntry> entries) { this.entries = entries; }

    // Builder
    public static ServiceCatalogBuilder builder() { return new ServiceCatalogBuilder(); }

    public static class ServiceCatalogBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private ServiceCatalogStatus status = ServiceCatalogStatus.DRAFT;
        private String version = "1.0";
        private String owner;
        private LocalDateTime publishedAt;
        private LocalDateTime effectiveDate;
        private LocalDateTime expirationDate;
        private String audience;
        private String category;

        public ServiceCatalogBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public ServiceCatalogBuilder id(String id) { this.id = id; return this; }
        public ServiceCatalogBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ServiceCatalogBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public ServiceCatalogBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public ServiceCatalogBuilder name(String name) { this.name = name; return this; }
        public ServiceCatalogBuilder description(String description) { this.description = description; return this; }
        public ServiceCatalogBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public ServiceCatalogBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public ServiceCatalogBuilder status(ServiceCatalogStatus status) { this.status = status; return this; }
        public ServiceCatalogBuilder version(String version) { this.version = version; return this; }
        public ServiceCatalogBuilder owner(String owner) { this.owner = owner; return this; }
        public ServiceCatalogBuilder publishedAt(LocalDateTime publishedAt) { this.publishedAt = publishedAt; return this; }
        public ServiceCatalogBuilder effectiveDate(LocalDateTime effectiveDate) { this.effectiveDate = effectiveDate; return this; }
        public ServiceCatalogBuilder expirationDate(LocalDateTime expirationDate) { this.expirationDate = expirationDate; return this; }
        public ServiceCatalogBuilder audience(String audience) { this.audience = audience; return this; }
        public ServiceCatalogBuilder category(String category) { this.category = category; return this; }

        public ServiceCatalog build() {
            return new ServiceCatalog(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, status, version, owner, publishedAt, effectiveDate, expirationDate,
                    audience, category);
        }
    }
}
