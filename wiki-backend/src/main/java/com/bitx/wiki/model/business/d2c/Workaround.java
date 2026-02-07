package com.bitx.wiki.model.business.d2c;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.WorkaroundStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Workaround - Temporary fix for a known error.
 * Represents a documented workaround until a permanent solution is available.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("Workaround")
public class Workaround extends WorkspaceScopedEntity {

    @Property("workaroundNumber")
    private String workaroundNumber;

    @Property("status")
    private WorkaroundStatus status;

    @Property("knownErrorId")
    private String knownErrorId;

    @Property("problemId")
    private String problemId;

    @Property("symptoms")
    private String symptoms;

    @Property("steps")
    private String steps;

    @Property("expectedOutcome")
    private String expectedOutcome;

    @Property("limitations")
    private String limitations;

    @Property("riskLevel")
    private String riskLevel;

    @Property("estimatedDuration")
    private String estimatedDuration;

    @Property("applicableTo")
    private String applicableTo;

    @Property("author")
    private String author;

    @Property("verifiedBy")
    private String verifiedBy;

    @Property("verifiedAt")
    private LocalDateTime verifiedAt;

    @Property("publishedAt")
    private LocalDateTime publishedAt;

    @Property("usageCount")
    private Integer usageCount;

    @Property("successCount")
    private Integer successCount;

    @Property("supersededById")
    private String supersededById;

    @Property("expirationDate")
    private LocalDateTime expirationDate;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public Workaround() {
        super();
    }

