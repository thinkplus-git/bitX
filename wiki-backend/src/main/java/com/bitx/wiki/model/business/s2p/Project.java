package com.bitx.wiki.model.business.s2p;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.ProjectStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Project - Delivery project for implementing proposals.
 * Links to requirements, digital products, and budgets.
 */
@Node("Project")
public class Project extends WorkspaceScopedEntity {

    @Property("proposalId")
    private String proposalId;

    @Property("initiativeId")
    private String initiativeId;

    @Property("status")
    private ProjectStatus status;

    @Property("projectType")
    private String projectType;

    @Property("methodology")
    private String methodology;

    @Property("startDate")
    private LocalDate startDate;

    @Property("plannedEndDate")
    private LocalDate plannedEndDate;

    @Property("actualEndDate")
    private LocalDate actualEndDate;

    @Property("projectManager")
    private String projectManager;

    @Property("sponsor")
    private String sponsor;

    @Property("teamSize")
    private Integer teamSize;

    @Property("estimatedEffort")
    private BigDecimal estimatedEffort;

    @Property("actualEffort")
    private BigDecimal actualEffort;

    @Property("effortUnit")
    private String effortUnit;

    @Property("budgetId")
    private String budgetId;

    @Property("scope")
    private String scope;

    @Property("objectives")
    private String objectives;

    @Property("deliverables")
    private String deliverables;

    @Property("risks")
    private String risks;

    @Property("milestones")
    private String milestones;

    @Property("phase")
    private String phase;

