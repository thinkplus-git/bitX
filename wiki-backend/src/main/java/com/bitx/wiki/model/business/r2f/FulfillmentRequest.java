package com.bitx.wiki.model.business.r2f;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.FulfillmentRequestStatus;
import com.bitx.wiki.model.business.enums.Priority;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Fulfillment Request - Request for service fulfillment.
 * Represents a user's request for a service from the catalog.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("FulfillmentRequest")
public class FulfillmentRequest extends WorkspaceScopedEntity {

    @Property("subscriptionId")
    private String subscriptionId;

    @Property("catalogEntryId")
    private String catalogEntryId;

    @Property("requesterId")
    private String requesterId;

    @Property("status")
    private FulfillmentRequestStatus status;

    @Property("priority")
    private Priority priority;

    @Property("requestType")
    private String requestType;

    @Property("submittedAt")
    private LocalDateTime submittedAt;

    @Property("approvedAt")
    private LocalDateTime approvedAt;

    @Property("approvedBy")
    private String approvedBy;

    @Property("fulfilledAt")
    private LocalDateTime fulfilledAt;

    @Property("fulfilledBy")
    private String fulfilledBy;

    @Property("expectedDelivery")
    private LocalDateTime expectedDelivery;

    @Property("actualDelivery")
    private LocalDateTime actualDelivery;

    @Property("justification")
    private String justification;

    @Property("comments")
    private String comments;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public FulfillmentRequest() {
        super();
    }

