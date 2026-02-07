package com.bitx.wiki.model.business.s2p;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.DemandStatus;
import com.bitx.wiki.model.business.enums.Priority;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Demand - Business demand for IT capabilities.
 * Captures business needs that drive proposals and projects.
 */
@Node("Demand")
public class Demand extends WorkspaceScopedEntity {

    @Property("initiativeId")
    private String initiativeId;

    @Property("status")
    private DemandStatus status;

    @Property("priority")
    private Priority priority;

    @Property("requestor")
    private String requestor;

    @Property("businessUnit")
    private String businessUnit;

    @Property("requestDate")
    private LocalDate requestDate;

    @Property("targetDate")
    private LocalDate targetDate;

    @Property("businessJustification")
    private String businessJustification;

    @Property("expectedBenefits")
    private String expectedBenefits;

    @Property("impactAssessment")
    private String impactAssessment;

    @Property("demandType")
    private String demandType;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "RESULTS_IN", direction = Relationship.Direction.OUTGOING)
    private Set<Proposal> proposals = new HashSet<>();

    public Demand() {
        super();
    }

    public Demand(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                  String workspaceId, String name, String description, String createdBy, String updatedBy,
                  String initiativeId, DemandStatus status, Priority priority, String requestor,
                  String businessUnit, LocalDate requestDate, LocalDate targetDate,
                  String businessJustification, String expectedBenefits, String impactAssessment, String demandType) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.initiativeId = initiativeId;
        this.status = status;
        this.priority = priority;
        this.requestor = requestor;
        this.businessUnit = businessUnit;
        this.requestDate = requestDate;
        this.targetDate = targetDate;
        this.businessJustification = businessJustification;
        this.expectedBenefits = expectedBenefits;
        this.impactAssessment = impactAssessment;
        this.demandType = demandType;
    }

    // Getters and Setters
    public String getInitiativeId() { return initiativeId; }
    public void setInitiativeId(String initiativeId) { this.initiativeId = initiativeId; }

    public DemandStatus getStatus() { return status; }
    public void setStatus(DemandStatus status) { this.status = status; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public String getRequestor() { return requestor; }
    public void setRequestor(String requestor) { this.requestor = requestor; }

    public String getBusinessUnit() { return businessUnit; }
    public void setBusinessUnit(String businessUnit) { this.businessUnit = businessUnit; }

    public LocalDate getRequestDate() { return requestDate; }
    public void setRequestDate(LocalDate requestDate) { this.requestDate = requestDate; }

    public LocalDate getTargetDate() { return targetDate; }
    public void setTargetDate(LocalDate targetDate) { this.targetDate = targetDate; }

    public String getBusinessJustification() { return businessJustification; }
    public void setBusinessJustification(String businessJustification) { this.businessJustification = businessJustification; }

    public String getExpectedBenefits() { return expectedBenefits; }
    public void setExpectedBenefits(String expectedBenefits) { this.expectedBenefits = expectedBenefits; }

    public String getImpactAssessment() { return impactAssessment; }
    public void setImpactAssessment(String impactAssessment) { this.impactAssessment = impactAssessment; }

    public String getDemandType() { return demandType; }
    public void setDemandType(String demandType) { this.demandType = demandType; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<Proposal> getProposals() { return proposals; }
    public void setProposals(Set<Proposal> proposals) { this.proposals = proposals; }

    // Builder
    public static DemandBuilder builder() { return new DemandBuilder(); }

    public static class DemandBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String initiativeId;
        private DemandStatus status = DemandStatus.NEW;
        private Priority priority = Priority.MEDIUM;
        private String requestor;
        private String businessUnit;
        private LocalDate requestDate;
        private LocalDate targetDate;
        private String businessJustification;
        private String expectedBenefits;
        private String impactAssessment;
        private String demandType;

        public DemandBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public DemandBuilder id(String id) { this.id = id; return this; }
        public DemandBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public DemandBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public DemandBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public DemandBuilder name(String name) { this.name = name; return this; }
        public DemandBuilder description(String description) { this.description = description; return this; }
        public DemandBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public DemandBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public DemandBuilder initiativeId(String initiativeId) { this.initiativeId = initiativeId; return this; }
        public DemandBuilder status(DemandStatus status) { this.status = status; return this; }
        public DemandBuilder priority(Priority priority) { this.priority = priority; return this; }
        public DemandBuilder requestor(String requestor) { this.requestor = requestor; return this; }
        public DemandBuilder businessUnit(String businessUnit) { this.businessUnit = businessUnit; return this; }
        public DemandBuilder requestDate(LocalDate requestDate) { this.requestDate = requestDate; return this; }
        public DemandBuilder targetDate(LocalDate targetDate) { this.targetDate = targetDate; return this; }
        public DemandBuilder businessJustification(String businessJustification) { this.businessJustification = businessJustification; return this; }
        public DemandBuilder expectedBenefits(String expectedBenefits) { this.expectedBenefits = expectedBenefits; return this; }
        public DemandBuilder impactAssessment(String impactAssessment) { this.impactAssessment = impactAssessment; return this; }
        public DemandBuilder demandType(String demandType) { this.demandType = demandType; return this; }

        public Demand build() {
            return new Demand(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, initiativeId, status, priority, requestor, businessUnit,
                    requestDate, targetDate, businessJustification, expectedBenefits, impactAssessment, demandType);
        }
    }
}
