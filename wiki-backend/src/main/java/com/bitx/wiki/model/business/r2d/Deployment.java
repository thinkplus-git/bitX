package com.bitx.wiki.model.business.r2d;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.DeploymentStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Deployment - Deployment records and activities.
 * Represents the deployment of a release to a specific environment.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("Deployment")
public class Deployment extends WorkspaceScopedEntity {

    @Property("releaseId")
    private String releaseId;

    @Property("environmentId")
    private String environmentId;

    @Property("digitalProductId")
    private String digitalProductId;

    @Property("status")
    private DeploymentStatus status;

    @Property("version")
    private String version;

    @Property("deploymentType")
    private String deploymentType;

    @Property("strategy")
    private String strategy;

    @Property("scheduledAt")
    private LocalDateTime scheduledAt;

    @Property("startedAt")
    private LocalDateTime startedAt;

    @Property("completedAt")
    private LocalDateTime completedAt;

    @Property("duration")
    private Long duration;

    @Property("deployedBy")
    private String deployedBy;

    @Property("approvedBy")
    private String approvedBy;

    @Property("rollbackVersion")
    private String rollbackVersion;

    @Property("pipelineUrl")
    private String pipelineUrl;

    @Property("healthCheckUrl")
    private String healthCheckUrl;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public Deployment() {
        super();
    }

    public Deployment(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                      String workspaceId, String name, String description, String createdBy, String updatedBy,
                      String releaseId, String environmentId, String digitalProductId, DeploymentStatus status,
                      String version, String deploymentType, String strategy, LocalDateTime scheduledAt,
                      LocalDateTime startedAt, LocalDateTime completedAt, Long duration, String deployedBy,
                      String approvedBy, String rollbackVersion, String pipelineUrl, String healthCheckUrl) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.releaseId = releaseId;
        this.environmentId = environmentId;
        this.digitalProductId = digitalProductId;
        this.status = status;
        this.version = version;
        this.deploymentType = deploymentType;
        this.strategy = strategy;
        this.scheduledAt = scheduledAt;
        this.startedAt = startedAt;
        this.completedAt = completedAt;
        this.duration = duration;
        this.deployedBy = deployedBy;
        this.approvedBy = approvedBy;
        this.rollbackVersion = rollbackVersion;
        this.pipelineUrl = pipelineUrl;
        this.healthCheckUrl = healthCheckUrl;
    }

    // Getters and Setters
    public String getReleaseId() { return releaseId; }
    public void setReleaseId(String releaseId) { this.releaseId = releaseId; }

    public String getEnvironmentId() { return environmentId; }
    public void setEnvironmentId(String environmentId) { this.environmentId = environmentId; }

    public String getDigitalProductId() { return digitalProductId; }
    public void setDigitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; }

    public DeploymentStatus getStatus() { return status; }
    public void setStatus(DeploymentStatus status) { this.status = status; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getDeploymentType() { return deploymentType; }
    public void setDeploymentType(String deploymentType) { this.deploymentType = deploymentType; }

    public String getStrategy() { return strategy; }
    public void setStrategy(String strategy) { this.strategy = strategy; }

    public LocalDateTime getScheduledAt() { return scheduledAt; }
    public void setScheduledAt(LocalDateTime scheduledAt) { this.scheduledAt = scheduledAt; }

    public LocalDateTime getStartedAt() { return startedAt; }
    public void setStartedAt(LocalDateTime startedAt) { this.startedAt = startedAt; }

    public LocalDateTime getCompletedAt() { return completedAt; }
    public void setCompletedAt(LocalDateTime completedAt) { this.completedAt = completedAt; }

    public Long getDuration() { return duration; }
    public void setDuration(Long duration) { this.duration = duration; }

    public String getDeployedBy() { return deployedBy; }
    public void setDeployedBy(String deployedBy) { this.deployedBy = deployedBy; }

    public String getApprovedBy() { return approvedBy; }
    public void setApprovedBy(String approvedBy) { this.approvedBy = approvedBy; }

    public String getRollbackVersion() { return rollbackVersion; }
    public void setRollbackVersion(String rollbackVersion) { this.rollbackVersion = rollbackVersion; }

    public String getPipelineUrl() { return pipelineUrl; }
    public void setPipelineUrl(String pipelineUrl) { this.pipelineUrl = pipelineUrl; }

    public String getHealthCheckUrl() { return healthCheckUrl; }
    public void setHealthCheckUrl(String healthCheckUrl) { this.healthCheckUrl = healthCheckUrl; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static DeploymentBuilder builder() { return new DeploymentBuilder(); }

    public static class DeploymentBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String releaseId;
        private String environmentId;
        private String digitalProductId;
        private DeploymentStatus status = DeploymentStatus.PENDING;
        private String version;
        private String deploymentType = "Standard";
        private String strategy = "RollingUpdate";
        private LocalDateTime scheduledAt;
        private LocalDateTime startedAt;
        private LocalDateTime completedAt;
        private Long duration;
        private String deployedBy;
        private String approvedBy;
        private String rollbackVersion;
        private String pipelineUrl;
        private String healthCheckUrl;

        public DeploymentBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public DeploymentBuilder id(String id) { this.id = id; return this; }
        public DeploymentBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public DeploymentBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public DeploymentBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public DeploymentBuilder name(String name) { this.name = name; return this; }
        public DeploymentBuilder description(String description) { this.description = description; return this; }
        public DeploymentBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public DeploymentBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public DeploymentBuilder releaseId(String releaseId) { this.releaseId = releaseId; return this; }
        public DeploymentBuilder environmentId(String environmentId) { this.environmentId = environmentId; return this; }
        public DeploymentBuilder digitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; return this; }
        public DeploymentBuilder status(DeploymentStatus status) { this.status = status; return this; }
        public DeploymentBuilder version(String version) { this.version = version; return this; }
        public DeploymentBuilder deploymentType(String deploymentType) { this.deploymentType = deploymentType; return this; }
        public DeploymentBuilder strategy(String strategy) { this.strategy = strategy; return this; }
        public DeploymentBuilder scheduledAt(LocalDateTime scheduledAt) { this.scheduledAt = scheduledAt; return this; }
        public DeploymentBuilder startedAt(LocalDateTime startedAt) { this.startedAt = startedAt; return this; }
        public DeploymentBuilder completedAt(LocalDateTime completedAt) { this.completedAt = completedAt; return this; }
        public DeploymentBuilder duration(Long duration) { this.duration = duration; return this; }
        public DeploymentBuilder deployedBy(String deployedBy) { this.deployedBy = deployedBy; return this; }
        public DeploymentBuilder approvedBy(String approvedBy) { this.approvedBy = approvedBy; return this; }
        public DeploymentBuilder rollbackVersion(String rollbackVersion) { this.rollbackVersion = rollbackVersion; return this; }
        public DeploymentBuilder pipelineUrl(String pipelineUrl) { this.pipelineUrl = pipelineUrl; return this; }
        public DeploymentBuilder healthCheckUrl(String healthCheckUrl) { this.healthCheckUrl = healthCheckUrl; return this; }

        public Deployment build() {
            return new Deployment(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, releaseId, environmentId, digitalProductId, status, version,
                    deploymentType, strategy, scheduledAt, startedAt, completedAt, duration, deployedBy,
                    approvedBy, rollbackVersion, pipelineUrl, healthCheckUrl);
        }
    }
}
