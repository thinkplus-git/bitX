package com.bitx.wiki.model.business.r2f;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.SubscriptionStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Subscription - Active subscription to a service.
 * Represents an ongoing service subscription with billing.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("Subscription")
public class Subscription extends WorkspaceScopedEntity {

    @Property("offerId")
    private String offerId;

    @Property("catalogEntryId")
    private String catalogEntryId;

    @Property("customerId")
    private String customerId;

    @Property("status")
    private SubscriptionStatus status;

    @Property("quantity")
    private Integer quantity;

    @Property("startDate")
    private LocalDateTime startDate;

    @Property("endDate")
    private LocalDateTime endDate;

    @Property("renewalDate")
    private LocalDateTime renewalDate;

    @Property("autoRenew")
    private Boolean autoRenew;

    @Property("billingPeriod")
    private String billingPeriod;

    @Property("currentBillingAmount")
    private BigDecimal currentBillingAmount;

    @Property("currency")
    private String currency;

    @Property("lastBilledAt")
    private LocalDateTime lastBilledAt;

    @Property("nextBillingAt")
    private LocalDateTime nextBillingAt;

    @Property("accountManager")
    private String accountManager;

    @Property("contractNumber")
    private String contractNumber;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public Subscription() {
        super();
    }

    public Subscription(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                        String workspaceId, String name, String description, String createdBy, String updatedBy,
                        String offerId, String catalogEntryId, String customerId, SubscriptionStatus status,
                        Integer quantity, LocalDateTime startDate, LocalDateTime endDate, LocalDateTime renewalDate,
                        Boolean autoRenew, String billingPeriod, BigDecimal currentBillingAmount, String currency,
                        LocalDateTime lastBilledAt, LocalDateTime nextBillingAt, String accountManager, String contractNumber) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.offerId = offerId;
        this.catalogEntryId = catalogEntryId;
        this.customerId = customerId;
        this.status = status;
        this.quantity = quantity;
        this.startDate = startDate;
        this.endDate = endDate;
        this.renewalDate = renewalDate;
        this.autoRenew = autoRenew;
        this.billingPeriod = billingPeriod;
        this.currentBillingAmount = currentBillingAmount;
        this.currency = currency;
        this.lastBilledAt = lastBilledAt;
        this.nextBillingAt = nextBillingAt;
        this.accountManager = accountManager;
        this.contractNumber = contractNumber;
    }

    // Getters and Setters
    public String getOfferId() { return offerId; }
    public void setOfferId(String offerId) { this.offerId = offerId; }

    public String getCatalogEntryId() { return catalogEntryId; }
    public void setCatalogEntryId(String catalogEntryId) { this.catalogEntryId = catalogEntryId; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public SubscriptionStatus getStatus() { return status; }
    public void setStatus(SubscriptionStatus status) { this.status = status; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public LocalDateTime getStartDate() { return startDate; }
    public void setStartDate(LocalDateTime startDate) { this.startDate = startDate; }

    public LocalDateTime getEndDate() { return endDate; }
    public void setEndDate(LocalDateTime endDate) { this.endDate = endDate; }

    public LocalDateTime getRenewalDate() { return renewalDate; }
    public void setRenewalDate(LocalDateTime renewalDate) { this.renewalDate = renewalDate; }

    public Boolean getAutoRenew() { return autoRenew; }
    public void setAutoRenew(Boolean autoRenew) { this.autoRenew = autoRenew; }

    public String getBillingPeriod() { return billingPeriod; }
    public void setBillingPeriod(String billingPeriod) { this.billingPeriod = billingPeriod; }

    public BigDecimal getCurrentBillingAmount() { return currentBillingAmount; }
    public void setCurrentBillingAmount(BigDecimal currentBillingAmount) { this.currentBillingAmount = currentBillingAmount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public LocalDateTime getLastBilledAt() { return lastBilledAt; }
    public void setLastBilledAt(LocalDateTime lastBilledAt) { this.lastBilledAt = lastBilledAt; }

    public LocalDateTime getNextBillingAt() { return nextBillingAt; }
    public void setNextBillingAt(LocalDateTime nextBillingAt) { this.nextBillingAt = nextBillingAt; }

    public String getAccountManager() { return accountManager; }
    public void setAccountManager(String accountManager) { this.accountManager = accountManager; }

    public String getContractNumber() { return contractNumber; }
    public void setContractNumber(String contractNumber) { this.contractNumber = contractNumber; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static SubscriptionBuilder builder() { return new SubscriptionBuilder(); }

    public static class SubscriptionBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String offerId;
        private String catalogEntryId;
        private String customerId;
        private SubscriptionStatus status = SubscriptionStatus.PENDING;
        private Integer quantity = 1;
        private LocalDateTime startDate;
        private LocalDateTime endDate;
        private LocalDateTime renewalDate;
        private Boolean autoRenew = true;
        private String billingPeriod = "Monthly";
        private BigDecimal currentBillingAmount;
        private String currency = "USD";
        private LocalDateTime lastBilledAt;
        private LocalDateTime nextBillingAt;
        private String accountManager;
        private String contractNumber;

        public SubscriptionBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public SubscriptionBuilder id(String id) { this.id = id; return this; }
        public SubscriptionBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public SubscriptionBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public SubscriptionBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public SubscriptionBuilder name(String name) { this.name = name; return this; }
        public SubscriptionBuilder description(String description) { this.description = description; return this; }
        public SubscriptionBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public SubscriptionBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public SubscriptionBuilder offerId(String offerId) { this.offerId = offerId; return this; }
        public SubscriptionBuilder catalogEntryId(String catalogEntryId) { this.catalogEntryId = catalogEntryId; return this; }
        public SubscriptionBuilder customerId(String customerId) { this.customerId = customerId; return this; }
        public SubscriptionBuilder status(SubscriptionStatus status) { this.status = status; return this; }
        public SubscriptionBuilder quantity(Integer quantity) { this.quantity = quantity; return this; }
        public SubscriptionBuilder startDate(LocalDateTime startDate) { this.startDate = startDate; return this; }
        public SubscriptionBuilder endDate(LocalDateTime endDate) { this.endDate = endDate; return this; }
        public SubscriptionBuilder renewalDate(LocalDateTime renewalDate) { this.renewalDate = renewalDate; return this; }
        public SubscriptionBuilder autoRenew(Boolean autoRenew) { this.autoRenew = autoRenew; return this; }
        public SubscriptionBuilder billingPeriod(String billingPeriod) { this.billingPeriod = billingPeriod; return this; }
        public SubscriptionBuilder currentBillingAmount(BigDecimal currentBillingAmount) { this.currentBillingAmount = currentBillingAmount; return this; }
        public SubscriptionBuilder currency(String currency) { this.currency = currency; return this; }
        public SubscriptionBuilder lastBilledAt(LocalDateTime lastBilledAt) { this.lastBilledAt = lastBilledAt; return this; }
        public SubscriptionBuilder nextBillingAt(LocalDateTime nextBillingAt) { this.nextBillingAt = nextBillingAt; return this; }
        public SubscriptionBuilder accountManager(String accountManager) { this.accountManager = accountManager; return this; }
        public SubscriptionBuilder contractNumber(String contractNumber) { this.contractNumber = contractNumber; return this; }

        public Subscription build() {
            return new Subscription(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, offerId, catalogEntryId, customerId, status, quantity, startDate,
                    endDate, renewalDate, autoRenew, billingPeriod, currentBillingAmount, currency,
                    lastBilledAt, nextBillingAt, accountManager, contractNumber);
        }
    }
}