    public FulfillmentRequest(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                              String workspaceId, String name, String description, String createdBy, String updatedBy,
                              String subscriptionId, String catalogEntryId, String requesterId,
                              FulfillmentRequestStatus status, Priority priority, String requestType,
                              LocalDateTime submittedAt, LocalDateTime approvedAt, String approvedBy,
                              LocalDateTime fulfilledAt, String fulfilledBy, LocalDateTime expectedDelivery,
                              LocalDateTime actualDelivery, String justification, String comments) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.subscriptionId = subscriptionId;
        this.catalogEntryId = catalogEntryId;
        this.requesterId = requesterId;
        this.status = status;
        this.priority = priority;
        this.requestType = requestType;
        this.submittedAt = submittedAt;
        this.approvedAt = approvedAt;
        this.approvedBy = approvedBy;
        this.fulfilledAt = fulfilledAt;
        this.fulfilledBy = fulfilledBy;
        this.expectedDelivery = expectedDelivery;
        this.actualDelivery = actualDelivery;
        this.justification = justification;
        this.comments = comments;
    }

    // Getters and Setters
    public String getSubscriptionId() { return subscriptionId; }
    public void setSubscriptionId(String subscriptionId) { this.subscriptionId = subscriptionId; }

    public String getCatalogEntryId() { return catalogEntryId; }
    public void setCatalogEntryId(String catalogEntryId) { this.catalogEntryId = catalogEntryId; }

    public String getRequesterId() { return requesterId; }
    public void setRequesterId(String requesterId) { this.requesterId = requesterId; }

    public FulfillmentRequestStatus getStatus() { return status; }
    public void setStatus(FulfillmentRequestStatus status) { this.status = status; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public String getRequestType() { return requestType; }
    public void setRequestType(String requestType) { this.requestType = requestType; }

    public LocalDateTime getSubmittedAt() { return submittedAt; }
    public void setSubmittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; }

    public LocalDateTime getApprovedAt() { return approvedAt; }
    public void setApprovedAt(LocalDateTime approvedAt) { this.approvedAt = approvedAt; }

    public String getApprovedBy() { return approvedBy; }
    public void setApprovedBy(String approvedBy) { this.approvedBy = approvedBy; }

    public LocalDateTime getFulfilledAt() { return fulfilledAt; }
    public void setFulfilledAt(LocalDateTime fulfilledAt) { this.fulfilledAt = fulfilledAt; }

    public String getFulfilledBy() { return fulfilledBy; }
    public void setFulfilledBy(String fulfilledBy) { this.fulfilledBy = fulfilledBy; }

    public LocalDateTime getExpectedDelivery() { return expectedDelivery; }
    public void setExpectedDelivery(LocalDateTime expectedDelivery) { this.expectedDelivery = expectedDelivery; }

    public LocalDateTime getActualDelivery() { return actualDelivery; }
    public void setActualDelivery(LocalDateTime actualDelivery) { this.actualDelivery = actualDelivery; }

    public String getJustification() { return justification; }
    public void setJustification(String justification) { this.justification = justification; }

    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static FulfillmentRequestBuilder builder() { return new FulfillmentRequestBuilder(); }

    public static class FulfillmentRequestBuilder {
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
        private String catalogEntryId;
        private String requesterId;
        private FulfillmentRequestStatus status = FulfillmentRequestStatus.SUBMITTED;
        private Priority priority = Priority.MEDIUM;
        private String requestType = "New";
        private LocalDateTime submittedAt;
        private LocalDateTime approvedAt;
        private String approvedBy;
        private LocalDateTime fulfilledAt;
        private String fulfilledBy;
        private LocalDateTime expectedDelivery;
        private LocalDateTime actualDelivery;
        private String justification;
        private String comments;

        public FulfillmentRequestBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public FulfillmentRequestBuilder id(String id) { this.id = id; return this; }
        public FulfillmentRequestBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public FulfillmentRequestBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public FulfillmentRequestBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public FulfillmentRequestBuilder name(String name) { this.name = name; return this; }
        public FulfillmentRequestBuilder description(String description) { this.description = description; return this; }
        public FulfillmentRequestBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public FulfillmentRequestBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public FulfillmentRequestBuilder subscriptionId(String subscriptionId) { this.subscriptionId = subscriptionId; return this; }
        public FulfillmentRequestBuilder catalogEntryId(String catalogEntryId) { this.catalogEntryId = catalogEntryId; return this; }
        public FulfillmentRequestBuilder requesterId(String requesterId) { this.requesterId = requesterId; return this; }
        public FulfillmentRequestBuilder status(FulfillmentRequestStatus status) { this.status = status; return this; }
        public FulfillmentRequestBuilder priority(Priority priority) { this.priority = priority; return this; }
        public FulfillmentRequestBuilder requestType(String requestType) { this.requestType = requestType; return this; }
        public FulfillmentRequestBuilder submittedAt(LocalDateTime submittedAt) { this.submittedAt = submittedAt; return this; }
        public FulfillmentRequestBuilder approvedAt(LocalDateTime approvedAt) { this.approvedAt = approvedAt; return this; }
        public FulfillmentRequestBuilder approvedBy(String approvedBy) { this.approvedBy = approvedBy; return this; }
        public FulfillmentRequestBuilder fulfilledAt(LocalDateTime fulfilledAt) { this.fulfilledAt = fulfilledAt; return this; }
        public FulfillmentRequestBuilder fulfilledBy(String fulfilledBy) { this.fulfilledBy = fulfilledBy; return this; }
        public FulfillmentRequestBuilder expectedDelivery(LocalDateTime expectedDelivery) { this.expectedDelivery = expectedDelivery; return this; }
        public FulfillmentRequestBuilder actualDelivery(LocalDateTime actualDelivery) { this.actualDelivery = actualDelivery; return this; }
        public FulfillmentRequestBuilder justification(String justification) { this.justification = justification; return this; }
        public FulfillmentRequestBuilder comments(String comments) { this.comments = comments; return this; }

        public FulfillmentRequest build() {
            return new FulfillmentRequest(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, subscriptionId, catalogEntryId, requesterId, status, priority,
                    requestType, submittedAt, approvedAt, approvedBy, fulfilledAt, fulfilledBy,
                    expectedDelivery, actualDelivery, justification, comments);
        }
    }
}
