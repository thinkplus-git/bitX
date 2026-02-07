package com.bitx.wiki.model.business.r2d;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.BuildStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Build - Build outputs and artifacts.
 * Represents compiled/packaged software artifacts from source code.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("Build")
public class Build extends WorkspaceScopedEntity {

    @Property("sourceCodeId")
    private String sourceCodeId;

    @Property("digitalProductId")
    private String digitalProductId;

    @Property("status")
    private BuildStatus status;

    @Property("buildNumber")
    private String buildNumber;

    @Property("version")
    private String version;

    @Property("commitHash")
    private String commitHash;

    @Property("branch")
    private String branch;

    @Property("artifactUrl")
    private String artifactUrl;

    @Property("pipelineUrl")
    private String pipelineUrl;

    @Property("startedAt")
    private LocalDateTime startedAt;

    @Property("completedAt")
    private LocalDateTime completedAt;

    @Property("duration")
    private Long duration;

    @Property("triggeredBy")
    private String triggeredBy;

    @Property("testsPassed")
    private Integer testsPassed;

    @Property("testsFailed")
    private Integer testsFailed;

    @Property("testsSkipped")
    private Integer testsSkipped;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "INCLUDED_IN", direction = Relationship.Direction.OUTGOING)
    private Set<Release> releases = new HashSet<>();

    public Build() {
        super();
    }

    public Build(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                 String workspaceId, String name, String description, String createdBy, String updatedBy,
                 String sourceCodeId, String digitalProductId, BuildStatus status, String buildNumber,
                 String version, String commitHash, String branch, String artifactUrl, String pipelineUrl,
                 LocalDateTime startedAt, LocalDateTime completedAt, Long duration, String triggeredBy,
                 Integer testsPassed, Integer testsFailed, Integer testsSkipped) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.sourceCodeId = sourceCodeId;
        this.digitalProductId = digitalProductId;
        this.status = status;
        this.buildNumber = buildNumber;
        this.version = version;
        this.commitHash = commitHash;
        this.branch = branch;
        this.artifactUrl = artifactUrl;
        this.pipelineUrl = pipelineUrl;
        this.startedAt = startedAt;
        this.completedAt = completedAt;
        this.duration = duration;
        this.triggeredBy = triggeredBy;
        this.testsPassed = testsPassed;
        this.testsFailed = testsFailed;
        this.testsSkipped = testsSkipped;
    }

    // Getters and Setters
    public String getSourceCodeId() { return sourceCodeId; }
    public void setSourceCodeId(String sourceCodeId) { this.sourceCodeId = sourceCodeId; }

    public String getDigitalProductId() { return digitalProductId; }
    public void setDigitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; }

    public BuildStatus getStatus() { return status; }
    public void setStatus(BuildStatus status) { this.status = status; }

    public String getBuildNumber() { return buildNumber; }
    public void setBuildNumber(String buildNumber) { this.buildNumber = buildNumber; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getCommitHash() { return commitHash; }
    public void setCommitHash(String commitHash) { this.commitHash = commitHash; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public String getArtifactUrl() { return artifactUrl; }
    public void setArtifactUrl(String artifactUrl) { this.artifactUrl = artifactUrl; }

    public String getPipelineUrl() { return pipelineUrl; }
    public void setPipelineUrl(String pipelineUrl) { this.pipelineUrl = pipelineUrl; }

    public LocalDateTime getStartedAt() { return startedAt; }
    public void setStartedAt(LocalDateTime startedAt) { this.startedAt = startedAt; }

    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }

    public Long getDuration() { return duration; }
    public void setDuration(Long duration) { this.duration = duration; }

    public String getTriggeredBy() { return triggeredBy; }
    public void setTriggeredBy(String triggeredBy) { this.triggeredBy = triggeredBy; }

    public Integer getTestsPassed() { return testsPassed; }
    public void setTestsPassed(Integer testsPassed) { this.testsPassed = testsPassed; }

    public Integer getTestsFailed() { return testsFailed; }
    public void setTestsFailed(Integer testsFailed) { this.testsFailed = testsFailed; }

    public Integer getTestsSkipped() { return testsSkipped; }
    public void setTestsSkipped(Integer testsSkipped) { this.testsSkipped = testsSkipped; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<Release> getReleases() { return releases; }
    public void setReleases(Set<Release> releases) { this.releases = releases; }

    // Builder
    public static BuildBuilder builder() { return new BuildBuilder(); }

    public static class BuildBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String sourceCodeId;
        private String digitalProductId;
        private BuildStatus status = BuildStatus.PENDING;
        private String buildNumber;
        private String version;
        private String commitHash;
        private String branch = "main";
        private String artifactUrl;
        private String pipelineUrl;
        private LocalDateTime startedAt;
        private LocalDateTime completedAt;
        private Long duration;
        private String triggeredBy;
        private Integer testsPassed = 0;
        private Integer testsFailed = 0;
        private Integer testsSkipped = 0;

        public BuildBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public BuildBuilder id(String id) { this.id = id; return this; }
        public BuildBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public BuildBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public BuildBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public BuildBuilder name(String name) { this.name = name; return this; }
        public BuildBuilder description(String description) { this.description = description; return this; }
        public BuildBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public BuildBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public BuildBuilder sourceCodeId(String sourceCodeId) { this.sourceCodeId = sourceCodeId; return this; }
        public BuildBuilder digitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; return this; }
        public BuildBuilder status(BuildStatus status) { this.status = status; return this; }
        public BuildBuilder buildNumber(String buildNumber) { this.buildNumber = buildNumber; return this; }
        public BuildBuilder version(String version) { this.version = version; return this; }
        public BuildBuilder commitHash(String commitHash) { this.commitHash = commitHash; return this; }
        public BuildBuilder branch(String branch) { this.branch = branch; return this; }
        public BuildBuilder artifactUrl(String artifactUrl) { this.artifactUrl = artifactUrl; return this; }
        public BuildBuilder pipelineUrl(String pipelineUrl) { this.pipelineUrl = pipelineUrl; return this; }
        public BuildBuilder startedAt(LocalDateTime startedAt) { this.startedAt = startedAt; return this; }
        public BuildBuilder completedAt(LocalDateTime completedAt) { this.completedAt = completedAt; return this; }
        public BuildBuilder duration(Long duration) { this.duration = duration; return this; }
        public BuildBuilder triggeredBy(String triggeredBy) { this.triggeredBy = triggeredBy; return this; }
        public BuildBuilder testsPassed(Integer testsPassed) { this.testsPassed = testsPassed; return this; }
        public BuildBuilder testsFailed(Integer testsFailed) { this.testsFailed = testsFailed; return this; }
        public BuildBuilder testsSkipped(Integer testsSkipped) { this.testsSkipped = testsSkipped; return this; }

        public Build build() {
            return new Build(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, sourceCodeId, digitalProductId, status, buildNumber, version,
                    commitHash, branch, artifactUrl, pipelineUrl, startedAt, completedAt, duration,
                    triggeredBy, testsPassed, testsFailed, testsSkipped);
        }
    }
}
