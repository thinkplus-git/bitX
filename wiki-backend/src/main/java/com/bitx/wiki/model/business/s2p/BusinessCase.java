package com.bitx.wiki.model.business.s2p;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.BusinessCaseStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT BusinessCase - Value justification for a proposal.
 * Documents the expected benefits, costs, and ROI for an investment.
 */
@Node("BusinessCase")
public class BusinessCase extends WorkspaceScopedEntity {

    @Property("proposalId")
    private String proposalId;

    @Property("status")
    private BusinessCaseStatus status;

    @Property("version")
    private String version;

    @Property("submissionDate")
    private LocalDate submissionDate;

    @Property("approvalDate")
    private LocalDate approvalDate;

    @Property("approver")
    private String approver;

    @Property("executiveSummary")
    private String executiveSummary;

    @Property("problemStatement")
    private String problemStatement;

    @Property("proposedSolution")
    private String proposedSolution;

    @Property("alternatives")
    private String alternatives;

    @Property("totalInvestment")
    private BigDecimal totalInvestment;

    @Property("annualBenefit")
    private BigDecimal annualBenefit;

    @Property("paybackPeriodMonths")
    private Integer paybackPeriodMonths;

    @Property("roi")
    private BigDecimal roi;

    @Property("npv")
    private BigDecimal npv;

    @Property("irr")
    private BigDecimal irr;

    @Property("currency")
    private String currency;

    @Property("tangibleBenefits")
    private String tangibleBenefits;

    @Property("intangibleBenefits")
    private String intangibleBenefits;

    @Property("risks")
    private String risks;

    @Property("assumptions")
    private String assumptions;

    @Property("constraints")
    private String constraints;

    @Property("implementation")
    private String implementation;

    @Property("timeline")
    private String timeline;

    @Property("recommendation")
    private String recommendation;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public BusinessCase() {
        super();
    }

