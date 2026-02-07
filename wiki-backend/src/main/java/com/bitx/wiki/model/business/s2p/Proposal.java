package com.bitx.wiki.model.business.s2p;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.ProposalStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Proposal - Project proposal for fulfilling demands.
 * Links demands to service portfolio and projects.
 */
@Node("Proposal")
public class Proposal extends WorkspaceScopedEntity {

    @Property("demandId")
    private String demandId;

    @Property("initiativeId")
    private String initiativeId;

    @Property("status")
    private ProposalStatus status;

    @Property("proposedBy")
    private String proposedBy;

    @Property("submissionDate")
    private LocalDate submissionDate;

    @Property("decisionDate")
    private LocalDate decisionDate;

    @Property("estimatedCost")
    private BigDecimal estimatedCost;

    @Property("estimatedDuration")
    private Integer estimatedDuration;

    @Property("durationUnit")
    private String durationUnit;

    @Property("solutionApproach")
    private String solutionApproach;

    @Property("alternatives")
    private String alternatives;

    @Property("risks")
    private String risks;

    @Property("assumptions")
    private String assumptions;

    @Property("constraints")
    private String constraints;

    @Property("approver")
    private String approver;

    @Property("approvalNotes")
    private String approvalNotes;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "ADDS_TO", direction = Relationship.Direction.OUTGOING)
    private Set<ServicePortfolio> portfolios = new HashSet<>();

    @Relationship(type = "HAS_BUSINESS_CASE", direction = Relationship.Direction.OUTGOING)
    private BusinessCase businessCase;

    public Proposal() {
        super();
    }

    public Proposal(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                    String workspaceId, String name, String description, String createdBy, String updatedBy,
                    String demandId, String initiativeId, ProposalStatus status, String proposedBy,
                    LocalDate submissionDate, LocalDate decisionDate, BigDecimal estimatedCost,
                    Integer estimatedDuration, String durationUnit, String solutionApproach,
                    String alternatives, String risks, String assumptions, String constraints,
                    String approver, String approvalNotes) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.demandId = demandId;
        this.initiativeId = initiativeId;
        this.status = status;
        this.proposedBy = proposedBy;
        this.submissionDate = submissionDate;
        this.decisionDate = decisionDate;
        this.estimatedCost = estimatedCost;
        this.estimatedDuration = estimatedDuration;
        this.durationUnit = durationUnit;
        this.solutionApproach = solutionApproach;
        this.alternatives = alternatives;
        this.risks = risks;
        this.assumptions = assumptions;
        this.constraints = constraints;
        this.approver = approver;
        this.approvalNotes = approvalNotes;
    }

    // Getters and Setters
    public String getDemandId() { return demandId; }
    public void setDemandId(String demandId) { this.demandId = demandId; }

    public String getInitiativeId() { return initiativeId; }
    public void setInitiativeId(String initiativeId) { this.initiativeId = initiativeId; }

    public ProposalStatus getStatus() { return status; }
    public void setStatus(ProposalStatus status) { this.status = status; }

    public String getProposedBy() { return proposedBy; }
    public void setProposedBy(String proposedBy) { this.proposedBy = proposedBy; }

    public LocalDate getSubmissionDate() { return submissionDate; }
    public void setSubmissionDate(LocalDate submissionDate) { this.submissionDate = submissionDate; }

    public LocalDate getDecisionDate() { return decisionDate; }
    public void setDecisionDate(LocalDate decisionDate) { this.decisionDate = decisionDate; }

    public BigDecimal getEstimatedCost() { return estimatedCost; }
    public void setEstimatedCost(BigDecimal estimatedCost) { this.estimatedCost = estimatedCost; }

    public Integer getEstimatedDuration() { return estimatedDuration; }
    public void setEstimatedDuration(Integer estimatedDuration) { this.estimatedDuration = estimatedDuration; }

    public String getDurationUnit() { return durationUnit; }
    public void setDurationUnit(String durationUnit) { this.durationUnit = durationUnit; }

    public String getSolutionApproach() { return solutionApproach; }
    public void setSolutionApproach(String solutionApproach) { this.solutionApproach = solutionApproach; }

    public String getAlternatives() { return alternatives; }
    public void setAlternatives(String alternatives) { this.alternatives = alternatives; }

    public String getRisks() { return risks; }
    public void setRisks(String risks) { this.risks = risks; }

    public String getAssumptions() { return assumptions; }
    public void setAssumptions(String assumptions) { this.assumptions = assumptions; }

    public String getConstraints() { return constraints; }
    public void setConstraints(String constraints) { this.constraints = constraints; }

    public String getApprover() { return approver; }
    public void setApprover(String approver) { this.approver = approver; }

    public String getApprovalNotes() { return approvalNotes; }
    public void setApprovalNotes(String approvalNotes) { this.approvalNotes = approvalNotes; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<ServicePortfolio> getPortfolios() { return portfolios; }
    public void setPortfolios(Set<ServicePortfolio> portfolios) { this.portfolios = portfolios; }

    public BusinessCase getBusinessCase() { return businessCase; }
    public void setBusinessCase(BusinessCase businessCase) { this.businessCase = businessCase; }

    // Builder
    public static ProposalBuilder builder() { return new ProposalBuilder(); }

    public static class ProposalBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String demandId;
        private String initiativeId;
        private ProposalStatus status = ProposalStatus.DRAFT;
        private String proposedBy;
        private LocalDate submissionDate;
        private LocalDate decisionDate;
        private BigDecimal estimatedCost;
        private Integer estimatedDuration;
        private String durationUnit = "WEEKS";
        private String solutionApproach;
        private String alternatives;
        private String risks;
        private String assumptions;
        private String constraints;
        private String approver;
        private String approvalNotes;

        public ProposalBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public ProposalBuilder id(String id) { this.id = id; return this; }
        public ProposalBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ProposalBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public ProposalBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public ProposalBuilder name(String name) { this.name = name; return this; }
        public ProposalBuilder description(String description) { this.description = description; return this; }
        public ProposalBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public ProposalBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public ProposalBuilder demandId(String demandId) { this.demandId = demandId; return this; }
        public ProposalBuilder initiativeId(String initiativeId) { this.initiativeId = initiativeId; return this; }
        public ProposalBuilder status(ProposalStatus status) { this.status = status; return this; }
        public ProposalBuilder proposedBy(String proposedBy) { this.proposedBy = proposedBy; return this; }
        public ProposalBuilder submissionDate(LocalDate submissionDate) { this.submissionDate = submissionDate; return this; }
        public ProposalBuilder decisionDate(LocalDate decisionDate) { this.decisionDate = decisionDate; return this; }
        public ProposalBuilder estimatedCost(BigDecimal estimatedCost) { this.estimatedCost = estimatedCost; return this; }
        public ProposalBuilder estimatedDuration(Integer estimatedDuration) { this.estimatedDuration = estimatedDuration; return this; }
        public ProposalBuilder durationUnit(String durationUnit) { this.durationUnit = durationUnit; return this; }
        public ProposalBuilder solutionApproach(String solutionApproach) { this.solutionApproach = solutionApproach; return this; }
        public ProposalBuilder alternatives(String alternatives) { this.alternatives = alternatives; return this; }
        public ProposalBuilder risks(String risks) { this.risks = risks; return this; }
        public ProposalBuilder assumptions(String assumptions) { this.assumptions = assumptions; return this; }
        public ProposalBuilder constraints(String constraints) { this.constraints = constraints; return this; }
        public ProposalBuilder approver(String approver) { this.approver = approver; return this; }
        public ProposalBuilder approvalNotes(String approvalNotes) { this.approvalNotes = approvalNotes; return this; }

        public Proposal build() {
            return new Proposal(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, demandId, initiativeId, status, proposedBy, submissionDate,
                    decisionDate, estimatedCost, estimatedDuration, durationUnit, solutionApproach,
                    alternatives, risks, assumptions, constraints, approver, approvalNotes);
        }
    }
}
