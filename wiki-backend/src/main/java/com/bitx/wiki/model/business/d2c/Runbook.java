package com.bitx.wiki.model.business.d2c;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.RunbookStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Runbook - Operational procedures.
 * Represents documented procedures for handling operational tasks and incidents.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("Runbook")
public class Runbook extends WorkspaceScopedEntity {

    @Property("runbookNumber")
    private String runbookNumber;

    @Property("status")
    private RunbookStatus status;

    @Property("runbookType")
    private String runbookType;

    @Property("category")
    private String category;

    @Property("version")
    private String version;

    @Property("applicableTo")
    private String applicableTo;

    @Property("prerequisites")
    private String prerequisites;

    @Property("steps")
    private String steps;

    @Property("expectedOutcome")
    private String expectedOutcome;

    @Property("rollbackProcedure")
    private String rollbackProcedure;

    @Property("estimatedDuration")
    private String estimatedDuration;

    @Property("author")
    private String author;

    @Property("approvedBy")
    private String approvedBy;

    @Property("approvedAt")
    private LocalDateTime approvedAt;

    @Property("publishedAt")
    private LocalDateTime publishedAt;

    @Property("lastReviewedAt")
    private LocalDateTime lastReviewedAt;

    @Property("lastReviewedBy")
    private String lastReviewedBy;

    @Property("nextReviewDate")
    private LocalDateTime nextReviewDate;

    @Property("executionCount")
    private Integer executionCount;

    @Property("successRate")
    private Double successRate;

    @Property("relatedServiceId")
    private String relatedServiceId;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public Runbook() {
        super();
    }