    @Property("healthStatus")
    private String healthStatus;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "HAS_STAKEHOLDER", direction = Relationship.Direction.OUTGOING)
    private Set<Stakeholder> stakeholders = new HashSet<>();

    public Project() {
        super();
    }

    public Project(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                   String workspaceId, String name, String description, String createdBy, String updatedBy,
                   String proposalId, String initiativeId, ProjectStatus status, String projectType,
                   String methodology, LocalDate startDate, LocalDate plannedEndDate, LocalDate actualEndDate,
                   String projectManager, String sponsor, Integer teamSize, BigDecimal estimatedEffort,
                   BigDecimal actualEffort, String effortUnit, String budgetId, String scope, String objectives,
                   String deliverables, String risks, String milestones, String phase, String healthStatus) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.proposalId = proposalId;
        this.initiativeId = initiativeId;
        this.status = status;
        this.projectType = projectType;
        this.methodology = methodology;
        this.startDate = startDate;
        this.plannedEndDate = plannedEndDate;
        this.actualEndDate = actualEndDate;
        this.projectManager = projectManager;
        this.sponsor = sponsor;
        this.teamSize = teamSize;
        this.estimatedEffort = estimatedEffort;
        this.actualEffort = actualEffort;
        this.effortUnit = effortUnit;
        this.budgetId = budgetId;
        this.scope = scope;
        this.objectives = objectives;
        this.deliverables = deliverables;
        this.risks = risks;
        this.milestones = milestones;
        this.phase = phase;
        this.healthStatus = healthStatus;
    }

    // Getters and Setters
    public String getProposalId() { return proposalId; }
    public void setProposalId(String proposalId) { this.proposalId = proposalId; }

    public String getInitiativeId() { return initiativeId; }
    public void setInitiativeId(String initiativeId) { this.initiativeId = initiativeId; }

    public ProjectStatus getStatus() { return status; }
    public void setStatus(ProjectStatus status) { this.status = status; }

    public String getProjectType() { return projectType; }
    public void setProjectType(String projectType) { this.projectType = projectType; }

    public String getMethodology() { return methodology; }
    public void setMethodology(String methodology) { this.methodology = methodology; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getPlannedEndDate() { return plannedEndDate; }
    public void setPlannedEndDate(LocalDate plannedEndDate) { this.plannedEndDate = plannedEndDate; }

    public LocalDate getActualEndDate() { return actualEndDate; }
    public void setActualEndDate(LocalDate actualEndDate) { this.actualEndDate = actualEndDate; }

    public String getProjectManager() { return projectManager; }
    public void setProjectManager(String projectManager) { this.projectManager = projectManager; }

    public String getSponsor() { return sponsor; }
    public void setSponsor(String sponsor) { this.sponsor = sponsor; }

    public Integer getTeamSize() { return teamSize; }
    public void setTeamSize(Integer teamSize) { this.teamSize = teamSize; }

    public BigDecimal getEstimatedEffort() { return estimatedEffort; }
    public void setEstimatedEffort(BigDecimal estimatedEffort) { this.estimatedEffort = estimatedEffort; }

    public BigDecimal getActualEffort() { return actualEffort; }
    public void setActualEffort(BigDecimal actualEffort) { this.actualEffort = actualEffort; }

    public String getEffortUnit() { return effortUnit; }
    public void setEffortUnit(String effortUnit) { this.effortUnit = effortUnit; }

    public String getBudgetId() { return budgetId; }
    public void setBudgetId(String budgetId) { this.budgetId = budgetId; }

    public String getScope() { return scope; }
    public void setScope(String scope) { this.scope = scope; }

    public String getObjectives() { return objectives; }
    public void setObjectives(String objectives) { this.objectives = objectives; }

    public String getDeliverables() { return deliverables; }
    public void setDeliverables(String deliverables) { this.deliverables = deliverables; }

    public String getRisks() { return risks; }
    public void setRisks(String risks) { this.risks = risks; }

    public String getMilestones() { return milestones; }
    public void setMilestones(String milestones) { this.milestones = milestones; }

    public String getPhase() { return phase; }
    public void setPhase(String phase) { this.phase = phase; }

    public String getHealthStatus() { return healthStatus; }
    public void setHealthStatus(String healthStatus) { this.healthStatus = healthStatus; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<Stakeholder> getStakeholders() { return stakeholders; }
    public void setStakeholders(Set<Stakeholder> stakeholders) { this.stakeholders = stakeholders; }

    // Builder
    public static ProjectBuilder builder() { return new ProjectBuilder(); }

    public static class ProjectBuilder {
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
        private String initiativeId;
        private ProjectStatus status = ProjectStatus.PROPOSED;
        private String projectType;
        private String methodology = "AGILE";
        private LocalDate startDate;
        private LocalDate plannedEndDate;
        private LocalDate actualEndDate;
        private String projectManager;
        private String sponsor;
        private Integer teamSize;
        private BigDecimal estimatedEffort;
        private BigDecimal actualEffort;
        private String effortUnit = "PERSON_DAYS";
        private String budgetId;
        private String scope;
        private String objectives;
        private String deliverables;
        private String risks;
        private String milestones;
        private String phase;
        private String healthStatus = "GREEN";

        public ProjectBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public ProjectBuilder id(String id) { this.id = id; return this; }
        public ProjectBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ProjectBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public ProjectBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public ProjectBuilder name(String name) { this.name = name; return this; }
        public ProjectBuilder description(String description) { this.description = description; return this; }
        public ProjectBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public ProjectBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public ProjectBuilder proposalId(String proposalId) { this.proposalId = proposalId; return this; }
        public ProjectBuilder initiativeId(String initiativeId) { this.initiativeId = initiativeId; return this; }
        public ProjectBuilder status(ProjectStatus status) { this.status = status; return this; }
        public ProjectBuilder projectType(String projectType) { this.projectType = projectType; return this; }
        public ProjectBuilder methodology(String methodology) { this.methodology = methodology; return this; }
        public ProjectBuilder startDate(LocalDate startDate) { this.startDate = startDate; return this; }
        public ProjectBuilder plannedEndDate(LocalDate plannedEndDate) { this.plannedEndDate = plannedEndDate; return this; }
        public ProjectBuilder actualEndDate(LocalDate actualEndDate) { this.actualEndDate = actualEndDate; return this; }
        public ProjectBuilder projectManager(String projectManager) { this.projectManager = projectManager; return this; }
        public ProjectBuilder sponsor(String sponsor) { this.sponsor = sponsor; return this; }
        public ProjectBuilder teamSize(Integer teamSize) { this.teamSize = teamSize; return this; }
        public ProjectBuilder estimatedEffort(BigDecimal estimatedEffort) { this.estimatedEffort = estimatedEffort; return this; }
        public ProjectBuilder actualEffort(BigDecimal actualEffort) { this.actualEffort = actualEffort; return this; }
        public ProjectBuilder effortUnit(String effortUnit) { this.effortUnit = effortUnit; return this; }
        public ProjectBuilder budgetId(String budgetId) { this.budgetId = budgetId; return this; }
        public ProjectBuilder scope(String scope) { this.scope = scope; return this; }
        public ProjectBuilder objectives(String objectives) { this.objectives = objectives; return this; }
        public ProjectBuilder deliverables(String deliverables) { this.deliverables = deliverables; return this; }
        public ProjectBuilder risks(String risks) { this.risks = risks; return this; }
        public ProjectBuilder milestones(String milestones) { this.milestones = milestones; return this; }
        public ProjectBuilder phase(String phase) { this.phase = phase; return this; }
        public ProjectBuilder healthStatus(String healthStatus) { this.healthStatus = healthStatus; return this; }

        public Project build() {
            return new Project(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, proposalId, initiativeId, status, projectType, methodology,
                    startDate, plannedEndDate, actualEndDate, projectManager, sponsor, teamSize,
                    estimatedEffort, actualEffort, effortUnit, budgetId, scope, objectives, deliverables,
                    risks, milestones, phase, healthStatus);
        }
    }
}
