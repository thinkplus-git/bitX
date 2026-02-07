package com.bitx.wiki.model.business.s2p;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.StrategyStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Strategy - Enterprise IT strategy definition.
 * Top-level entity in S2P value stream that drives initiatives and policies.
 */
@Node("Strategy")
public class Strategy extends WorkspaceScopedEntity {

    @Property("vision")
    private String vision;

    @Property("objectives")
    private String objectives;

    @Property("status")
    private StrategyStatus status;

    @Property("startDate")
    private LocalDate startDate;

    @Property("endDate")
    private LocalDate endDate;

    @Property("priority")
    private Integer priority;

    @Property("owner")
    private String owner;

    @Property("sponsor")
    private String sponsor;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "HAS_INITIATIVE", direction = Relationship.Direction.OUTGOING)
    private Set<Initiative> initiatives = new HashSet<>();

    @Relationship(type = "GOVERNED_BY", direction = Relationship.Direction.OUTGOING)
    private Set<Policy> policies = new HashSet<>();

    public Strategy() {
        super();
    }

    public Strategy(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                    String workspaceId, String name, String description, String createdBy, String updatedBy,
                    String vision, String objectives, StrategyStatus status, LocalDate startDate,
                    LocalDate endDate, Integer priority, String owner, String sponsor) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.vision = vision;
        this.objectives = objectives;
        this.status = status;
        this.startDate = startDate;
        this.endDate = endDate;
        this.priority = priority;
        this.owner = owner;
        this.sponsor = sponsor;
    }

    // Getters and Setters
    public String getVision() { return vision; }
    public void setVision(String vision) { this.vision = vision; }

    public String getObjectives() { return objectives; }
    public void setObjectives(String objectives) { this.objectives = objectives; }

    public StrategyStatus getStatus() { return status; }
    public void setStatus(StrategyStatus status) { this.status = status; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public Integer getPriority() { return priority; }
    public void setPriority(Integer priority) { this.priority = priority; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public String getSponsor() { return sponsor; }
    public void setSponsor(String sponsor) { this.sponsor = sponsor; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<Initiative> getInitiatives() { return initiatives; }
    public void setInitiatives(Set<Initiative> initiatives) { this.initiatives = initiatives; }

    public Set<Policy> getPolicies() { return policies; }
    public void setPolicies(Set<Policy> policies) { this.policies = policies; }

    // Builder
    public static StrategyBuilder builder() { return new StrategyBuilder(); }

    public static class StrategyBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String vision;
        private String objectives;
        private StrategyStatus status = StrategyStatus.DRAFT;
        private LocalDate startDate;
        private LocalDate endDate;
        private Integer priority;
        private String owner;
        private String sponsor;

        public StrategyBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public StrategyBuilder id(String id) { this.id = id; return this; }
        public StrategyBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public StrategyBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public StrategyBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public StrategyBuilder name(String name) { this.name = name; return this; }
        public StrategyBuilder description(String description) { this.description = description; return this; }
        public StrategyBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public StrategyBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public StrategyBuilder vision(String vision) { this.vision = vision; return this; }
        public StrategyBuilder objectives(String objectives) { this.objectives = objectives; return this; }
        public StrategyBuilder status(StrategyStatus status) { this.status = status; return this; }
        public StrategyBuilder startDate(LocalDate startDate) { this.startDate = startDate; return this; }
        public StrategyBuilder endDate(LocalDate endDate) { this.endDate = endDate; return this; }
        public StrategyBuilder priority(Integer priority) { this.priority = priority; return this; }
        public StrategyBuilder owner(String owner) { this.owner = owner; return this; }
        public StrategyBuilder sponsor(String sponsor) { this.sponsor = sponsor; return this; }

        public Strategy build() {
            return new Strategy(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, vision, objectives, status, startDate, endDate, priority, owner, sponsor);
        }
    }
}