    public Runbook(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                   String workspaceId, String name, String description, String createdBy, String updatedBy,
                   String runbookNumber, RunbookStatus status, String runbookType, String category, String version,
                   String applicableTo, String prerequisites, String steps, String expectedOutcome,
                   String rollbackProcedure, String estimatedDuration, String author, String approvedBy,
                   LocalDateTime approvedAt, LocalDateTime publishedAt, LocalDateTime lastReviewedAt,
                   String lastReviewedBy, LocalDateTime nextReviewDate, Integer executionCount, Double successRate,
                   String relatedServiceId) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.runbookNumber = runbookNumber;
        this.status = status;
        this.runbookType = runbookType;
        this.category = category;
        this.version = version;
        this.applicableTo = applicableTo;
        this.prerequisites = prerequisites;
        this.steps = steps;
        this.expectedOutcome = expectedOutcome;
        this.rollbackProcedure = rollbackProcedure;
        this.estimatedDuration = estimatedDuration;
        this.author = author;
        this.approvedBy = approvedBy;
        this.approvedAt = approvedAt;
        this.publishedAt = publishedAt;
        this.lastReviewedAt = lastReviewedAt;
        this.lastReviewedBy = lastReviewedBy;
        this.nextReviewDate = nextReviewDate;
        this.executionCount = executionCount;
        this.successRate = successRate;
        this.relatedServiceId = relatedServiceId;
    }

    // Getters and Setters
    public String getRunbookNumber() { return runbookNumber; }
    public void setRunbookNumber(String runbookNumber) { this.runbookNumber = runbookNumber; }

    public RunbookStatus getStatus() { return status; }
    public void setStatus(RunbookStatus status) { this.status = status; }

    public String getRunbookType() { return runbookType; }
    public void setRunbookType(String runbookType) { this.runbookType = runbookType; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getApplicableTo() { return applicableTo; }
    public void setApplicableTo(String applicableTo) { this.applicableTo = applicableTo; }

    public String getPrerequisites() { return prerequisites; }
    public void setPrerequisites(String prerequisites) { this.prerequisites = prerequisites; }

    public String getSteps() { return steps; }
    public void setSteps(String steps) { this.steps = steps; }

    public String getExpectedOutcome() { return expectedOutcome; }
    public void setExpectedOutcome(String expectedOutcome) { this.expectedOutcome = expectedOutcome; }

    public String getRollbackProcedure() { return rollbackProcedure; }
    public void setRollbackProcedure(String rollbackProcedure) { this.rollbackProcedure = rollbackProcedure; }

    public String getEstimatedDuration() { return estimatedDuration; }
    public void setEstimatedDuration(String estimatedDuration) { this.estimatedDuration = estimatedDuration; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getApprovedBy() { return approvedBy; }
    public void setApprovedBy(String approvedBy) { this.approvedBy = approvedBy; }

    public LocalDateTime getApprovedAt() { return approvedAt; }
    public void setApprovedAt(LocalDateTime approvedAt) { this.approvedAt = approvedAt; }

    public LocalDateTime getPublishedAt() { return publishedAt; }
    public void setPublishedAt(LocalDateTime publishedAt) { this.publishedAt = publishedAt; }

    public LocalDateTime getLastReviewedAt() { return lastReviewedAt; }
    public void setLastReviewedAt(LocalDateTime lastReviewedAt) { this.lastReviewedAt = lastReviewedAt; }

    public String getLastReviewedBy() { return lastReviewedBy; }
    public void setLastReviewedBy(String lastReviewedBy) { this.lastReviewedBy = lastReviewedBy; }

    public LocalDateTime getNextReviewDate() { return nextReviewDate; }
    public void setNextReviewDate(LocalDateTime nextReviewDate) { this.nextReviewDate = nextReviewDate; }

    public Integer getExecutionCount() { return executionCount; }
    public void setExecutionCount(Integer executionCount) { this.executionCount = executionCount; }

    public Double getSuccessRate() { return successRate; }
    public void setSuccessRate(Double successRate) { this.successRate = successRate; }

    public String getRelatedServiceId() { return relatedServiceId; }
    public void setRelatedServiceId(String relatedServiceId) { this.relatedServiceId = relatedServiceId; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static RunbookBuilder builder() { return new RunbookBuilder(); }

    public static class RunbookBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String runbookNumber;
        private RunbookStatus status = RunbookStatus.DRAFT;
        private String runbookType = "Operational";
        private String category;
        private String version = "1.0";
        private String applicableTo;
        private String prerequisites;
        private String steps;
        private String expectedOutcome;
        private String rollbackProcedure;
        private String estimatedDuration;
        private String author;
        private String approvedBy;
        private LocalDateTime approvedAt;
        private LocalDateTime publishedAt;
        private LocalDateTime lastReviewedAt;
        private String lastReviewedBy;
        private LocalDateTime nextReviewDate;
        private Integer executionCount = 0;
        private Double successRate;
        private String relatedServiceId;

        public RunbookBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public RunbookBuilder id(String id) { this.id = id; return this; }
        public RunbookBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public RunbookBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public RunbookBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public RunbookBuilder name(String name) { this.name = name; return this; }
        public RunbookBuilder description(String description) { this.description = description; return this; }
        public RunbookBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public RunbookBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public RunbookBuilder runbookNumber(String runbookNumber) { this.runbookNumber = runbookNumber; return this; }
        public RunbookBuilder status(RunbookStatus status) { this.status = status; return this; }
        public RunbookBuilder runbookType(String runbookType) { this.runbookType = runbookType; return this; }
        public RunbookBuilder category(String category) { this.category = category; return this; }
        public RunbookBuilder version(String version) { this.version = version; return this; }
        public RunbookBuilder applicableTo(String applicableTo) { this.applicableTo = applicableTo; return this; }
        public RunbookBuilder prerequisites(String prerequisites) { this.prerequisites = prerequisites; return this; }
        public RunbookBuilder steps(String steps) { this.steps = steps; return this; }
        public RunbookBuilder expectedOutcome(String expectedOutcome) { this.expectedOutcome = expectedOutcome; return this; }
        public RunbookBuilder rollbackProcedure(String rollbackProcedure) { this.rollbackProcedure = rollbackProcedure; return this; }
        public RunbookBuilder estimatedDuration(String estimatedDuration) { this.estimatedDuration = estimatedDuration; return this; }
        public RunbookBuilder author(String author) { this.author = author; return this; }
        public RunbookBuilder approvedBy(String approvedBy) { this.approvedBy = approvedBy; return this; }
        public RunbookBuilder approvedAt(LocalDateTime approvedAt) { this.approvedAt = approvedAt; return this; }
        public RunbookBuilder publishedAt(LocalDateTime publishedAt) { this.publishedAt = publishedAt; return this; }
        public RunbookBuilder lastReviewedAt(LocalDateTime lastReviewedAt) { this.lastReviewedAt = lastReviewedAt; return this; }
        public RunbookBuilder lastReviewedBy(String lastReviewedBy) { this.lastReviewedBy = lastReviewedBy; return this; }
        public RunbookBuilder nextReviewDate(LocalDateTime nextReviewDate) { this.nextReviewDate = nextReviewDate; return this; }
        public RunbookBuilder executionCount(Integer executionCount) { this.executionCount = executionCount; return this; }
        public RunbookBuilder successRate(Double successRate) { this.successRate = successRate; return this; }
        public RunbookBuilder relatedServiceId(String relatedServiceId) { this.relatedServiceId = relatedServiceId; return this; }

        public Runbook build() {
            return new Runbook(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, runbookNumber, status, runbookType, category, version, applicableTo,
                    prerequisites, steps, expectedOutcome, rollbackProcedure, estimatedDuration, author,
                    approvedBy, approvedAt, publishedAt, lastReviewedAt, lastReviewedBy, nextReviewDate,
                    executionCount, successRate, relatedServiceId);
        }
    }
}
