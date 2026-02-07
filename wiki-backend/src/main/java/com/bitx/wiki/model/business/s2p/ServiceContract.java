package com.bitx.wiki.model.business.s2p;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.ContractStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT ServiceContract - Agreement for service delivery.
 * Defines SLAs, terms, and conditions for a service.
 */
@Node("ServiceContract")
public class ServiceContract extends WorkspaceScopedEntity {

    @Property("conceptualServiceId")
    private String conceptualServiceId;

    @Property("status")
    private ContractStatus status;

    @Property("contractType")
    private String contractType;

    @Property("version")
    private String version;

    @Property("startDate")
    private LocalDate startDate;

    @Property("endDate")
    private LocalDate endDate;

    @Property("renewalDate")
    private LocalDate renewalDate;

    @Property("provider")
    private String provider;

    @Property("consumer")
    private String consumer;

    @Property("value")
    private BigDecimal value;

    @Property("currency")
    private String currency;

    @Property("slaDefinition")
    private String slaDefinition;

    @Property("availabilityTarget")
    private String availabilityTarget;

    @Property("responseTimeTarget")
    private String responseTimeTarget;

    @Property("supportHours")
    private String supportHours;

    @Property("escalationPath")
    private String escalationPath;

    @Property("penalties")
    private String penalties;

    @Property("termsAndConditions")
    private String termsAndConditions;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public ServiceContract() {
        super();
    }

