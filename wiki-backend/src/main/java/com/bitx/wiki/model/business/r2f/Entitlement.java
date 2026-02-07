package com.bitx.wiki.model.business.r2f;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.EntitlementStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Entitlement - Access rights granted to a user/organization.
 * Represents permissions and access rights from a subscription.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("Entitlement")
public class Entitlement extends WorkspaceScopedEntity {

    @Property("subscriptionId")
    private String subscriptionId;

    @Property("userId")
    private String userId;

    @Property("organizationId")
    private String organizationId;

    @Property("status")
    private EntitlementStatus status;

    @Property("entitlementType")
    private String entitlementType;

    @Property("resourceType")
    private String resourceType;

    @Property("resourceId")
    private String resourceId;

    @Property("accessLevel")
    private String accessLevel;

    @Property("quota")
    private Integer quota;

    @Property("usedQuota")
    private Integer usedQuota;

    @Property("effectiveDate")
    private LocalDateTime effectiveDate;

    @Property("expirationDate")
    private LocalDateTime expirationDate;

    @Property("grantedBy")
    private String grantedBy;

    @Property("grantedAt")
    private LocalDateTime grantedAt;

    @Property("revokedBy")
    private String revokedBy;

    @Property("revokedAt")
    private LocalDateTime revokedAt;

    @Property("notes")
    private String notes;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public Entitlement() {
        super();
    }

