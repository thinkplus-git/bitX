package com.bitx.wiki.model.business.r2f;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.OrderStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Order - Fulfillment order for requested services.
 * Represents an order created from a fulfillment request.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("Order")
public class Order extends WorkspaceScopedEntity {

    @Property("fulfillmentRequestId")
    private String fulfillmentRequestId;

    @Property("customerId")
    private String customerId;

    @Property("status")
    private OrderStatus status;

    @Property("orderNumber")
    private String orderNumber;

    @Property("orderDate")
    private LocalDateTime orderDate;

    @Property("totalAmount")
    private BigDecimal totalAmount;

    @Property("currency")
    private String currency;

    @Property("shippingAddress")
    private String shippingAddress;

    @Property("billingAddress")
    private String billingAddress;

    @Property("paymentMethod")
    private String paymentMethod;

    @Property("paymentStatus")
    private String paymentStatus;

    @Property("estimatedDelivery")
    private LocalDateTime estimatedDelivery;

    @Property("actualDelivery")
    private LocalDateTime actualDelivery;

    @Property("notes")
    private String notes;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "HAS_ITEM", direction = Relationship.Direction.OUTGOING)
    private Set<OrderItem> items = new HashSet<>();

    public Order() {
        super();
    }

    public Order(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                 String workspaceId, String name, String description, String createdBy, String updatedBy,
                 String fulfillmentRequestId, String customerId, OrderStatus status, String orderNumber,
                 LocalDateTime orderDate, BigDecimal totalAmount, String currency, String shippingAddress,
                 String billingAddress, String paymentMethod, String paymentStatus,
                 LocalDateTime estimatedDelivery, LocalDateTime actualDelivery, String notes) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.fulfillmentRequestId = fulfillmentRequestId;
        this.customerId = customerId;
        this.status = status;
        this.orderNumber = orderNumber;
        this.orderDate = orderDate;
        this.totalAmount = totalAmount;
        this.currency = currency;
        this.shippingAddress = shippingAddress;
        this.billingAddress = billingAddress;
        this.paymentMethod = paymentMethod;
        this.paymentStatus = paymentStatus;
        this.estimatedDelivery = estimatedDelivery;
        this.actualDelivery = actualDelivery;
        this.notes = notes;
    }

    // Getters and Setters
    public String getFulfillmentRequestId() { return fulfillmentRequestId; }
    public void setFulfillmentRequestId(String fulfillmentRequestId) { this.fulfillmentRequestId = fulfillmentRequestId; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }

    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }

    public LocalDateTime getOrderDate() { return orderDate; }
    public void setOrderDate(LocalDateTime orderDate) { this.orderDate = orderDate; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }

    public String getBillingAddress() { return billingAddress; }
    public void setBillingAddress(String billingAddress) { this.billingAddress = billingAddress; }

    public String getPaymentMethod() { return paymentMethod; }
    public void setPaymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; }

    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }

    public LocalDateTime getEstimatedDelivery() { return estimatedDelivery; }
    public void setEstimatedDelivery(LocalDateTime estimatedDelivery) { this.estimatedDelivery = estimatedDelivery; }

    public LocalDateTime getActualDelivery() { return actualDelivery; }
    public void setActualDelivery(LocalDateTime actualDelivery) { this.actualDelivery = actualDelivery; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<OrderItem> getItems() { return items; }
    public void setItems(Set<OrderItem> items) { this.items = items; }

    // Builder
    public static OrderBuilder builder() { return new OrderBuilder(); }

    public static class OrderBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String fulfillmentRequestId;
        private String customerId;
        private OrderStatus status = OrderStatus.PENDING;
        private String orderNumber;
        private LocalDateTime orderDate;
        private BigDecimal totalAmount = BigDecimal.ZERO;
        private String currency = "USD";
        private String shippingAddress;
        private String billingAddress;
        private String paymentMethod;
        private String paymentStatus = "Pending";
        private LocalDateTime estimatedDelivery;
        private LocalDateTime actualDelivery;
        private String notes;

        public OrderBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public OrderBuilder id(String id) { this.id = id; return this; }
        public OrderBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public OrderBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public OrderBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public OrderBuilder name(String name) { this.name = name; return this; }
        public OrderBuilder description(String description) { this.description = description; return this; }
        public OrderBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public OrderBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public OrderBuilder fulfillmentRequestId(String fulfillmentRequestId) { this.fulfillmentRequestId = fulfillmentRequestId; return this; }
        public OrderBuilder customerId(String customerId) { this.customerId = customerId; return this; }
        public OrderBuilder status(OrderStatus status) { this.status = status; return this; }
        public OrderBuilder orderNumber(String orderNumber) { this.orderNumber = orderNumber; return this; }
        public OrderBuilder orderDate(LocalDateTime orderDate) { this.orderDate = orderDate; return this; }
        public OrderBuilder totalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; return this; }
        public OrderBuilder currency(String currency) { this.currency = currency; return this; }
        public OrderBuilder shippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; return this; }
        public OrderBuilder billingAddress(String billingAddress) { this.billingAddress = billingAddress; return this; }
        public OrderBuilder paymentMethod(String paymentMethod) { this.paymentMethod = paymentMethod; return this; }
        public OrderBuilder paymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; return this; }
        public OrderBuilder estimatedDelivery(LocalDateTime estimatedDelivery) { this.estimatedDelivery = estimatedDelivery; return this; }
        public OrderBuilder actualDelivery(LocalDateTime actualDelivery) { this.actualDelivery = actualDelivery; return this; }
        public OrderBuilder notes(String notes) { this.notes = notes; return this; }

        public Order build() {
            return new Order(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, fulfillmentRequestId, customerId, status, orderNumber,
                    orderDate, totalAmount, currency, shippingAddress, billingAddress, paymentMethod,
                    paymentStatus, estimatedDelivery, actualDelivery, notes);
        }
    }
}
