package com.bitx.wiki.model.business.r2d;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.BacklogItemStatus;
import com.bitx.wiki.model.business.enums.Priority;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;

/**
 * IT4IT Product Backlog Item - Links requirements to development.
 * Work items that need to be completed to deliver product functionality.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("ProductBacklogItem")
public class ProductBacklogItem extends WorkspaceScopedEntity {

    @Property("digitalProductId")
    private String digitalProductId;

    @Property("status")
    private BacklogItemStatus status;

    @Property("priority")
    private Priority priority;

    @Property("storyPoints")
    private Integer storyPoints;

    @Property("acceptanceCriteria")
    private String acceptanceCriteria;

    @Property("assignee")
    private String assignee;

    @Property("sprint")
    private String sprint;

    @Property("epic")
    private String epic;

    @Property("type")
    private String type;

    public ProductBacklogItem() {
        super();
    }

    public ProductBacklogItem(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                               String workspaceId, String name, String description, String createdBy, String updatedBy,
                               String digitalProductId, BacklogItemStatus status, Priority priority,
                               Integer storyPoints, String acceptanceCriteria, String assignee,
                               String sprint, String epic, String type) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.digitalProductId = digitalProductId;
        this.status = status;
        this.priority = priority;
        this.storyPoints = storyPoints;
        this.acceptanceCriteria = acceptanceCriteria;
        this.assignee = assignee;
        this.sprint = sprint;
        this.epic = epic;
        this.type = type;
    }

    // Getters and Setters
    public String getDigitalProductId() { return digitalProductId; }
    public void setDigitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; }

    public BacklogItemStatus getStatus() { return status; }
    public void setStatus(BacklogItemStatus status) { this.status = status; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public Integer getStoryPoints() { return storyPoints; }
    public void setStoryPoints(Integer storyPoints) { this.storyPoints = storyPoints; }

    public String getAcceptanceCriteria() { return acceptanceCriteria; }
    public void setAcceptanceCriteria(String acceptanceCriteria) { this.acceptanceCriteria = acceptanceCriteria; }

    public String getAssignee() { return assignee; }
    public void setAssignee(String assignee) { this.assignee = assignee; }

    public String getSprint() { return sprint; }
    public void setSprint(String sprint) { this.sprint = sprint; }

    public String getEpic() { return epic; }
    public void setEpic(String epic) { this.epic = epic; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    // Builder
    public static ProductBacklogItemBuilder builder() { return new ProductBacklogItemBuilder(); }

    public static class ProductBacklogItemBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String digitalProductId;
        private BacklogItemStatus status = BacklogItemStatus.NEW;
        private Priority priority = Priority.MEDIUM;
        private Integer storyPoints;
        private String acceptanceCriteria;
        private String assignee;
        private String sprint;
        private String epic;
        private String type = "Story";

        public ProductBacklogItemBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public ProductBacklogItemBuilder id(String id) { this.id = id; return this; }
        public ProductBacklogItemBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ProductBacklogItemBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public ProductBacklogItemBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public ProductBacklogItemBuilder name(String name) { this.name = name; return this; }
        public ProductBacklogItemBuilder description(String description) { this.description = description; return this; }
        public ProductBacklogItemBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public ProductBacklogItemBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public ProductBacklogItemBuilder digitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; return this; }
        public ProductBacklogItemBuilder status(BacklogItemStatus status) { this.status = status; return this; }
        public ProductBacklogItemBuilder priority(Priority priority) { this.priority = priority; return this; }
        public ProductBacklogItemBuilder storyPoints(Integer storyPoints) { this.storyPoints = storyPoints; return this; }
        public ProductBacklogItemBuilder acceptanceCriteria(String acceptanceCriteria) { this.acceptanceCriteria = acceptanceCriteria; return this; }
        public ProductBacklogItemBuilder assignee(String assignee) { this.assignee = assignee; return this; }
        public ProductBacklogItemBuilder sprint(String sprint) { this.sprint = sprint; return this; }
        public ProductBacklogItemBuilder epic(String epic) { this.epic = epic; return this; }
        public ProductBacklogItemBuilder type(String type) { this.type = type; return this; }

        public ProductBacklogItem build() {
            return new ProductBacklogItem(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, digitalProductId, status, priority, storyPoints, acceptanceCriteria,
                    assignee, sprint, epic, type);
        }
    }
}
