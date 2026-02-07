package com.bitx.wiki.model.business.r2f;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.OfferStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Offer - Pricing and terms for a catalog entry.
 * Represents different pricing options for a service.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("Offer")
public class Offer extends WorkspaceScopedEntity {

    @Property("catalogEntryId")
    private String catalogEntryId;

    @Property("status")
    private OfferStatus status;

    @Property("offerType")
    private String offerType;

    @Property("price")
    private BigDecimal price;

    @Property("currency")
    private String currency;

    @Property("billingPeriod")
    private String billingPeriod;

    @Property("contractTermMonths")
    private Integer contractTermMonths;

    @Property("setupFee")
    private BigDecimal setupFee;

    @Property("discountPercent")
    private BigDecimal discountPercent;

    @Property("effectiveDate")
    private LocalDateTime effectiveDate;

    @Property("expirationDate")
    private LocalDateTime expirationDate;

    @Property("minQuantity")
    private Integer minQuantity;

    @Property("maxQuantity")
    private Integer maxQuantity;

    @Property("termsAndConditions")
    private String termsAndConditions;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public Offer() {
        super();
    }

    public Offer(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                 String workspaceId, String name, String description, String createdBy, String updatedBy,
                 String catalogEntryId, OfferStatus status, String offerType, BigDecimal price, String currency,
                 String billingPeriod, Integer contractTermMonths, BigDecimal setupFee, BigDecimal discountPercent,
                 LocalDateTime effectiveDate, LocalDateTime expirationDate, Integer minQuantity, Integer maxQuantity,
                 String termsAndConditions) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.catalogEntryId = catalogEntryId;
        this.status = status;
        this.offerType = offerType;
        this.price = price;
        this.currency = currency;
        this.billingPeriod = billingPeriod;
        this.contractTermMonths = contractTermMonths;
        this.setupFee = setupFee;
        this.discountPercent = discountPercent;
        this.effectiveDate = effectiveDate;
        this.expirationDate = expirationDate;
        this.minQuantity = minQuantity;
        this.maxQuantity = maxQuantity;
        this.termsAndConditions = termsAndConditions;
    }

    // Getters and Setters
    public String getCatalogEntryId() { return catalogEntryId; }
    public void setCatalogEntryId(String catalogEntryId) { this.catalogEntryId = catalogEntryId; }

    public OfferStatus getStatus() { return status; }
    public void setStatus(OfferStatus status) { this.status = status; }

    public String getOfferType() { return offerType; }
    public void setOfferType(String offerType) { this.offerType = offerType; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getBillingPeriod() { return billingPeriod; }
    public void setBillingPeriod(String billingPeriod) { this.billingPeriod = billingPeriod; }

    public Integer getContractTermMonths() { return contractTermMonths; }
    public void setContractTermMonths(Integer contractTermMonths) { this.contractTermMonths = contractTermMonths; }

    public BigDecimal getSetupFee() { return setupFee; }
    public void setSetupFee(BigDecimal setupFee) { this.setupFee = setupFee; }

    public BigDecimal getDiscountPercent() { return discountPercent; }
    public void setDiscountPercent(BigDecimal discountPercent) { this.discountPercent = discountPercent; }

    public LocalDateTime getEffectiveDate() { return effectiveDate; }
    public void setEffectiveDate(LocalDateTime effectiveDate) { this.effectiveDate = effectiveDate; }

    public LocalDateTime getExpirationDate() { return expirationDate; }
    public void setExpirationDate(LocalDateTime expirationDate) { this.expirationDate = expirationDate; }

    public Integer getMinQuantity() { return minQuantity; }
    public void setMinQuantity(Integer minQuantity) { this.minQuantity = minQuantity; }

    public Integer getMaxQuantity() { return maxQuantity; }
    public void setMaxQuantity(Integer maxQuantity) { this.maxQuantity = maxQuantity; }

    public String getTermsAndConditions() { return termsAndConditions; }
    public void setTermsAndConditions(String termsAndConditions) { this.termsAndConditions = termsAndConditions; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static OfferBuilder builder() { return new OfferBuilder(); }

    public static class OfferBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String catalogEntryId;
        private OfferStatus status = OfferStatus.DRAFT;
        private String offerType = "Standard";
        private BigDecimal price = BigDecimal.ZERO;
        private String currency = "USD";
        private String billingPeriod = "Monthly";
        private Integer contractTermMonths = 12;
        private BigDecimal setupFee = BigDecimal.ZERO;
        private BigDecimal discountPercent = BigDecimal.ZERO;
        private LocalDateTime effectiveDate;
        private LocalDateTime expirationDate;
        private Integer minQuantity = 1;
        private Integer maxQuantity;
        private String termsAndConditions;

        public OfferBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public OfferBuilder id(String id) { this.id = id; return this; }
        public OfferBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public OfferBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public OfferBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public OfferBuilder name(String name) { this.name = name; return this; }
        public OfferBuilder description(String description) { this.description = description; return this; }
        public OfferBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public OfferBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public OfferBuilder catalogEntryId(String catalogEntryId) { this.catalogEntryId = catalogEntryId; return this; }
        public OfferBuilder status(OfferStatus status) { this.status = status; return this; }
        public OfferBuilder offerType(String offerType) { this.offerType = offerType; return this; }
        public OfferBuilder price(BigDecimal price) { this.price = price; return this; }
        public OfferBuilder currency(String currency) { this.currency = currency; return this; }
        public OfferBuilder billingPeriod(String billingPeriod) { this.billingPeriod = billingPeriod; return this; }
        public OfferBuilder contractTermMonths(Integer contractTermMonths) { this.contractTermMonths = contractTermMonths; return this; }
        public OfferBuilder setupFee(BigDecimal setupFee) { this.setupFee = setupFee; return this; }
        public OfferBuilder discountPercent(BigDecimal discountPercent) { this.discountPercent = discountPercent; return this; }
        public OfferBuilder effectiveDate(LocalDateTime effectiveDate) { this.effectiveDate = effectiveDate; return this; }
        public OfferBuilder expirationDate(LocalDateTime expirationDate) { this.expirationDate = expirationDate; return this; }
        public OfferBuilder minQuantity(Integer minQuantity) { this.minQuantity = minQuantity; return this; }
        public OfferBuilder maxQuantity(Integer maxQuantity) { this.maxQuantity = maxQuantity; return this; }
        public OfferBuilder termsAndConditions(String termsAndConditions) { this.termsAndConditions = termsAndConditions; return this; }

        public Offer build() {
            return new Offer(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, catalogEntryId, status, offerType, price, currency, billingPeriod,
                    contractTermMonths, setupFee, discountPercent, effectiveDate, expirationDate,
                    minQuantity, maxQuantity, termsAndConditions);
        }
    }
}
