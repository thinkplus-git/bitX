package com.bitx.wiki.model.business.s2p;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.InitiativeStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Initiative - Strategic initiative linked to strategy.
 * Drives demands, proposals, and projects in S2P value stream.
 */
@Node("Initiative")
public class Initiative extends WorkspaceScopedEntity {

    @Property("strategyId")
    private String strategyId;

    @Property("status")
    private InitiativeStatus status;

    @Property("startDate")
    private LocalDate startDate;

    @Property("targetDate")
    private LocalDate targetDate;

    @Property("actualEndDate")
    private LocalDate actualEndDate;

    @Property("priority")
    private Integer priority;

    @Property("owner")
    private String owner;

    @Property("sponsor")
    private String sponsor;

    @Property("estimatedBudget")
    private BigDecimal estimatedBudget;

    @Property("actualBudget")
    private BigDecimal actualBudget;

    @Property("benefits")
    private String benefits;

    @Property("risks")
    private String risks;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "GENERATES_DEMAND", direction = Relationship.Direction.OUTGOING)
    private Set<Demand> demands = new HashSet<>();

    @Relationship(type = "HAS_PROPOSAL", direction = Relationship.Direction.OUTGOING)
    private Set<Proposal> proposals = new HashSet<>();

    public Initiative() {
        super();
    }

    public Initiative(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                      String workspaceId, String name, String description, String createdBy, String updatedBy,
                      String strategyId, InitiativeStatus status, LocalDate startDate, LocalDate targetDate,
                      LocalDate actualEndDate, Integer priority, String owner, String sponsor,
                      BigDecimal estimatedBudget, BigDecimal actualBudget, String benefits, String risks) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.strategyId = strategyId;
        this.status = status;
        this.startDate = startDate;
        this.targetDate = targetDate;
        this.actualEndDate = actualEndDate;
        this.priority = priority;
        this.owner = owner;
        this.sponsor = sponsor;
        this.estimatedBudget = estimatedBudget;
        this.actualBudget = actualBudget;
        this.benefits = benefits;
        this.risks = risks;
    }

    // Getters and Setters
    public String getStrategyId() { return strategyId; }
    public void setStrategyId(String strategyId) { this.strategyId = strategyId; }

    public InitiativeStatus getStatus() { return status; }
    public void setStatus(InitiativeStatus status) { this.status = status; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getTargetDate() { return targetDate; }
    public void setTargetDate(LocalDate targetDate) { this.targetDate = targetDate; }

    public LocalDate getActualEndDate() { return actualEndDate; }
    public void setActualEndDate(LocalDate actualEndDate) { this.actualEndDate = actualEndDate; }

    public Integer getPriority() { return priority; }
    public void setPriority(Integer priority) { this.priority = priority; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public String getSponsor() { return sponsor; }
    public void setSponsor(String sponsor) { this.sponsor = sponsor; }

    public BigDecimal getEstimatedBudget() { return estimatedBudget; }
    public void setEstimatedBudget(BigDecimal estimatedBudget) { this.estimatedBudget = estimatedBudget; }

    public BigDecimal getActualBudget() { return actualBudget; }
    public void setActualBudget(BigDecimal actualBudget) { this.actualBudget = actualBudget; }

    public String getBenefits() { return benefits; }
    public void setBenefits(String benefits) { this.benefits = benefits; }

    public String getRisks() { return risks; }
    public void setRisks(String risks) { this.risks = risks; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<Demand> getDemands() { return demands; }
    public void setDemands(Set<Demand> demands) { this.demands = demands; }

    public Set<Proposal> getProposals() { return proposals; }
    public void setProposals(Set<Proposal> proposals) { this.proposals = proposals; }

    // Builder
    public static InitiativeBuilder builder() { return new InitiativeBuilder(); }

    public static class InitiativeBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String strategyId;
        private InitiativeStatus status = InitiativeStatus.PROPOSED;
        private LocalDate startDate;
        private LocalDate targetDate;
        private LocalDate actualEndDate;
        private Integer priority;
        private String owner;
        private String sponsor;
        private BigDecimal estimatedBudget;
        private BigDecimal actualBudget;
        private String benefits;
        private String risks;

        public InitiativeBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public InitiativeBuilder id(String id) { this.id = id; return this; }
        public InitiativeBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public InitiativeBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public InitiativeBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public InitiativeBuilder name(String name) { this.name = name; return this; }
        public InitiativeBuilder description(String description) { this.description = description; return this; }
        public InitiativeBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public InitiativeBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public InitiativeBuilder strategyId(String strategyId) { this.strategyId = strategyId; return this; }
        public InitiativeBuilder status(InitiativeStatus status) { this.status = status; return this; }
        public InitiativeBuilder startDate(LocalDate startDate) { this.startDate = startDate; return this; }
        public InitiativeBuilder targetDate(LocalDate targetDate) { this.targetDate = targetDate; return this; }
        public InitiativeBuilder actualEndDate(LocalDate actualEndDate) { this.actualEndDate = actualEndDate; return this; }
        public InitiativeBuilder priority(Integer priority) { this.priority = priority; return this; }
        public InitiativeBuilder owner(String owner) { this.owner = owner; return this; }
        public InitiativeBuilder sponsor(String sponsor) { this.sponsor = sponsor; return this; }
        public InitiativeBuilder estimatedBudget(BigDecimal estimatedBudget) { this.estimatedBudget = estimatedBudget; return this; }
        public InitiativeBuilder actualBudget(BigDecimal actualBudget) { this.actualBudget = actualBudget; return this; }
        public InitiativeBuilder benefits(String benefits) { this.benefits = benefits; return this; }
        public InitiativeBuilder risks(String risks) { this.risks = risks; return this; }

        public Initiative build() {
            return new Initiative(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, strategyId, status, startDate, targetDate, actualEndDate,
                    priority, owner, sponsor, estimatedBudget, actualBudget, benefits, risks);
        }
    }
}
