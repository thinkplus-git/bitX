package com.bitx.wiki.model.business.r2d;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.EnvironmentStatus;
import com.bitx.wiki.model.business.enums.EnvironmentType;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Environment - Deployment target environments.
 * Represents infrastructure environments where software is deployed.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("Environment")
public class Environment extends WorkspaceScopedEntity {

    @Property("status")
    private EnvironmentStatus status;

    @Property("type")
    private EnvironmentType type;

    @Property("tier")
    private String tier;

    @Property("region")
    private String region;

    @Property("datacenter")
    private String datacenter;

    @Property("cloudProvider")
    private String cloudProvider;

    @Property("kubernetesCluster")
    private String kubernetesCluster;

    @Property("namespace")
    private String namespace;

    @Property("baseUrl")
    private String baseUrl;

    @Property("healthCheckUrl")
    private String healthCheckUrl;

    @Property("owner")
    private String owner;

    @Property("supportTeam")
    private String supportTeam;

    @Property("slaLevel")
    private String slaLevel;

    @Property("maintenanceWindow")
    private String maintenanceWindow;

    @Property("lastDeployedAt")
    private LocalDateTime lastDeployedAt;

    @Property("currentVersion")
    private String currentVersion;

    @Property("configurationData")
    private String configurationData;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "HAS_DEPLOYMENT", direction = Relationship.Direction.INCOMING)
    private Set<Deployment> deployments = new HashSet<>();

    @Relationship(type = "HAS_INSTANCE", direction = Relationship.Direction.OUTGOING)
    private Set<ServiceInstance> serviceInstances = new HashSet<>();

    public Environment() {
        super();
    }

    public Environment(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                       String workspaceId, String name, String description, String createdBy, String updatedBy,
                       EnvironmentStatus status, EnvironmentType type, String tier, String region,
                       String datacenter, String cloudProvider, String kubernetesCluster, String namespace,
                       String baseUrl, String healthCheckUrl, String owner, String supportTeam, String slaLevel,
                       String maintenanceWindow, LocalDateTime lastDeployedAt, String currentVersion,
                       String configurationData) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.status = status;
        this.type = type;
        this.tier = tier;
        this.region = region;
        this.datacenter = datacenter;
        this.cloudProvider = cloudProvider;
        this.kubernetesCluster = kubernetesCluster;
        this.namespace = namespace;
        this.baseUrl = baseUrl;
        this.healthCheckUrl = healthCheckUrl;
        this.owner = owner;
        this.supportTeam = supportTeam;
        this.slaLevel = slaLevel;
        this.maintenanceWindow = maintenanceWindow;
        this.lastDeployedAt = lastDeployedAt;
        this.currentVersion = currentVersion;
        this.configurationData = configurationData;
    }

    // Getters and Setters
    public EnvironmentStatus getStatus() { return status; }
    public void setStatus(EnvironmentStatus status) { this.status = status; }

    public EnvironmentType getType() { return type; }
    public void setType(EnvironmentType type) { this.type = type; }

    public String getTier() { return tier; }
    public void setTier(String tier) { this.tier = tier; }

    public String getRegion() { return region; }
    public void setRegion(String region) { this.region = region; }

    public String getDatacenter() { return datacenter; }
    public void setDatacenter(String datacenter) { this.datacenter = datacenter; }

    public String getCloudProvider() { return cloudProvider; }
    public void setCloudProvider(String cloudProvider) { this.cloudProvider = cloudProvider; }

    public String getKubernetesCluster() { return kubernetesCluster; }
    public void setKubernetesCluster(String kubernetesCluster) { this.kubernetesCluster = kubernetesCluster; }

    public String getNamespace() { return namespace; }
    public void setNamespace(String namespace) { this.namespace = namespace; }

    public String getBaseUrl() { return baseUrl; }
    public void setBaseUrl(String baseUrl) { this.baseUrl = baseUrl; }

    public String getHealthCheckUrl() { return healthCheckUrl; }
    public void setHealthCheckUrl(String healthCheckUrl) { this.healthCheckUrl = healthCheckUrl; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public String getSupportTeam() { return supportTeam; }
    public void setSupportTeam(String supportTeam) { this.supportTeam = supportTeam; }

    public String getSlaLevel() { return slaLevel; }
    public void setSlaLevel(String slaLevel) { this.slaLevel = slaLevel; }

    public String getMaintenanceWindow() { return maintenanceWindow; }
    public void setMaintenanceWindow(String maintenanceWindow) { this.maintenanceWindow = maintenanceWindow; }

    public LocalDateTime getLastDeployedAt() { return lastDeployedAt; }
    public void setLastDeployedAt(LocalDateTime lastDeployedAt) { this.lastDeployedAt = lastDeployedAt; }

    public String getCurrentVersion() { return currentVersion; }
    public void setCurrentVersion(String currentVersion) { this.currentVersion = currentVersion; }

    public String getConfigurationData() { return configurationData; }
    public void setConfigurationData(String configurationData) { this.configurationData = configurationData; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<Deployment> getDeployments() { return deployments; }
    public void setDeployments(Set<Deployment> deployments) { this.deployments = deployments; }

    public Set<ServiceInstance> getServiceInstances() { return serviceInstances; }
    public void setServiceInstances(Set<ServiceInstance> serviceInstances) { this.serviceInstances = serviceInstances; }

    // Builder
    public static EnvironmentBuilder builder() { return new EnvironmentBuilder(); }

    public static class EnvironmentBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private EnvironmentStatus status = EnvironmentStatus.PROVISIONING;
        private EnvironmentType type = EnvironmentType.DEVELOPMENT;
        private String tier = "Standard";
        private String region;
        private String datacenter;
        private String cloudProvider;
        private String kubernetesCluster;
        private String namespace;
        private String baseUrl;
        private String healthCheckUrl;
        private String owner;
        private String supportTeam;
        private String slaLevel = "Standard";
        private String maintenanceWindow;
        private LocalDateTime lastDeployedAt;
        private String currentVersion;
        private String configurationData;

        public EnvironmentBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public EnvironmentBuilder id(String id) { this.id = id; return this; }
        public EnvironmentBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public EnvironmentBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public EnvironmentBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public EnvironmentBuilder name(String name) { this.name = name; return this; }
        public EnvironmentBuilder description(String description) { this.description = description; return this; }
        public EnvironmentBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public EnvironmentBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public EnvironmentBuilder status(EnvironmentStatus status) { this.status = status; return this; }
        public EnvironmentBuilder type(EnvironmentType type) { this.type = type; return this; }
        public EnvironmentBuilder tier(String tier) { this.tier = tier; return this; }
        public EnvironmentBuilder region(String region) { this.region = region; return this; }
        public EnvironmentBuilder datacenter(String datacenter) { this.datacenter = datacenter; return this; }
        public EnvironmentBuilder cloudProvider(String cloudProvider) { this.cloudProvider = cloudProvider; return this; }
        public EnvironmentBuilder kubernetesCluster(String kubernetesCluster) { this.kubernetesCluster = kubernetesCluster; return this; }
        public EnvironmentBuilder namespace(String namespace) { this.namespace = namespace; return this; }
        public EnvironmentBuilder baseUrl(String baseUrl) { this.baseUrl = baseUrl; return this; }
        public EnvironmentBuilder healthCheckUrl(String healthCheckUrl) { this.healthCheckUrl = healthCheckUrl; return this; }
        public EnvironmentBuilder owner(String owner) { this.owner = owner; return this; }
        public EnvironmentBuilder supportTeam(String supportTeam) { this.supportTeam = supportTeam; return this; }
        public EnvironmentBuilder slaLevel(String slaLevel) { this.slaLevel = slaLevel; return this; }
        public EnvironmentBuilder maintenanceWindow(String maintenanceWindow) { this.maintenanceWindow = maintenanceWindow; return this; }
        public EnvironmentBuilder lastDeployedAt(LocalDateTime lastDeployedAt) { this.lastDeployedAt = lastDeployedAt; return this; }
        public EnvironmentBuilder currentVersion(String currentVersion) { this.currentVersion = currentVersion; return this; }
        public EnvironmentBuilder configurationData(String configurationData) { this.configurationData = configurationData; return this; }

        public Environment build() {
            return new Environment(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, status, type, tier, region, datacenter, cloudProvider,
                    kubernetesCluster, namespace, baseUrl, healthCheckUrl, owner, supportTeam, slaLevel,
                    maintenanceWindow, lastDeployedAt, currentVersion, configurationData);
        }
    }
}
