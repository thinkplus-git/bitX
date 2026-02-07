package com.bitx.wiki.model.business.d2c;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.KnownErrorStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Known Error - Documented problem with known root cause.
 * Represents a problem with an identified root cause and potentially a workaround.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("KnownError")
public class KnownError extends WorkspaceScopedEntity {

    @Property("errorNumber")
    private String errorNumber;

    @Property("status")
    private KnownErrorStatus status;

    @Property("problemId")
    private String problemId;

    @Property("rootCause")
    private String rootCause;

    @Property("symptoms")
    private String symptoms;

    @Property("affectedSystems")
    private String affectedSystems;

    @Property("workaroundId")
    private String workaroundId;

    @Property("workaroundDescription")
    private String workaroundDescription;

    @Property("permanentSolution")
    private String permanentSolution;

    @Property("solutionTargetDate")
    private LocalDateTime solutionTargetDate;

    @Property("publishedAt")
    private LocalDateTime publishedAt;

    @Property("publishedBy")
    private String publishedBy;

    @Property("lastReviewedAt")
    private LocalDateTime lastReviewedAt;

    @Property("lastReviewedBy")
    private String lastReviewedBy;

    @Property("incidentCount")
    private Integer incidentCount;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public KnownError() {
        super();
    }

    public KnownError(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                      String workspaceId, String name, String description, String createdBy, String updatedBy,
                      String errorNumber, KnownErrorStatus status, String problemId, String rootCause,
                      String symptoms, String affectedSystems, String workaroundId, String workaroundDescription,
                      String permanentSolution, LocalDateTime solutionTargetDate, LocalDateTime publishedAt,
                      String publishedBy, LocalDateTime lastReviewedAt, String lastReviewedBy, Integer incidentCount) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.errorNumber = errorNumber;
        this.status = status;
        this.problemId = problemId;
        this.rootCause = rootCause;
        this.symptoms = symptoms;
        this.affectedSystems = affectedSystems;
        this.workaroundId = workaroundId;
        this.workaroundDescription = workaroundDescription;
        this.permanentSolution = permanentSolution;
        this.solutionTargetDate = solutionTargetDate;
        this.publishedAt = publishedAt;
        this.publishedBy = publishedBy;
        this.lastReviewedAt = lastReviewedAt;
        this.lastReviewedBy = lastReviewedBy;
        this.incidentCount = incidentCount;
    }

    // Getters and Setters
    public String getErrorNumber() { return errorNumber; }
    public void setErrorNumber(String errorNumber) { this.errorNumber = errorNumber; }

    public KnownErrorStatus getStatus() { return status; }
    public void setStatus(KnownErrorStatus status) { this.status = status; }

    public String getProblemId() { return problemId; }
    public void setProblemId(String problemId) { this.problemId = problemId; }

    public String getRootCause() { return rootCause; }
    public void setRootCause(String rootCause) { this.rootCause = rootCause; }

    public String getSymptoms() { return symptoms; }
    public void setSymptoms(String symptoms) { this.symptoms = symptoms; }

    public String getAffectedSystems() { return affectedSystems; }
    public void setAffectedSystems(String affectedSystems) { this.affectedSystems = affectedSystems; }

    public String getWorkaroundId() { return workaroundId; }
    public void setWorkaroundId(String workaroundId) { this.workaroundId = workaroundId; }

    public String getWorkaroundDescription() { return workaroundDescription; }
    public void setWorkaroundDescription(String workaroundDescription) { this.workaroundDescription = workaroundDescription; }

    public String getPermanentSolution() { return permanentSolution; }
    public void setPermanentSolution(String permanentSolution) { this.permanentSolution = permanentSolution; }

    public LocalDateTime getSolutionTargetDate() { return solutionTargetDate; }
    public void setSolutionTargetDate(LocalDateTime solutionTargetDate) { this.solutionTargetDate = solutionTargetDate; }

    public LocalDateTime getPublishedAt() { return publishedAt; }
    public void setPublishedAt(LocalDateTime publishedAt) { this.publishedAt = publishedAt; }

    public String getPublishedBy() { return publishedBy; }
    public void setPublishedBy(String publishedBy) { this.publishedBy = publishedBy; }

    public LocalDateTime getLastReviewedAt() { return lastReviewedAt; }
    public void setLastReviewedAt(LocalDateTime lastReviewedAt) { this.lastReviewedAt = lastReviewedAt; }

    public String getLastReviewedBy() { return lastReviewedBy; }
    public void setLastReviewedBy(String lastReviewedBy) { this.lastReviewedBy = lastReviewedBy; }

    public Integer getIncidentCount() { return incidentCount; }
    public void setIncidentCount(Integer incidentCount) { this.incidentCount = incidentCount; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static KnownErrorBuilder builder() { return new KnownErrorBuilder(); }

    public static class KnownErrorBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String errorNumber;
        private KnownErrorStatus status = KnownErrorStatus.DRAFT;
        private String problemId;
        private String rootCause;
        private String symptoms;
        private String affectedSystems;
        private String workaroundId;
        private String workaroundDescription;
        private String permanentSolution;
        private LocalDateTime solutionTargetDate;
        private LocalDateTime publishedAt;
        private String publishedBy;
        private LocalDateTime lastReviewedAt;
        private String lastReviewedBy;
        private Integer incidentCount = 0;

        public KnownErrorBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public KnownErrorBuilder id(String id) { this.id = id; return this; }
        public KnownErrorBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public KnownErrorBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public KnownErrorBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public KnownErrorBuilder name(String name) { this.name = name; return this; }
        public KnownErrorBuilder description(String description) { this.description = description; return this; }
        public KnownErrorBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public KnownErrorBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public KnownErrorBuilder errorNumber(String errorNumber) { this.errorNumber = errorNumber; return this; }
        public KnownErrorBuilder status(KnownErrorStatus status) { this.status = status; return this; }
        public KnownErrorBuilder problemId(String problemId) { this.problemId = problemId; return this; }
        public KnownErrorBuilder rootCause(String rootCause) { this.rootCause = rootCause; return this; }
        public KnownErrorBuilder symptoms(String symptoms) { this.symptoms = symptoms; return this; }
        public KnownErrorBuilder affectedSystems(String affectedSystems) { this.affectedSystems = affectedSystems; return this; }
        public KnownErrorBuilder workaroundId(String workaroundId) { this.workaroundId = workaroundId; return this; }
        public KnownErrorBuilder workaroundDescription(String workaroundDescription) { this.workaroundDescription = workaroundDescription; return this; }
        public KnownErrorBuilder permanentSolution(String permanentSolution) { this.permanentSolution = permanentSolution; return this; }
        public KnownErrorBuilder solutionTargetDate(LocalDateTime solutionTargetDate) { this.solutionTargetDate = solutionTargetDate; return this; }
        public KnownErrorBuilder publishedAt(LocalDateTime publishedAt) { this.publishedAt = publishedAt; return this; }
        public KnownErrorBuilder publishedBy(String publishedBy) { this.publishedBy = publishedBy; return this; }
        public KnownErrorBuilder lastReviewedAt(LocalDateTime lastReviewedAt) { this.lastReviewedAt = lastReviewedAt; return this; }
        public KnownErrorBuilder lastReviewedBy(String lastReviewedBy) { this.lastReviewedBy = lastReviewedBy; return this; }
        public KnownErrorBuilder incidentCount(Integer incidentCount) { this.incidentCount = incidentCount; return this; }

        public KnownError build() {
            return new KnownError(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, errorNumber, status, problemId, rootCause, symptoms, affectedSystems,
                    workaroundId, workaroundDescription, permanentSolution, solutionTargetDate, publishedAt,
                    publishedBy, lastReviewedAt, lastReviewedBy, incidentCount);
        }
    }
}
