package com.bitx.wiki.model.business.r2f;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.OrderItemStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Order Item - Line item within an order.
 * Represents a specific catalog entry being ordered with quantity and pricing.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("OrderItem")
public class OrderItem extends WorkspaceScopedEntity {

    @Property("orderId")
    private String orderId;

    @Property("catalogEntryId")
    private String catalogEntryId;

    @Property("offerId")
    private String offerId;

    @Property("status")
    private OrderItemStatus status;

    @Property("quantity")
    private Integer quantity;

    @Property("unitPrice")
    private BigDecimal unitPrice;

    @Property("totalPrice")
    private BigDecimal totalPrice;

    @Property("currency")
    private String currency;

    @Property("discountAmount")
    private BigDecimal discountAmount;

    @Property("taxAmount")
    private BigDecimal taxAmount;

    @Property("lineNumber")
    private Integer lineNumber;

    @Property("configuration")
    private String configuration;

    @Property("notes")
    private String notes;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public OrderItem() {
        super();
    }

    public OrderItem(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                     String workspaceId, String name, String description, String createdBy, String updatedBy,
                     String orderId, String catalogEntryId, String offerId, OrderItemStatus status,
                     Integer quantity, BigDecimal unitPrice, BigDecimal totalPrice, String currency,
                     BigDecimal discountAmount, BigDecimal taxAmount, Integer lineNumber,
                     String configuration, String notes) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.orderId = orderId;
        this.catalogEntryId = catalogEntryId;
        this.offerId = offerId;
        this.status = status;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.totalPrice = totalPrice;
        this.currency = currency;
        this.discountAmount = discountAmount;
        this.taxAmount = taxAmount;
        this.lineNumber = lineNumber;
        this.configuration = configuration;
        this.notes = notes;
    }

    // Getters and Setters
    public String getOrderId() { return orderId; }
    public void setOrderId(String orderId) { this.orderId = orderId; }

    public String getCatalogEntryId() { return catalogEntryId; }
    public void setCatalogEntryId(String catalogEntryId) { this.catalogEntryId = catalogEntryId; }

    public String getOfferId() { return offerId; }
    public void setOfferId(String offerId) { this.offerId = offerId; }

    public OrderItemStatus getStatus() { return status; }
    public void setStatus(OrderItemStatus status) { this.status = status; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }

    public BigDecimal getTotalPrice() { return totalPrice; }
    public void setTotalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public BigDecimal getDiscountAmount() { return discountAmount; }
    public void setDiscountAmount(BigDecimal discountAmount) { this.discountAmount = discountAmount; }

    public BigDecimal getTaxAmount() { return taxAmount; }
    public void setTaxAmount(BigDecimal taxAmount) { this.taxAmount = taxAmount; }

    public Integer getLineNumber() { return lineNumber; }
    public void setLineNumber(Integer lineNumber) { this.lineNumber = lineNumber; }

    public String getConfiguration() { return configuration; }
    public void setConfiguration(String configuration) { this.configuration = configuration; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static OrderItemBuilder builder() { return new OrderItemBuilder(); }

    public static class OrderItemBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String orderId;
        private String catalogEntryId;
        private String offerId;
        private OrderItemStatus status = OrderItemStatus.PENDING;
        private Integer quantity = 1;
        private BigDecimal unitPrice = BigDecimal.ZERO;
        private BigDecimal totalPrice = BigDecimal.ZERO;
        private String currency = "USD";
        private BigDecimal discountAmount = BigDecimal.ZERO;
        private BigDecimal taxAmount = BigDecimal.ZERO;
        private Integer lineNumber = 1;
        private String configuration;
        private String notes;

        public OrderItemBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public OrderItemBuilder id(String id) { this.id = id; return this; }
        public OrderItemBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public OrderItemBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public OrderItemBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public OrderItemBuilder name(String name) { this.name = name; return this; }
        public OrderItemBuilder description(String description) { this.description = description; return this; }
        public OrderItemBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public OrderItemBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public OrderItemBuilder orderId(String orderId) { this.orderId = orderId; return this; }
        public OrderItemBuilder catalogEntryId(String catalogEntryId) { this.catalogEntryId = catalogEntryId; return this; }
        public OrderItemBuilder offerId(String offerId) { this.offerId = offerId; return this; }
        public OrderItemBuilder status(OrderItemStatus status) { this.status = status; return this; }
        public OrderItemBuilder quantity(Integer quantity) { this.quantity = quantity; return this; }
        public OrderItemBuilder unitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; return this; }
        public OrderItemBuilder totalPrice(BigDecimal totalPrice) { this.totalPrice = totalPrice; return this; }
        public OrderItemBuilder currency(String currency) { this.currency = currency; return this; }
        public OrderItemBuilder discountAmount(BigDecimal discountAmount) { this.discountAmount = discountAmount; return this; }
        public OrderItemBuilder taxAmount(BigDecimal taxAmount) { this.taxAmount = taxAmount; return this; }
        public OrderItemBuilder lineNumber(Integer lineNumber) { this.lineNumber = lineNumber; return this; }
        public OrderItemBuilder configuration(String configuration) { this.configuration = configuration; return this; }
        public OrderItemBuilder notes(String notes) { this.notes = notes; return this; }

        public OrderItem build() {
            return new OrderItem(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, orderId, catalogEntryId, offerId, status, quantity,
                    unitPrice, totalPrice, currency, discountAmount, taxAmount, lineNumber,
                    configuration, notes);
        }
    }
}
