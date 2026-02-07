package com.bitx.wiki.model.business.s2p;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.PolicyStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Policy - Governance policy for IT services.
 * Defines rules and guidelines that govern digital products and services.
 */
@Node("Policy")
public class Policy extends WorkspaceScopedEntity {

    @Property("policyType")
    private String policyType;

    @Property("status")
    private PolicyStatus status;

    @Property("version")
    private String version;

    @Property("effectiveDate")
    private LocalDate effectiveDate;

    @Property("expirationDate")
    private LocalDate expirationDate;

    @Property("reviewDate")
    private LocalDate reviewDate;

    @Property("owner")
    private String owner;

    @Property("approver")
    private String approver;

    @Property("scope")
    private String scope;

    @Property("applicability")
    private String applicability;

    @Property("requirements")
    private String requirements;

    @Property("exceptions")
    private String exceptions;

    @Property("consequences")
    private String consequences;

    @Property("references")
    private String references;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public Policy() {
        super();
    }

    public Policy(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                  String workspaceId, String name, String description, String createdBy, String updatedBy,
                  String policyType, PolicyStatus status, String version, LocalDate effectiveDate,
                  LocalDate expirationDate, LocalDate reviewDate, String owner, String approver,
                  String scope, String applicability, String requirements, String exceptions,
                  String consequences, String references) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.policyType = policyType;
        this.status = status;
        this.version = version;
        this.effectiveDate = effectiveDate;
        this.expirationDate = expirationDate;
        this.reviewDate = reviewDate;
        this.owner = owner;
        this.approver = approver;
        this.scope = scope;
        this.applicability = applicability;
        this.requirements = requirements;
        this.exceptions = exceptions;
        this.consequences = consequences;
        this.references = references;
    }

    // Getters and Setters
    public String getPolicyType() { return policyType; }
    public void setPolicyType(String policyType) { this.policyType = policyType; }

    public PolicyStatus getStatus() { return status; }
    public void setStatus(PolicyStatus status) { this.status = status; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public LocalDate getEffectiveDate() { return effectiveDate; }
    public void setEffectiveDate(LocalDate effectiveDate) { this.effectiveDate = effectiveDate; }

    public LocalDate getExpirationDate() { return expirationDate; }
    public void setExpirationDate(LocalDate expirationDate) { this.expirationDate = expirationDate; }

    public LocalDate getReviewDate() { return reviewDate; }
    public void setReviewDate(LocalDate reviewDate) { this.reviewDate = reviewDate; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public String getApprover() { return approver; }
    public void setApprover(String approver) { this.approver = approver; }

    public String getScope() { return scope; }
    public void setScope(String scope) { this.scope = scope; }

    public String getApplicability() { return applicability; }
    public void setApplicability(String applicability) { this.applicability = applicability; }

    public String getRequirements() { return requirements; }
    public void setRequirements(String requirements) { this.requirements = requirements; }

    public String getExceptions() { return exceptions; }
    public void setExceptions(String exceptions) { this.exceptions = exceptions; }

    public String getConsequences() { return consequences; }
    public void setConsequences(String consequences) { this.consequences = consequences; }

    public String getReferences() { return references; }
    public void setReferences(String references) { this.references = references; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static PolicyBuilder builder() { return new PolicyBuilder(); }

    public static class PolicyBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String policyType;
        private PolicyStatus status = PolicyStatus.DRAFT;
        private String version = "1.0";
        private LocalDate effectiveDate;
        private LocalDate expirationDate;
        private LocalDate reviewDate;
        private String owner;
        private String approver;
        private String scope;
        private String applicability;
        private String requirements;
        private String exceptions;
        private String consequences;
        private String references;

        public PolicyBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public PolicyBuilder id(String id) { this.id = id; return this; }
        public PolicyBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public PolicyBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public PolicyBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public PolicyBuilder name(String name) { this.name = name; return this; }
        public PolicyBuilder description(String description) { this.description = description; return this; }
        public PolicyBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public PolicyBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public PolicyBuilder policyType(String policyType) { this.policyType = policyType; return this; }
        public PolicyBuilder status(PolicyStatus status) { this.status = status; return this; }
        public PolicyBuilder version(String version) { this.version = version; return this; }
        public PolicyBuilder effectiveDate(LocalDate effectiveDate) { this.effectiveDate = effectiveDate; return this; }
        public PolicyBuilder expirationDate(LocalDate expirationDate) { this.expirationDate = expirationDate; return this; }
        public PolicyBuilder reviewDate(LocalDate reviewDate) { this.reviewDate = reviewDate; return this; }
        public PolicyBuilder owner(String owner) { this.owner = owner; return this; }
        public PolicyBuilder approver(String approver) { this.approver = approver; return this; }
        public PolicyBuilder scope(String scope) { this.scope = scope; return this; }
        public PolicyBuilder applicability(String applicability) { this.applicability = applicability; return this; }
        public PolicyBuilder requirements(String requirements) { this.requirements = requirements; return this; }
        public PolicyBuilder exceptions(String exceptions) { this.exceptions = exceptions; return this; }
        public PolicyBuilder consequences(String consequences) { this.consequences = consequences; return this; }
        public PolicyBuilder references(String references) { this.references = references; return this; }

        public Policy build() {
            return new Policy(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, policyType, status, version, effectiveDate, expirationDate,
                    reviewDate, owner, approver, scope, applicability, requirements, exceptions,
                    consequences, references);
        }
    }
}