    public Entitlement(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                       String workspaceId, String name, String description, String createdBy, String updatedBy,
                       String subscriptionId, String userId, String organizationId, EntitlementStatus status,
                       String entitlementType, String resourceType, String resourceId, String accessLevel,
                       Integer quota, Integer usedQuota, LocalDateTime effectiveDate, LocalDateTime expirationDate,
                       String grantedBy, LocalDateTime grantedAt, String revokedBy, LocalDateTime revokedAt, String notes) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.subscriptionId = subscriptionId;
        this.userId = userId;
        this.organizationId = organizationId;
        this.status = status;
        this.entitlementType = entitlementType;
        this.resourceType = resourceType;
        this.resourceId = resourceId;
        this.accessLevel = accessLevel;
        this.quota = quota;
        this.usedQuota = usedQuota;
        this.effectiveDate = effectiveDate;
        this.expirationDate = expirationDate;
        this.grantedBy = grantedBy;
        this.grantedAt = grantedAt;
        this.revokedBy = revokedBy;
        this.revokedAt = revokedAt;
        this.notes = notes;
    }

    // Getters and Setters
    public String getSubscriptionId() { return subscriptionId; }
    public void setSubscriptionId(String subscriptionId) { this.subscriptionId = subscriptionId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public String getOrganizationId() { return organizationId; }
    public void setOrganizationId(String organizationId) { this.organizationId = organizationId; }

    public EntitlementStatus getStatus() { return status; }
    public void setStatus(EntitlementStatus status) { this.status = status; }

    public String getEntitlementType() { return entitlementType; }
    public void setEntitlementType(String entitlementType) { this.entitlementType = entitlementType; }

    public String getResourceType() { return resourceType; }
    public void setResourceType(String resourceType) { this.resourceType = resourceType; }

    public String getResourceId() { return resourceId; }
    public void setResourceId(String resourceId) { this.resourceId = resourceId; }

    public String getAccessLevel() { return accessLevel; }
    public void setAccessLevel(String accessLevel) { this.accessLevel = accessLevel; }

    public Integer getQuota() { return quota; }
    public void setQuota(Integer quota) { this.quota = quota; }

    public Integer getUsedQuota() { return usedQuota; }
    public void setUsedQuota(Integer usedQuota) { this.usedQuota = usedQuota; }

    public LocalDateTime getEffectiveDate() { return effectiveDate; }
    public void setEffectiveDate(LocalDateTime effectiveDate) { this.effectiveDate = effectiveDate; }

    public LocalDateTime getExpirationDate() { return expirationDate; }
    public void setExpirationDate(LocalDateTime expirationDate) { this.expirationDate = expirationDate; }

    public String getGrantedBy() { return grantedBy; }
    public void setGrantedBy(String grantedBy) { this.grantedBy = grantedBy; }

    public LocalDateTime getGrantedAt() { return grantedAt; }
    public void setGrantedAt(LocalDateTime grantedAt) { this.grantedAt = grantedAt; }

    public String getRevokedBy() { return revokedBy; }
    public void setRevokedBy(String revokedBy) { this.revokedBy = revokedBy; }

    public LocalDateTime getRevokedAt() { return revokedAt; }
    public void setRevokedAt(LocalDateTime revokedAt) { this.revokedAt = revokedAt; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static EntitlementBuilder builder() { return new EntitlementBuilder(); }

    public static class EntitlementBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String subscriptionId;
        private String userId;
        private String organizationId;
        private EntitlementStatus status = EntitlementStatus.PENDING;
        private String entitlementType = "Access";
        private String resourceType;
        private String resourceId;
        private String accessLevel = "Read";
        private Integer quota;
        private Integer usedQuota = 0;
        private LocalDateTime effectiveDate;
        private LocalDateTime expirationDate;
        private String grantedBy;
        private LocalDateTime grantedAt;
        private String revokedBy;
        private LocalDateTime revokedAt;
        private String notes;

        public EntitlementBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public EntitlementBuilder id(String id) { this.id = id; return this; }
        public EntitlementBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public EntitlementBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public EntitlementBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public EntitlementBuilder name(String name) { this.name = name; return this; }
        public EntitlementBuilder description(String description) { this.description = description; return this; }
        public EntitlementBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public EntitlementBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public EntitlementBuilder subscriptionId(String subscriptionId) { this.subscriptionId = subscriptionId; return this; }
        public EntitlementBuilder userId(String userId) { this.userId = userId; return this; }
        public EntitlementBuilder organizationId(String organizationId) { this.organizationId = organizationId; return this; }
        public EntitlementBuilder status(EntitlementStatus status) { this.status = status; return this; }
        public EntitlementBuilder entitlementType(String entitlementType) { this.entitlementType = entitlementType; return this; }
        public EntitlementBuilder resourceType(String resourceType) { this.resourceType = resourceType; return this; }
        public EntitlementBuilder resourceId(String resourceId) { this.resourceId = resourceId; return this; }
        public EntitlementBuilder accessLevel(String accessLevel) { this.accessLevel = accessLevel; return this; }
        public EntitlementBuilder quota(Integer quota) { this.quota = quota; return this; }
        public EntitlementBuilder usedQuota(Integer usedQuota) { this.usedQuota = usedQuota; return this; }
        public EntitlementBuilder effectiveDate(LocalDateTime effectiveDate) { this.effectiveDate = effectiveDate; return this; }
        public EntitlementBuilder expirationDate(LocalDateTime expirationDate) { this.expirationDate = expirationDate; return this; }
        public EntitlementBuilder grantedBy(String grantedBy) { this.grantedBy = grantedBy; return this; }
        public EntitlementBuilder grantedAt(LocalDateTime grantedAt) { this.grantedAt = grantedAt; return this; }
        public EntitlementBuilder revokedBy(String revokedBy) { this.revokedBy = revokedBy; return this; }
        public EntitlementBuilder revokedAt(LocalDateTime revokedAt) { this.revokedAt = revokedAt; return this; }
        public EntitlementBuilder notes(String notes) { this.notes = notes; return this; }

        public Entitlement build() {
            return new Entitlement(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, subscriptionId, userId, organizationId, status, entitlementType,
                    resourceType, resourceId, accessLevel, quota, usedQuota, effectiveDate, expirationDate,
                    grantedBy, grantedAt, revokedBy, revokedAt, notes);
        }
    }
}
