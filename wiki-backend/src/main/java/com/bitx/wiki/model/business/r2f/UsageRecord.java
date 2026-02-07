package com.bitx.wiki.model.business.r2f;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.UsageRecordStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Usage Record - Consumption tracking for subscriptions.
 * Represents metered usage data for billing and analytics.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("UsageRecord")
public class UsageRecord extends WorkspaceScopedEntity {

    @Property("subscriptionId")
    private String subscriptionId;

    @Property("entitlementId")
    private String entitlementId;

    @Property("userId")
    private String userId;

    @Property("status")
    private UsageRecordStatus status;

    @Property("usageType")
    private String usageType;

    @Property("resourceType")
    private String resourceType;

    @Property("resourceId")
    private String resourceId;

    @Property("quantity")
    private BigDecimal quantity;

    @Property("unit")
    private String unit;

    @Property("unitCost")
    private BigDecimal unitCost;

    @Property("totalCost")
    private BigDecimal totalCost;

    @Property("currency")
    private String currency;

    @Property("periodStart")
    private LocalDateTime periodStart;

    @Property("periodEnd")
    private LocalDateTime periodEnd;

    @Property("recordedAt")
    private LocalDateTime recordedAt;

    @Property("billedAt")
    private LocalDateTime billedAt;

    @Property("invoiceId")
    private String invoiceId;

    @Property("metadata")
    private String metadata;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public UsageRecord() {
        super();
    }

