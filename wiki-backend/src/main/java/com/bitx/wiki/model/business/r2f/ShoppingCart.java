package com.bitx.wiki.model.business.r2f;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.ShoppingCartStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Shopping Cart - Temporary cart for catalog items.
 * Represents a user's shopping cart before checkout.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("ShoppingCart")
public class ShoppingCart extends WorkspaceScopedEntity {

    @Property("userId")
    private String userId;

    @Property("status")
    private ShoppingCartStatus status;

    @Property("sessionId")
    private String sessionId;

    @Property("totalItems")
    private Integer totalItems;

    @Property("subtotal")
    private BigDecimal subtotal;

    @Property("taxTotal")
    private BigDecimal taxTotal;

    @Property("discountTotal")
    private BigDecimal discountTotal;

    @Property("grandTotal")
    private BigDecimal grandTotal;

    @Property("currency")
    private String currency;

    @Property("expiresAt")
    private LocalDateTime expiresAt;

    @Property("lastActivityAt")
    private LocalDateTime lastActivityAt;

    @Property("notes")
    private String notes;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "CONTAINS_ITEM", direction = Relationship.Direction.OUTGOING)
    private Set<OrderItem> items = new HashSet<>();

    public ShoppingCart() {
        super();
    }

    public ShoppingCart(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                        String workspaceId, String name, String description, String createdBy, String updatedBy,
                        String userId, ShoppingCartStatus status, String sessionId, Integer totalItems,
                        BigDecimal subtotal, BigDecimal taxTotal, BigDecimal discountTotal, BigDecimal grandTotal,
                        String currency, LocalDateTime expiresAt, LocalDateTime lastActivityAt, String notes) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.userId = userId;
        this.status = status;
        this.sessionId = sessionId;
        this.totalItems = totalItems;
        this.subtotal = subtotal;
        this.taxTotal = taxTotal;
        this.discountTotal = discountTotal;
        this.grandTotal = grandTotal;
        this.currency = currency;
        this.expiresAt = expiresAt;
        this.lastActivityAt = lastActivityAt;
        this.notes = notes;
    }

    // Getters and Setters
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }

    public ShoppingCartStatus getStatus() { return status; }
    public void setStatus(ShoppingCartStatus status) { this.status = status; }

    public String getSessionId() { return sessionId; }
    public void setSessionId(String sessionId) { this.sessionId = sessionId; }

    public Integer getTotalItems() { return totalItems; }
    public void setTotalItems(Integer totalItems) { this.totalItems = totalItems; }

    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }

    public BigDecimal getTaxTotal() { return taxTotal; }
    public void setTaxTotal(BigDecimal taxTotal) { this.taxTotal = taxTotal; }

    public BigDecimal getDiscountTotal() { return discountTotal; }
    public void setDiscountTotal(BigDecimal discountTotal) { this.discountTotal = discountTotal; }

    public BigDecimal getGrandTotal() { return grandTotal; }
    public void setGrandTotal(BigDecimal grandTotal) { this.grandTotal = grandTotal; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public LocalDateTime getExpiresAt() { return expiresAt; }
    public void setExpiresAt(LocalDateTime expiresAt) { this.expiresAt = expiresAt; }

    public LocalDateTime getLastActivityAt() { return lastActivityAt; }
    public void setLastActivityAt(LocalDateTime lastActivityAt) { this.lastActivityAt = lastActivityAt; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<OrderItem> getItems() { return items; }
    public void setItems(Set<OrderItem> items) { this.items = items; }

    // Builder
    public static ShoppingCartBuilder builder() { return new ShoppingCartBuilder(); }

    public static class ShoppingCartBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String userId;
        private ShoppingCartStatus status = ShoppingCartStatus.ACTIVE;
        private String sessionId;
        private Integer totalItems = 0;
        private BigDecimal subtotal = BigDecimal.ZERO;
        private BigDecimal taxTotal = BigDecimal.ZERO;
        private BigDecimal discountTotal = BigDecimal.ZERO;
        private BigDecimal grandTotal = BigDecimal.ZERO;
        private String currency = "USD";
        private LocalDateTime expiresAt;
        private LocalDateTime lastActivityAt;
        private String notes;

        public ShoppingCartBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public ShoppingCartBuilder id(String id) { this.id = id; return this; }
        public ShoppingCartBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ShoppingCartBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public ShoppingCartBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public ShoppingCartBuilder name(String name) { this.name = name; return this; }
        public ShoppingCartBuilder description(String description) { this.description = description; return this; }
        public ShoppingCartBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public ShoppingCartBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public ShoppingCartBuilder userId(String userId) { this.userId = userId; return this; }
        public ShoppingCartBuilder status(ShoppingCartStatus status) { this.status = status; return this; }
        public ShoppingCartBuilder sessionId(String sessionId) { this.sessionId = sessionId; return this; }
        public ShoppingCartBuilder totalItems(Integer totalItems) { this.totalItems = totalItems; return this; }
        public ShoppingCartBuilder subtotal(BigDecimal subtotal) { this.subtotal = subtotal; return this; }
        public ShoppingCartBuilder taxTotal(BigDecimal taxTotal) { this.taxTotal = taxTotal; return this; }
        public ShoppingCartBuilder discountTotal(BigDecimal discountTotal) { this.discountTotal = discountTotal; return this; }
        public ShoppingCartBuilder grandTotal(BigDecimal grandTotal) { this.grandTotal = grandTotal; return this; }
        public ShoppingCartBuilder currency(String currency) { this.currency = currency; return this; }
        public ShoppingCartBuilder expiresAt(LocalDateTime expiresAt) { this.expiresAt = expiresAt; return this; }
        public ShoppingCartBuilder lastActivityAt(LocalDateTime lastActivityAt) { this.lastActivityAt = lastActivityAt; return this; }
        public ShoppingCartBuilder notes(String notes) { this.notes = notes; return this; }

        public ShoppingCart build() {
            return new ShoppingCart(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, userId, status, sessionId, totalItems, subtotal, taxTotal,
                    discountTotal, grandTotal, currency, expiresAt, lastActivityAt, notes);
        }
    }
}