    public BusinessCase(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                        String workspaceId, String name, String description, String createdBy, String updatedBy,
                        String proposalId, BusinessCaseStatus status, String version, LocalDate submissionDate,
                        LocalDate approvalDate, String approver, String executiveSummary, String problemStatement,
                        String proposedSolution, String alternatives, BigDecimal totalInvestment,
                        BigDecimal annualBenefit, Integer paybackPeriodMonths, BigDecimal roi, BigDecimal npv,
                        BigDecimal irr, String currency, String tangibleBenefits, String intangibleBenefits,
                        String risks, String assumptions, String constraints, String implementation,
                        String timeline, String recommendation) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.proposalId = proposalId;
        this.status = status;
        this.version = version;
        this.submissionDate = submissionDate;
        this.approvalDate = approvalDate;
        this.approver = approver;
        this.executiveSummary = executiveSummary;
        this.problemStatement = problemStatement;
        this.proposedSolution = proposedSolution;
        this.alternatives = alternatives;
        this.totalInvestment = totalInvestment;
        this.annualBenefit = annualBenefit;
        this.paybackPeriodMonths = paybackPeriodMonths;
        this.roi = roi;
        this.npv = npv;
        this.irr = irr;
        this.currency = currency;
        this.tangibleBenefits = tangibleBenefits;
        this.intangibleBenefits = intangibleBenefits;
        this.risks = risks;
        this.assumptions = assumptions;
        this.constraints = constraints;
        this.implementation = implementation;
        this.timeline = timeline;
        this.recommendation = recommendation;
    }

    // Getters and Setters
    public String getProposalId() { return proposalId; }
    public void setProposalId(String proposalId) { this.proposalId = proposalId; }

    public BusinessCaseStatus getStatus() { return status; }
    public void setStatus(BusinessCaseStatus status) { this.status = status; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public LocalDate getSubmissionDate() { return submissionDate; }
    public void setSubmissionDate(LocalDate submissionDate) { this.submissionDate = submissionDate; }

    public LocalDate getApprovalDate() { return approvalDate; }
    public void setApprovalDate(LocalDate approvalDate) { this.approvalDate = approvalDate; }

    public String getApprover() { return approver; }
    public void setApprover(String approver) { this.approver = approver; }

    public String getExecutiveSummary() { return executiveSummary; }
    public void setExecutiveSummary(String executiveSummary) { this.executiveSummary = executiveSummary; }

    public String getProblemStatement() { return problemStatement; }
    public void setProblemStatement(String problemStatement) { this.problemStatement = problemStatement; }

    public String getProposedSolution() { return proposedSolution; }
    public void setProposedSolution(String proposedSolution) { this.proposedSolution = proposedSolution; }

    public String getAlternatives() { return alternatives; }
    public void setAlternatives(String alternatives) { this.alternatives = alternatives; }

    public BigDecimal getTotalInvestment() { return totalInvestment; }
    public void setTotalInvestment(BigDecimal totalInvestment) { this.totalInvestment = totalInvestment; }

    public BigDecimal getAnnualBenefit() { return annualBenefit; }
    public void setAnnualBenefit(BigDecimal annualBenefit) { this.annualBenefit = annualBenefit; }

    public Integer getPaybackPeriodMonths() { return paybackPeriodMonths; }
    public void setPaybackPeriodMonths(Integer paybackPeriodMonths) { this.paybackPeriodMonths = paybackPeriodMonths; }

    public BigDecimal getRoi() { return roi; }
    public void setRoi(BigDecimal roi) { this.roi = roi; }

    public BigDecimal getNpv() { return npv; }
    public void setNpv(BigDecimal npv) { this.npv = npv; }

    public BigDecimal getIrr() { return irr; }
    public void setIrr(BigDecimal irr) { this.irr = irr; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getTangibleBenefits() { return tangibleBenefits; }
    public void setTangibleBenefits(String tangibleBenefits) { this.tangibleBenefits = tangibleBenefits; }

    public String getIntangibleBenefits() { return intangibleBenefits; }
    public void setIntangibleBenefits(String intangibleBenefits) { this.intangibleBenefits = intangibleBenefits; }

    public String getRisks() { return risks; }
    public void setRisks(String risks) { this.risks = risks; }

    public String getAssumptions() { return assumptions; }
    public void setAssumptions(String assumptions) { this.assumptions = assumptions; }

    public String getConstraints() { return constraints; }
    public void setConstraints(String constraints) { this.constraints = constraints; }

    public String getImplementation() { return implementation; }
    public void setImplementation(String implementation) { this.implementation = implementation; }

    public String getTimeline() { return timeline; }
    public void setTimeline(String timeline) { this.timeline = timeline; }

    public String getRecommendation() { return recommendation; }
    public void setRecommendation(String recommendation) { this.recommendation = recommendation; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static BusinessCaseBuilder builder() { return new BusinessCaseBuilder(); }

    public static class BusinessCaseBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String proposalId;
        private BusinessCaseStatus status = BusinessCaseStatus.DRAFT;
        private String version = "1.0";
        private LocalDate submissionDate;
        private LocalDate approvalDate;
        private String approver;
        private String executiveSummary;
        private String problemStatement;
        private String proposedSolution;
        private String alternatives;
        private BigDecimal totalInvestment;
        private BigDecimal annualBenefit;
        private Integer paybackPeriodMonths;
        private BigDecimal roi;
        private BigDecimal npv;
        private BigDecimal irr;
        private String currency = "USD";
        private String tangibleBenefits;
        private String intangibleBenefits;
        private String risks;
        private String assumptions;
        private String constraints;
        private String implementation;
        private String timeline;
        private String recommendation;

        public BusinessCaseBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public BusinessCaseBuilder id(String id) { this.id = id; return this; }
        public BusinessCaseBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public BusinessCaseBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public BusinessCaseBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public BusinessCaseBuilder name(String name) { this.name = name; return this; }
        public BusinessCaseBuilder description(String description) { this.description = description; return this; }
        public BusinessCaseBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public BusinessCaseBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public BusinessCaseBuilder proposalId(String proposalId) { this.proposalId = proposalId; return this; }
        public BusinessCaseBuilder status(BusinessCaseStatus status) { this.status = status; return this; }
        public BusinessCaseBuilder version(String version) { this.version = version; return this; }
        public BusinessCaseBuilder submissionDate(LocalDate submissionDate) { this.submissionDate = submissionDate; return this; }
        public BusinessCaseBuilder approvalDate(LocalDate approvalDate) { this.approvalDate = approvalDate; return this; }
        public BusinessCaseBuilder approver(String approver) { this.approver = approver; return this; }
        public BusinessCaseBuilder executiveSummary(String executiveSummary) { this.executiveSummary = executiveSummary; return this; }
        public BusinessCaseBuilder problemStatement(String problemStatement) { this.problemStatement = problemStatement; return this; }
        public BusinessCaseBuilder proposedSolution(String proposedSolution) { this.proposedSolution = proposedSolution; return this; }
        public BusinessCaseBuilder alternatives(String alternatives) { this.alternatives = alternatives; return this; }
        public BusinessCaseBuilder totalInvestment(BigDecimal totalInvestment) { this.totalInvestment = totalInvestment; return this; }
        public BusinessCaseBuilder annualBenefit(BigDecimal annualBenefit) { this.annualBenefit = annualBenefit; return this; }
        public BusinessCaseBuilder paybackPeriodMonths(Integer paybackPeriodMonths) { this.paybackPeriodMonths = paybackPeriodMonths; return this; }
        public BusinessCaseBuilder roi(BigDecimal roi) { this.roi = roi; return this; }
        public BusinessCaseBuilder npv(BigDecimal npv) { this.npv = npv; return this; }
        public BusinessCaseBuilder irr(BigDecimal irr) { this.irr = irr; return this; }
        public BusinessCaseBuilder currency(String currency) { this.currency = currency; return this; }
        public BusinessCaseBuilder tangibleBenefits(String tangibleBenefits) { this.tangibleBenefits = tangibleBenefits; return this; }
        public BusinessCaseBuilder intangibleBenefits(String intangibleBenefits) { this.intangibleBenefits = intangibleBenefits; return this; }
        public BusinessCaseBuilder risks(String risks) { this.risks = risks; return this; }
        public BusinessCaseBuilder assumptions(String assumptions) { this.assumptions = assumptions; return this; }
        public BusinessCaseBuilder constraints(String constraints) { this.constraints = constraints; return this; }
        public BusinessCaseBuilder implementation(String implementation) { this.implementation = implementation; return this; }
        public BusinessCaseBuilder timeline(String timeline) { this.timeline = timeline; return this; }
        public BusinessCaseBuilder recommendation(String recommendation) { this.recommendation = recommendation; return this; }

        public BusinessCase build() {
            return new BusinessCase(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, proposalId, status, version, submissionDate, approvalDate,
                    approver, executiveSummary, problemStatement, proposedSolution, alternatives,
                    totalInvestment, annualBenefit, paybackPeriodMonths, roi, npv, irr, currency,
                    tangibleBenefits, intangibleBenefits, risks, assumptions, constraints,
                    implementation, timeline, recommendation);
        }
    }
}