    public UsageRecord(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                       String workspaceId, String name, String description, String createdBy, String updatedBy,
                       String subscriptionId, String entitlementId, String userId, UsageRecordStatus status,
                       String usageType, String resourceType, String resourceId, BigDecimal quantity, String unit,
                       BigDecimal unitCost, BigDecimal totalCost, String currency, LocalDateTime periodStart,
                       LocalDateTime periodEnd, LocalDateTime recordedAt, LocalDateTime billedAt,
                       String invoiceId, String metadata) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.subscriptionId = subscriptionId;
        this.entitlementId = entitlementId;
        this.userId = userId;
        this.status = status;
        this.usageType = usageType;
        this.resourceType = resourceType;
        this.resourceId = resourceId;
        this.quantity = quantity;
        this.unit = unit;
        this.unitCost = unitCost;
        this.totalCost = totalCost;
        this.currency = currency;
        this.periodStart = periodStart;
        this.periodEnd = periodEnd;
        this.recordedAt = recordedAt;
        this.billedAt = billedAt;
        this.invoiceId = invoiceId;
        this.metadata = metadata;
    }

    // Getters and Setters
    public String getSubscriptionId() { return subscriptionId; }
    public void setSubscriptionId(String subscriptionId) { this.subscriptionId = subscriptionId; }

    public String getEntitlementId() { return entitlementId; }
    public void setEntitlementId(String entitlementId) { this.entitlementId = entitlementId; }

    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public UsageRecordStatus getStatus() { return status; }
    public void setStatus(UsageRecordStatus status) { this.status = status; }

    public String getUsageType() { return usageType; }
    public void setUsageType(String usageType) { this.usageType = usageType; }

    public String getResourceType() { return resourceType; }
    public void setResourceType(String resourceType) { this.resourceType = resourceType; }

    public String getResourceId() { return resourceId; }
    public void setResourceId(String resourceId) { this.resourceId = resourceId; }

    public BigDecimal getQuantity() { return quantity; }
    public void setQuantity(BigDecimal quantity) { this.quantity = quantity; }

    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }

    public BigDecimal getUnitCost() { return unitCost; }
    public void setUnitCost(BigDecimal unitCost) { this.unitCost = unitCost; }

    public BigDecimal getTotalCost() { return totalCost; }
    public void setTotalCost(BigDecimal totalCost) { this.totalCost = totalCost; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public LocalDateTime getPeriodStart() { return periodStart; }
    public void setPeriodStart(LocalDateTime periodStart) { this.periodStart = periodStart; }

    public LocalDateTime getPeriodEnd() { return periodEnd; }
    public void setPeriodEnd(LocalDateTime periodEnd) { this.periodEnd = periodEnd; }

    public LocalDateTime getRecordedAt() { return recordedAt; }
    public void setRecordedAt(LocalDateTime recordedAt) { this.recordedAt = recordedAt; }

    public LocalDateTime getBilledAt() { return billedAt; }
    public void setBilledAt(LocalDateTime billedAt) { this.billedAt = billedAt; }

    public String getInvoiceId() { return invoiceId; }
    public void setInvoiceId(String invoiceId) { this.invoiceId = invoiceId; }

    public String getMetadata() { return metadata; }
    public void setMetadata(String metadata) { this.metadata = metadata; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static UsageRecordBuilder builder() { return new UsageRecordBuilder(); }

    public static class UsageRecordBuilder {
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
        private String entitlementId;
        private String userId;
        private UsageRecordStatus status = UsageRecordStatus.RECORDED;
        private String usageType = "Consumption";
        private String resourceType;
        private String resourceId;
        private BigDecimal quantity = BigDecimal.ZERO;
        private String unit = "Units";
        private BigDecimal unitCost = BigDecimal.ZERO;
        private BigDecimal totalCost = BigDecimal.ZERO;
        private String currency = "USD";
        private LocalDateTime periodStart;
        private LocalDateTime periodEnd;
        private LocalDateTime recordedAt;
        private LocalDateTime billedAt;
        private String invoiceId;
        private String metadata;

        public UsageRecordBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public UsageRecordBuilder id(String id) { this.id = id; return this; }
        public UsageRecordBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public UsageRecordBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public UsageRecordBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public UsageRecordBuilder name(String name) { this.name = name; return this; }
        public UsageRecordBuilder description(String description) { this.description = description; return this; }
        public UsageRecordBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public UsageRecordBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public UsageRecordBuilder subscriptionId(String subscriptionId) { this.subscriptionId = subscriptionId; return this; }
        public UsageRecordBuilder entitlementId(String entitlementId) { this.entitlementId = entitlementId; return this; }
        public UsageRecordBuilder userId(String userId) { this.userId = userId; return this; }
        public UsageRecordBuilder status(UsageRecordStatus status) { this.status = status; return this; }
        public UsageRecordBuilder usageType(String usageType) { this.usageType = usageType; return this; }
        public UsageRecordBuilder resourceType(String resourceType) { this.resourceType = resourceType; return this; }
        public UsageRecordBuilder resourceId(String resourceId) { this.resourceId = resourceId; return this; }
        public UsageRecordBuilder quantity(BigDecimal quantity) { this.quantity = quantity; return this; }
        public UsageRecordBuilder unit(String unit) { this.unit = unit; return this; }
        public UsageRecordBuilder unitCost(BigDecimal unitCost) { this.unitCost = unitCost; return this; }
        public UsageRecordBuilder totalCost(BigDecimal totalCost) { this.totalCost = totalCost; return this; }
        public UsageRecordBuilder currency(String currency) { this.currency = currency; return this; }
        public UsageRecordBuilder periodStart(LocalDateTime periodStart) { this.periodStart = periodStart; return this; }
        public UsageRecordBuilder periodEnd(LocalDateTime periodEnd) { this.periodEnd = periodEnd; return this; }
        public UsageRecordBuilder recordedAt(LocalDateTime recordedAt) { this.recordedAt = recordedAt; return this; }
        public UsageRecordBuilder billedAt(LocalDateTime billedAt) { this.billedAt = billedAt; return this; }
        public UsageRecordBuilder invoiceId(String invoiceId) { this.invoiceId = invoiceId; return this; }
        public UsageRecordBuilder metadata(String metadata) { this.metadata = metadata; return this; }

        public UsageRecord build() {
            return new UsageRecord(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, subscriptionId, entitlementId, userId, status, usageType,
                    resourceType, resourceId, quantity, unit, unitCost, totalCost, currency,
                    periodStart, periodEnd, recordedAt, billedAt, invoiceId, metadata);
        }
    }
}
