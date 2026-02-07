package com.bitx.wiki.model.business.r2f;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.CatalogEntryStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Catalog Entry - Individual item in a service catalog.
 * Represents a service or product that can be ordered.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("CatalogEntry")
public class CatalogEntry extends WorkspaceScopedEntity {

    @Property("catalogId")
    private String catalogId;

    @Property("status")
    private CatalogEntryStatus status;

    @Property("category")
    private String category;

    @Property("subcategory")
    private String subcategory;

    @Property("serviceType")
    private String serviceType;

    @Property("icon")
    private String icon;

    @Property("imageUrl")
    private String imageUrl;

    @Property("documentationUrl")
    private String documentationUrl;

    @Property("slaLevel")
    private String slaLevel;

    @Property("deliveryTime")
    private String deliveryTime;

    @Property("supportLevel")
    private String supportLevel;

    @Property("featured")
    private Boolean featured;

    @Property("sortOrder")
    private Integer sortOrder;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "HAS_OFFER", direction = Relationship.Direction.OUTGOING)
    private Set<Offer> offers = new HashSet<>();

    public CatalogEntry() {
        super();
    }

    public CatalogEntry(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                        String workspaceId, String name, String description, String createdBy, String updatedBy,
                        String catalogId, CatalogEntryStatus status, String category, String subcategory,
                        String serviceType, String icon, String imageUrl, String documentationUrl,
                        String slaLevel, String deliveryTime, String supportLevel, Boolean featured, Integer sortOrder) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.catalogId = catalogId;
        this.status = status;
        this.category = category;
        this.subcategory = subcategory;
        this.serviceType = serviceType;
        this.icon = icon;
        this.imageUrl = imageUrl;
        this.documentationUrl = documentationUrl;
        this.slaLevel = slaLevel;
        this.deliveryTime = deliveryTime;
        this.supportLevel = supportLevel;
        this.featured = featured;
        this.sortOrder = sortOrder;
    }

    // Getters and Setters
    public String getCatalogId() { return catalogId; }
    public void setCatalogId(String catalogId) { this.catalogId = catalogId; }

    public CatalogEntryStatus getStatus() { return status; }
    public void setStatus(CatalogEntryStatus status) { this.status = status; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getSubcategory() { return subcategory; }
    public void setSubcategory(String subcategory) { this.subcategory = subcategory; }

    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public String getDocumentationUrl() { return documentationUrl; }
    public void setDocumentationUrl(String documentationUrl) { this.documentationUrl = documentationUrl; }

    public String getSlaLevel() { return slaLevel; }
    public void setSlaLevel(String slaLevel) { this.slaLevel = slaLevel; }

    public String getDeliveryTime() { return deliveryTime; }
    public void setDeliveryTime(String deliveryTime) { this.deliveryTime = deliveryTime; }

    public String getSupportLevel() { return supportLevel; }
    public void setSupportLevel(String supportLevel) { this.supportLevel = supportLevel; }

    public Boolean getFeatured() { return featured; }
    public void setFeatured(Boolean featured) { this.featured = featured; }

    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<Offer> getOffers() { return offers; }
    public void setOffers(Set<Offer> offers) { this.offers = offers; }

    // Builder
    public static CatalogEntryBuilder builder() { return new CatalogEntryBuilder(); }

    public static class CatalogEntryBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String catalogId;
        private CatalogEntryStatus status = CatalogEntryStatus.DRAFT;
        private String category;
        private String subcategory;
        private String serviceType;
        private String icon;
        private String imageUrl;
        private String documentationUrl;
        private String slaLevel = "Standard";
        private String deliveryTime;
        private String supportLevel = "Standard";
        private Boolean featured = false;
        private Integer sortOrder = 0;

        public CatalogEntryBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public CatalogEntryBuilder id(String id) { this.id = id; return this; }
        public CatalogEntryBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public CatalogEntryBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public CatalogEntryBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public CatalogEntryBuilder name(String name) { this.name = name; return this; }
        public CatalogEntryBuilder description(String description) { this.description = description; return this; }
        public CatalogEntryBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public CatalogEntryBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public CatalogEntryBuilder catalogId(String catalogId) { this.catalogId = catalogId; return this; }
        public CatalogEntryBuilder status(CatalogEntryStatus status) { this.status = status; return this; }
        public CatalogEntryBuilder category(String category) { this.category = category; return this; }
        public CatalogEntryBuilder subcategory(String subcategory) { this.subcategory = subcategory; return this; }
        public CatalogEntryBuilder serviceType(String serviceType) { this.serviceType = serviceType; return this; }
        public CatalogEntryBuilder icon(String icon) { this.icon = icon; return this; }
        public CatalogEntryBuilder imageUrl(String imageUrl) { this.imageUrl = imageUrl; return this; }
        public CatalogEntryBuilder documentationUrl(String documentationUrl) { this.documentationUrl = documentationUrl; return this; }
        public CatalogEntryBuilder slaLevel(String slaLevel) { this.slaLevel = slaLevel; return this; }
        public CatalogEntryBuilder deliveryTime(String deliveryTime) { this.deliveryTime = deliveryTime; return this; }
        public CatalogEntryBuilder supportLevel(String supportLevel) { this.supportLevel = supportLevel; return this; }
        public CatalogEntryBuilder featured(Boolean featured) { this.featured = featured; return this; }
        public CatalogEntryBuilder sortOrder(Integer sortOrder) { this.sortOrder = sortOrder; return this; }

        public CatalogEntry build() {
            return new CatalogEntry(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, catalogId, status, category, subcategory, serviceType, icon,
                    imageUrl, documentationUrl, slaLevel, deliveryTime, supportLevel, featured, sortOrder);
        }
    }
}