    public ServiceContract(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                           String workspaceId, String name, String description, String createdBy, String updatedBy,
                           String conceptualServiceId, ContractStatus status, String contractType, String version,
                           LocalDate startDate, LocalDate endDate, LocalDate renewalDate, String provider,
                           String consumer, BigDecimal value, String currency, String slaDefinition,
                           String availabilityTarget, String responseTimeTarget, String supportHours,
                           String escalationPath, String penalties, String termsAndConditions) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.conceptualServiceId = conceptualServiceId;
        this.status = status;
        this.contractType = contractType;
        this.version = version;
        this.startDate = startDate;
        this.endDate = endDate;
        this.renewalDate = renewalDate;
        this.provider = provider;
        this.consumer = consumer;
        this.value = value;
        this.currency = currency;
        this.slaDefinition = slaDefinition;
        this.availabilityTarget = availabilityTarget;
        this.responseTimeTarget = responseTimeTarget;
        this.supportHours = supportHours;
        this.escalationPath = escalationPath;
        this.penalties = penalties;
        this.termsAndConditions = termsAndConditions;
    }

    // Getters and Setters
    public String getConceptualServiceId() { return conceptualServiceId; }
    public void setConceptualServiceId(String conceptualServiceId) { this.conceptualServiceId = conceptualServiceId; }

    public ContractStatus getStatus() { return status; }
    public void setStatus(ContractStatus status) { this.status = status; }

    public String getContractType() { return contractType; }
    public void setContractType(String contractType) { this.contractType = contractType; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getEndDate() { return endDate; }
    public void setEndDate(LocalDate endDate) { this.endDate = endDate; }

    public LocalDate getRenewalDate() { return renewalDate; }
    public void setRenewalDate(LocalDate renewalDate) { this.renewalDate = renewalDate; }

    public String getProvider() { return provider; }
    public void setProvider(String provider) { this.provider = provider; }

    public String getConsumer() { return consumer; }
    public void setConsumer(String consumer) { this.consumer = consumer; }

    public BigDecimal getValue() { return value; }
    public void setValue(BigDecimal value) { this.value = value; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getSlaDefinition() { return slaDefinition; }
    public void setSlaDefinition(String slaDefinition) { this.slaDefinition = slaDefinition; }

    public String getAvailabilityTarget() { return availabilityTarget; }
    public void setAvailabilityTarget(String availabilityTarget) { this.availabilityTarget = availabilityTarget; }

    public String getResponseTimeTarget() { return responseTimeTarget; }
    public void setResponseTimeTarget(String responseTimeTarget) { this.responseTimeTarget = responseTimeTarget; }

    public String getSupportHours() { return supportHours; }
    public void setSupportHours(String supportHours) { this.supportHours = supportHours; }

    public String getEscalationPath() { return escalationPath; }
    public void setEscalationPath(String escalationPath) { this.escalationPath = escalationPath; }

    public String getPenalties() { return penalties; }
    public void setPenalties(String penalties) { this.penalties = penalties; }

    public String getTermsAndConditions() { return termsAndConditions; }
    public void setTermsAndConditions(String termsAndConditions) { this.termsAndConditions = termsAndConditions; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static ServiceContractBuilder builder() { return new ServiceContractBuilder(); }

    public static class ServiceContractBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String conceptualServiceId;
        private ContractStatus status = ContractStatus.DRAFT;
        private String contractType;
        private String version = "1.0";
        private LocalDate startDate;
        private LocalDate endDate;
        private LocalDate renewalDate;
        private String provider;
        private String consumer;
        private BigDecimal value;
        private String currency = "USD";
        private String slaDefinition;
        private String availabilityTarget;
        private String responseTimeTarget;
        private String supportHours;
        private String escalationPath;
        private String penalties;
        private String termsAndConditions;

        public ServiceContractBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public ServiceContractBuilder id(String id) { this.id = id; return this; }
        public ServiceContractBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ServiceContractBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public ServiceContractBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public ServiceContractBuilder name(String name) { this.name = name; return this; }
        public ServiceContractBuilder description(String description) { this.description = description; return this; }
        public ServiceContractBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public ServiceContractBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public ServiceContractBuilder conceptualServiceId(String conceptualServiceId) { this.conceptualServiceId = conceptualServiceId; return this; }
        public ServiceContractBuilder status(ContractStatus status) { this.status = status; return this; }
        public ServiceContractBuilder contractType(String contractType) { this.contractType = contractType; return this; }
        public ServiceContractBuilder version(String version) { this.version = version; return this; }
        public ServiceContractBuilder startDate(LocalDate startDate) { this.startDate = startDate; return this; }
        public ServiceContractBuilder endDate(LocalDate endDate) { this.endDate = endDate; return this; }
        public ServiceContractBuilder renewalDate(LocalDate renewalDate) { this.renewalDate = renewalDate; return this; }
        public ServiceContractBuilder provider(String provider) { this.provider = provider; return this; }
        public ServiceContractBuilder consumer(String consumer) { this.consumer = consumer; return this; }
        public ServiceContractBuilder value(BigDecimal value) { this.value = value; return this; }
        public ServiceContractBuilder currency(String currency) { this.currency = currency; return this; }
        public ServiceContractBuilder slaDefinition(String slaDefinition) { this.slaDefinition = slaDefinition; return this; }
        public ServiceContractBuilder availabilityTarget(String availabilityTarget) { this.availabilityTarget = availabilityTarget; return this; }
        public ServiceContractBuilder responseTimeTarget(String responseTimeTarget) { this.responseTimeTarget = responseTimeTarget; return this; }
        public ServiceContractBuilder supportHours(String supportHours) { this.supportHours = supportHours; return this; }
        public ServiceContractBuilder escalationPath(String escalationPath) { this.escalationPath = escalationPath; return this; }
        public ServiceContractBuilder penalties(String penalties) { this.penalties = penalties; return this; }
        public ServiceContractBuilder termsAndConditions(String termsAndConditions) { this.termsAndConditions = termsAndConditions; return this; }

        public ServiceContract build() {
            return new ServiceContract(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, conceptualServiceId, status, contractType, version, startDate,
                    endDate, renewalDate, provider, consumer, value, currency, slaDefinition,
                    availabilityTarget, responseTimeTarget, supportHours, escalationPath, penalties, termsAndConditions);
        }
    }
}