    public Workaround(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                      String workspaceId, String name, String description, String createdBy, String updatedBy,
                      String workaroundNumber, WorkaroundStatus status, String knownErrorId, String problemId,
                      String symptoms, String steps, String expectedOutcome, String limitations, String riskLevel,
                      String estimatedDuration, String applicableTo, String author, String verifiedBy,
                      LocalDateTime verifiedAt, LocalDateTime publishedAt, Integer usageCount, Integer successCount,
                      String supersededById, LocalDateTime expirationDate) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.workaroundNumber = workaroundNumber;
        this.status = status;
        this.knownErrorId = knownErrorId;
        this.problemId = problemId;
        this.symptoms = symptoms;
        this.steps = steps;
        this.expectedOutcome = expectedOutcome;
        this.limitations = limitations;
        this.riskLevel = riskLevel;
        this.estimatedDuration = estimatedDuration;
        this.applicableTo = applicableTo;
        this.author = author;
        this.verifiedBy = verifiedBy;
        this.verifiedAt = verifiedAt;
        this.publishedAt = publishedAt;
        this.usageCount = usageCount;
        this.successCount = successCount;
        this.supersededById = supersededById;
        this.expirationDate = expirationDate;
    }

    // Getters and Setters
    public String getWorkaroundNumber() { return workaroundNumber; }
    public void setWorkaroundNumber(String workaroundNumber) { this.workaroundNumber = workaroundNumber; }

    public WorkaroundStatus getStatus() { return status; }
    public void setStatus(WorkaroundStatus status) { this.status = status; }

    public String getKnownErrorId() { return knownErrorId; }
    public void setKnownErrorId(String knownErrorId) { this.knownErrorId = knownErrorId; }

    public String getProblemId() { return problemId; }
    public void setProblemId(String problemId) { this.problemId = problemId; }

    public String getSymptoms() { return symptoms; }
    public void setSymptoms(String symptoms) { this.symptoms = symptoms; }

    public String getSteps() { return steps; }
    public void setSteps(String steps) { this.steps = steps; }

    public String getExpectedOutcome() { return expectedOutcome; }
    public void setExpectedOutcome(String expectedOutcome) { this.expectedOutcome = expectedOutcome; }

    public String getLimitations() { return limitations; }
    public void setLimitations(String limitations) { this.limitations = limitations; }

    public String getRiskLevel() { return riskLevel; }
    public void setRiskLevel(String riskLevel) { this.riskLevel = riskLevel; }

    public String getEstimatedDuration() { return estimatedDuration; }
    public void setEstimatedDuration(String estimatedDuration) { this.estimatedDuration = estimatedDuration; }

    public String getApplicableTo() { return applicableTo; }
    public void setApplicableTo(String applicableTo) { this.applicableTo = applicableTo; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getVerifiedBy() { return verifiedBy; }
    public void setVerifiedBy(String verifiedBy) { this.verifiedBy = verifiedBy; }

    public LocalDateTime getVerifiedAt() { return verifiedAt; }
    public void setVerifiedAt(LocalDateTime verifiedAt) { this.verifiedAt = verifiedAt; }

    public LocalDateTime getPublishedAt() { return publishedAt; }
    public void setPublishedAt(LocalDateTime publishedAt) { this.publishedAt = publishedAt; }

    public Integer getUsageCount() { return usageCount; }
    public void setUsageCount(Integer usageCount) { this.usageCount = usageCount; }

    public Integer getSuccessCount() { return successCount; }
    public void setSuccessCount(Integer successCount) { this.successCount = successCount; }

    public String getSupersededById() { return supersededById; }
    public void setSupersededById(String supersededById) { this.supersededById = supersededById; }

    public LocalDateTime getExpirationDate() { return expirationDate; }
    public void setExpirationDate(LocalDateTime expirationDate) { this.expirationDate = expirationDate; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static WorkaroundBuilder builder() { return new WorkaroundBuilder(); }

    public static class WorkaroundBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String workaroundNumber;
        private WorkaroundStatus status = WorkaroundStatus.DRAFT;
        private String knownErrorId;
        private String problemId;
        private String symptoms;
        private String steps;
        private String expectedOutcome;
        private String limitations;
        private String riskLevel = "Low";
        private String estimatedDuration;
        private String applicableTo;
        private String author;
        private String verifiedBy;
        private LocalDateTime verifiedAt;
        private LocalDateTime publishedAt;
        private Integer usageCount = 0;
        private Integer successCount = 0;
        private String supersededById;
        private LocalDateTime expirationDate;

        public WorkaroundBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public WorkaroundBuilder id(String id) { this.id = id; return this; }
        public WorkaroundBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public WorkaroundBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public WorkaroundBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public WorkaroundBuilder name(String name) { this.name = name; return this; }
        public WorkaroundBuilder description(String description) { this.description = description; return this; }
        public WorkaroundBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public WorkaroundBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public WorkaroundBuilder workaroundNumber(String workaroundNumber) { this.workaroundNumber = workaroundNumber; return this; }
        public WorkaroundBuilder status(WorkaroundStatus status) { this.status = status; return this; }
        public WorkaroundBuilder knownErrorId(String knownErrorId) { this.knownErrorId = knownErrorId; return this; }
        public WorkaroundBuilder problemId(String problemId) { this.problemId = problemId; return this; }
        public WorkaroundBuilder symptoms(String symptoms) { this.symptoms = symptoms; return this; }
        public WorkaroundBuilder steps(String steps) { this.steps = steps; return this; }
        public WorkaroundBuilder expectedOutcome(String expectedOutcome) { this.expectedOutcome = expectedOutcome; return this; }
        public WorkaroundBuilder limitations(String limitations) { this.limitations = limitations; return this; }
        public WorkaroundBuilder riskLevel(String riskLevel) { this.riskLevel = riskLevel; return this; }
        public WorkaroundBuilder estimatedDuration(String estimatedDuration) { this.estimatedDuration = estimatedDuration; return this; }
        public WorkaroundBuilder applicableTo(String applicableTo) { this.applicableTo = applicableTo; return this; }
        public WorkaroundBuilder author(String author) { this.author = author; return this; }
        public WorkaroundBuilder verifiedBy(String verifiedBy) { this.verifiedBy = verifiedBy; return this; }
        public WorkaroundBuilder verifiedAt(LocalDateTime verifiedAt) { this.verifiedAt = verifiedAt; return this; }
        public WorkaroundBuilder publishedAt(LocalDateTime publishedAt) { this.publishedAt = publishedAt; return this; }
        public WorkaroundBuilder usageCount(Integer usageCount) { this.usageCount = usageCount; return this; }
        public WorkaroundBuilder successCount(Integer successCount) { this.successCount = successCount; return this; }
        public WorkaroundBuilder supersededById(String supersededById) { this.supersededById = supersededById; return this; }
        public WorkaroundBuilder expirationDate(LocalDateTime expirationDate) { this.expirationDate = expirationDate; return this; }

        public Workaround build() {
            return new Workaround(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, workaroundNumber, status, knownErrorId, problemId, symptoms, steps,
                    expectedOutcome, limitations, riskLevel, estimatedDuration, applicableTo, author,
                    verifiedBy, verifiedAt, publishedAt, usageCount, successCount, supersededById, expirationDate);
        }
    }
}
