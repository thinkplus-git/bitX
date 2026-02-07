package com.bitx.wiki.model.business.s2p;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.StakeholderType;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Stakeholder - Key person with interest in initiatives/projects.
 * Captures stakeholder information for engagement and communication.
 */
@Node("Stakeholder")
public class Stakeholder extends WorkspaceScopedEntity {

    @Property("stakeholderType")
    private StakeholderType stakeholderType;

    @Property("email")
    private String email;

    @Property("phone")
    private String phone;

    @Property("organization")
    private String organization;

    @Property("department")
    private String department;

    @Property("role")
    private String role;

    @Property("influenceLevel")
    private String influenceLevel;

    @Property("interestLevel")
    private String interestLevel;

    @Property("engagementStrategy")
    private String engagementStrategy;

    @Property("communicationPreference")
    private String communicationPreference;

    @Property("expectations")
    private String expectations;

    @Property("concerns")
    private String concerns;

    @Property("supportLevel")
    private String supportLevel;

    @Property("isActive")
    private Boolean isActive;

    @Property("notes")
    private String notes;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public Stakeholder() {
        super();
    }

    public Stakeholder(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                       String workspaceId, String name, String description, String createdBy, String updatedBy,
                       StakeholderType stakeholderType, String email, String phone, String organization,
                       String department, String role, String influenceLevel, String interestLevel,
                       String engagementStrategy, String communicationPreference, String expectations,
                       String concerns, String supportLevel, Boolean isActive, String notes) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.stakeholderType = stakeholderType;
        this.email = email;
        this.phone = phone;
        this.organization = organization;
        this.department = department;
        this.role = role;
        this.influenceLevel = influenceLevel;
        this.interestLevel = interestLevel;
        this.engagementStrategy = engagementStrategy;
        this.communicationPreference = communicationPreference;
        this.expectations = expectations;
        this.concerns = concerns;
        this.supportLevel = supportLevel;
        this.isActive = isActive;
        this.notes = notes;
    }

    // Getters and Setters
    public StakeholderType getStakeholderType() { return stakeholderType; }
    public void setStakeholderType(StakeholderType stakeholderType) { this.stakeholderType = stakeholderType; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getOrganization() { return organization; }
    public void setOrganization(String organization) { this.organization = organization; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }

    public String getInfluenceLevel() { return influenceLevel; }
    public void setInfluenceLevel(String influenceLevel) { this.influenceLevel = influenceLevel; }

    public String getInterestLevel() { return interestLevel; }
    public void setInterestLevel(String interestLevel) { this.interestLevel = interestLevel; }

    public String getEngagementStrategy() { return engagementStrategy; }
    public void setEngagementStrategy(String engagementStrategy) { this.engagementStrategy = engagementStrategy; }

    public String getCommunicationPreference() { return communicationPreference; }
    public void setCommunicationPreference(String communicationPreference) { this.communicationPreference = communicationPreference; }

    public String getExpectations() { return expectations; }
    public void setExpectations(String expectations) { this.expectations = expectations; }

    public String getConcerns() { return concerns; }
    public void setConcerns(String concerns) { this.concerns = concerns; }

    public String getSupportLevel() { return supportLevel; }
    public void setSupportLevel(String supportLevel) { this.supportLevel = supportLevel; }

    public Boolean getIsActive() { return isActive; }
    public void setIsActive(Boolean isActive) { this.isActive = isActive; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static StakeholderBuilder builder() { return new StakeholderBuilder(); }

    public static class StakeholderBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private StakeholderType stakeholderType = StakeholderType.BUSINESS_OWNER;
        private String email;
        private String phone;
        private String organization;
        private String department;
        private String role;
        private String influenceLevel = "MEDIUM";
        private String interestLevel = "MEDIUM";
        private String engagementStrategy;
        private String communicationPreference;
        private String expectations;
        private String concerns;
        private String supportLevel = "NEUTRAL";
        private Boolean isActive = true;
        private String notes;

        public StakeholderBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public StakeholderBuilder id(String id) { this.id = id; return this; }
        public StakeholderBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public StakeholderBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public StakeholderBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public StakeholderBuilder name(String name) { this.name = name; return this; }
        public StakeholderBuilder description(String description) { this.description = description; return this; }
        public StakeholderBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public StakeholderBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public StakeholderBuilder stakeholderType(StakeholderType stakeholderType) { this.stakeholderType = stakeholderType; return this; }
        public StakeholderBuilder email(String email) { this.email = email; return this; }
        public StakeholderBuilder phone(String phone) { this.phone = phone; return this; }
        public StakeholderBuilder organization(String organization) { this.organization = organization; return this; }
        public StakeholderBuilder department(String department) { this.department = department; return this; }
        public StakeholderBuilder role(String role) { this.role = role; return this; }
        public StakeholderBuilder influenceLevel(String influenceLevel) { this.influenceLevel = influenceLevel; return this; }
        public StakeholderBuilder interestLevel(String interestLevel) { this.interestLevel = interestLevel; return this; }
        public StakeholderBuilder engagementStrategy(String engagementStrategy) { this.engagementStrategy = engagementStrategy; return this; }
        public StakeholderBuilder communicationPreference(String communicationPreference) { this.communicationPreference = communicationPreference; return this; }
        public StakeholderBuilder expectations(String expectations) { this.expectations = expectations; return this; }
        public StakeholderBuilder concerns(String concerns) { this.concerns = concerns; return this; }
        public StakeholderBuilder supportLevel(String supportLevel) { this.supportLevel = supportLevel; return this; }
        public StakeholderBuilder isActive(Boolean isActive) { this.isActive = isActive; return this; }
        public StakeholderBuilder notes(String notes) { this.notes = notes; return this; }

        public Stakeholder build() {
            return new Stakeholder(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, stakeholderType, email, phone, organization, department,
                    role, influenceLevel, interestLevel, engagementStrategy, communicationPreference,
                    expectations, concerns, supportLevel, isActive, notes);
        }
    }
}
