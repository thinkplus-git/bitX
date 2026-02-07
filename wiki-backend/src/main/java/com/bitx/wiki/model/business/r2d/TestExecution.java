package com.bitx.wiki.model.business.r2d;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.TestExecutionStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Test Execution - Test run records.
 * Represents the execution of a test case with results.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("TestExecution")
public class TestExecution extends WorkspaceScopedEntity {

    @Property("testCaseId")
    private String testCaseId;

    @Property("buildId")
    private String buildId;

    @Property("environmentId")
    private String environmentId;

    @Property("releaseId")
    private String releaseId;

    @Property("status")
    private TestExecutionStatus status;

    @Property("executedBy")
    private String executedBy;

    @Property("executedAt")
    private LocalDateTime executedAt;

    @Property("startedAt")
    private LocalDateTime startedAt;

    @Property("completedAt")
    private LocalDateTime completedAt;

    @Property("duration")
    private Long duration;

    @Property("actualResult")
    private String actualResult;

    @Property("comments")
    private String comments;

    @Property("logs")
    private String logs;

    @Property("screenshots")
    private Set<String> screenshots = new HashSet<>();

    @Property("automated")
    private Boolean automated;

    @Property("pipelineUrl")
    private String pipelineUrl;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "FOUND_DEFECT", direction = Relationship.Direction.OUTGOING)
    private Set<Defect> defects = new HashSet<>();

    public TestExecution() {
        super();
    }

    public TestExecution(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                         String workspaceId, String name, String description, String createdBy, String updatedBy,
                         String testCaseId, String buildId, String environmentId, String releaseId,
                         TestExecutionStatus status, String executedBy, LocalDateTime executedAt,
                         LocalDateTime startedAt, LocalDateTime completedAt, Long duration,
                         String actualResult, String comments, String logs, Boolean automated, String pipelineUrl) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.testCaseId = testCaseId;
        this.buildId = buildId;
        this.environmentId = environmentId;
        this.releaseId = releaseId;
        this.status = status;
        this.executedBy = executedBy;
        this.executedAt = executedAt;
        this.startedAt = startedAt;
        this.completedAt = completedAt;
        this.duration = duration;
        this.actualResult = actualResult;
        this.comments = comments;
        this.logs = logs;
        this.automated = automated;
        this.pipelineUrl = pipelineUrl;
    }

    // Getters and Setters
    public String getTestCaseId() { return testCaseId; }
    public void setTestCaseId(String testCaseId) { this.testCaseId = testCaseId; }

    public String getBuildId() { return buildId; }
    public void setBuildId(String buildId) { this.buildId = buildId; }

    public String getEnvironmentId() { return environmentId; }
    public void setEnvironmentId(String environmentId) { this.environmentId = environmentId; }

    public String getReleaseId() { return releaseId; }
    public void setReleaseId(String releaseId) { this.releaseId = releaseId; }

    public TestExecutionStatus getStatus() { return status; }
    public void setStatus(TestExecutionStatus status) { this.status = status; }

    public String getExecutedBy() { return executedBy; }
    public void setExecutedBy(String executedBy) { this.executedBy = executedBy; }

    public LocalDateTime getExecutedAt() { return executedAt; }
    public void setExecutedAt(LocalDateTime executedAt) { this.executedAt = executedAt; }

    public LocalDateTime getStartedAt() { return startedAt; }
    public void setStartedAt(LocalDateTime startedAt) { this.startedAt = startedAt; }

    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }

    public Long getDuration() { return duration; }
    public void setDuration(Long duration) { this.duration = duration; }

    public String getActualResult() { return actualResult; }
    public void setActualResult(String actualResult) { this.actualResult = actualResult; }

    public String getComments() { return comments; }
    public void setComments(String comments) { this.comments = comments; }

    public String getLogs() { return logs; }
    public void setLogs(String logs) { this.logs = logs; }

    public Set<String> getScreenshots() { return screenshots; }
    public void setScreenshots(Set<String> screenshots) { this.screenshots = screenshots; }

    public Boolean getAutomated() { return automated; }
    public void setAutomated(Boolean automated) { this.automated = automated; }

    public String getPipelineUrl() { return pipelineUrl; }
    public void setPipelineUrl(String pipelineUrl) { this.pipelineUrl = pipelineUrl; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<Defect> getDefects() { return defects; }
    public void setDefects(Set<Defect> defects) { this.defects = defects; }

    // Builder
    public static TestExecutionBuilder builder() { return new TestExecutionBuilder(); }

    public static class TestExecutionBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String testCaseId;
        private String buildId;
        private String environmentId;
        private String releaseId;
        private TestExecutionStatus status = TestExecutionStatus.PENDING;
        private String executedBy;
        private LocalDateTime executedAt;
        private LocalDateTime startedAt;
        private LocalDateTime completedAt;
        private Long duration;
        private String actualResult;
        private String comments;
        private String logs;
        private Boolean automated = false;
        private String pipelineUrl;

        public TestExecutionBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public TestExecutionBuilder id(String id) { this.id = id; return this; }
        public TestExecutionBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public TestExecutionBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public TestExecutionBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public TestExecutionBuilder name(String name) { this.name = name; return this; }
        public TestExecutionBuilder description(String description) { this.description = description; return this; }
        public TestExecutionBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public TestExecutionBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public TestExecutionBuilder testCaseId(String testCaseId) { this.testCaseId = testCaseId; return this; }
        public TestExecutionBuilder buildId(String buildId) { this.buildId = buildId; return this; }
        public TestExecutionBuilder environmentId(String environmentId) { this.environmentId = environmentId; return this; }
        public TestExecutionBuilder releaseId(String releaseId) { this.releaseId = releaseId; return this; }
        public TestExecutionBuilder status(TestExecutionStatus status) { this.status = status; return this; }
        public TestExecutionBuilder executedBy(String executedBy) { this.executedBy = executedBy; return this; }
        public TestExecutionBuilder executedAt(LocalDateTime executedAt) { this.executedAt = executedAt; return this; }
        public TestExecutionBuilder startedAt(LocalDateTime startedAt) { this.startedAt = startedAt; return this; }
        public TestExecutionBuilder completedAt(LocalDateTime completedAt) { this.completedAt = completedAt; return this; }
        public TestExecutionBuilder duration(Long duration) { this.duration = duration; return this; }
        public TestExecutionBuilder actualResult(String actualResult) { this.actualResult = actualResult; return this; }
        public TestExecutionBuilder comments(String comments) { this.comments = comments; return this; }
        public TestExecutionBuilder logs(String logs) { this.logs = logs; return this; }
        public TestExecutionBuilder automated(Boolean automated) { this.automated = automated; return this; }
        public TestExecutionBuilder pipelineUrl(String pipelineUrl) { this.pipelineUrl = pipelineUrl; return this; }

        public TestExecution build() {
            return new TestExecution(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, testCaseId, buildId, environmentId, releaseId, status, executedBy,
                    executedAt, startedAt, completedAt, duration, actualResult, comments, logs, automated,
                    pipelineUrl);
        }
    }
}
