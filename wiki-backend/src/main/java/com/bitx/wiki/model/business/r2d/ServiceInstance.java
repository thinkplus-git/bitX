package com.bitx.wiki.model.business.r2d;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.ServiceInstanceStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Service Instance - Running instance of a service.
 * Represents a deployed and running service instance in an environment.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("ServiceInstance")
public class ServiceInstance extends WorkspaceScopedEntity {

    @Property("logicalServiceId")
    private String logicalServiceId;

    @Property("environmentId")
    private String environmentId;

    @Property("deploymentId")
    private String deploymentId;

    @Property("status")
    private ServiceInstanceStatus status;

    @Property("version")
    private String version;

    @Property("hostname")
    private String hostname;

    @Property("ipAddress")
    private String ipAddress;

    @Property("port")
    private Integer port;

    @Property("healthCheckUrl")
    private String healthCheckUrl;

    @Property("lastHealthCheck")
    private LocalDateTime lastHealthCheck;

    @Property("healthStatus")
    private String healthStatus;

    @Property("cpuUsage")
    private Double cpuUsage;

    @Property("memoryUsage")
    private Double memoryUsage;

    @Property("requestCount")
    private Long requestCount;

    @Property("errorRate")
    private Double errorRate;

    @Property("responseTime")
    private Double responseTime;

    @Property("startedAt")
    private LocalDateTime startedAt;

    @Property("configurationItemId")
    private String configurationItemId;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public ServiceInstance() {
        super();
    }

    public ServiceInstance(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                           String workspaceId, String name, String description, String createdBy, String updatedBy,
                           String logicalServiceId, String environmentId, String deploymentId,
                           ServiceInstanceStatus status, String version, String hostname, String ipAddress,
                           Integer port, String healthCheckUrl, LocalDateTime lastHealthCheck, String healthStatus,
                           Double cpuUsage, Double memoryUsage, Long requestCount, Double errorRate,
                           Double responseTime, LocalDateTime startedAt, String configurationItemId) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.logicalServiceId = logicalServiceId;
        this.environmentId = environmentId;
        this.deploymentId = deploymentId;
        this.status = status;
        this.version = version;
        this.hostname = hostname;
        this.ipAddress = ipAddress;
        this.port = port;
        this.healthCheckUrl = healthCheckUrl;
        this.lastHealthCheck = lastHealthCheck;
        this.healthStatus = healthStatus;
        this.cpuUsage = cpuUsage;
        this.memoryUsage = memoryUsage;
        this.requestCount = requestCount;
        this.errorRate = errorRate;
        this.responseTime = responseTime;
        this.startedAt = startedAt;
        this.configurationItemId = configurationItemId;
    }

    // Getters and Setters
    public String getLogicalServiceId() { return logicalServiceId; }
    public void setLogicalServiceId(String logicalServiceId) { this.logicalServiceId = logicalServiceId; }

    public String getEnvironmentId() { return environmentId; }
    public void setEnvironmentId(String environmentId) { this.environmentId = environmentId; }

    public String getDeploymentId() { return deploymentId; }
    public void setDeploymentId(String deploymentId) { this.deploymentId = deploymentId; }

    public ServiceInstanceStatus getStatus() { return status; }
    public void setStatus(ServiceInstanceStatus status) { this.status = status; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getHostname() { return hostname; }
    public void setHostname(String hostname) { this.hostname = hostname; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public Integer getPort() { return port; }
    public void setPort(Integer port) { this.port = port; }

    public String getHealthCheckUrl() { return healthCheckUrl; }
    public void setHealthCheckUrl(String healthCheckUrl) { this.healthCheckUrl = healthCheckUrl; }

    public LocalDateTime getLastHealthCheck() { return lastHealthCheck; }
    public void setLastHealthCheck(LocalDateTime lastHealthCheck) { this.lastHealthCheck = lastHealthCheck; }

    public String getHealthStatus() { return healthStatus; }
    public void setHealthStatus(String healthStatus) { this.healthStatus = healthStatus; }

    public Double getCpuUsage() { return cpuUsage; }
    public void setCpuUsage(Double cpuUsage) { this.cpuUsage = cpuUsage; }

    public Double getMemoryUsage() { return memoryUsage; }
    public void setMemoryUsage(Double memoryUsage) { this.memoryUsage = memoryUsage; }

    public Long getRequestCount() { return requestCount; }
    public void setRequestCount(Long requestCount) { this.requestCount = requestCount; }

    public Double getErrorRate() { return errorRate; }
    public void setErrorRate(Double errorRate) { this.errorRate = errorRate; }

    public Double getResponseTime() { return responseTime; }
    public void setResponseTime(Double responseTime) { this.responseTime = responseTime; }

    public LocalDateTime getStartedAt() { return startedAt; }
    public void setStartedAt(LocalDateTime startedAt) { this.startedAt = startedAt; }

    public String getConfigurationItemId() { return configurationItemId; }
    public void setConfigurationItemId(String configurationItemId) { this.configurationItemId = configurationItemId; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static ServiceInstanceBuilder builder() { return new ServiceInstanceBuilder(); }

    public static class ServiceInstanceBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String logicalServiceId;
        private String environmentId;
        private String deploymentId;
        private ServiceInstanceStatus status = ServiceInstanceStatus.PROVISIONING;
        private String version;
        private String hostname;
        private String ipAddress;
        private Integer port;
        private String healthCheckUrl;
        private LocalDateTime lastHealthCheck;
        private String healthStatus = "Unknown";
        private Double cpuUsage;
        private Double memoryUsage;
        private Long requestCount = 0L;
        private Double errorRate = 0.0;
        private Double responseTime;
        private LocalDateTime startedAt;
        private String configurationItemId;

        public ServiceInstanceBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public ServiceInstanceBuilder id(String id) { this.id = id; return this; }
        public ServiceInstanceBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ServiceInstanceBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public ServiceInstanceBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public ServiceInstanceBuilder name(String name) { this.name = name; return this; }
        public ServiceInstanceBuilder description(String description) { this.description = description; return this; }
        public ServiceInstanceBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public ServiceInstanceBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public ServiceInstanceBuilder logicalServiceId(String logicalServiceId) { this.logicalServiceId = logicalServiceId; return this; }
        public ServiceInstanceBuilder environmentId(String environmentId) { this.environmentId = environmentId; return this; }
        public ServiceInstanceBuilder deploymentId(String deploymentId) { this.deploymentId = deploymentId; return this; }
        public ServiceInstanceBuilder status(ServiceInstanceStatus status) { this.status = status; return this; }
        public ServiceInstanceBuilder version(String version) { this.version = version; return this; }
        public ServiceInstanceBuilder hostname(String hostname) { this.hostname = hostname; return this; }
        public ServiceInstanceBuilder ipAddress(String ipAddress) { this.ipAddress = ipAddress; return this; }
        public ServiceInstanceBuilder port(Integer port) { this.port = port; return this; }
        public ServiceInstanceBuilder healthCheckUrl(String healthCheckUrl) { this.healthCheckUrl = healthCheckUrl; return this; }
        public ServiceInstanceBuilder lastHealthCheck(LocalDateTime lastHealthCheck) { this.lastHealthCheck = lastHealthCheck; return this; }
        public ServiceInstanceBuilder healthStatus(String healthStatus) { this.healthStatus = healthStatus; return this; }
        public ServiceInstanceBuilder cpuUsage(Double cpuUsage) { this.cpuUsage = cpuUsage; return this; }
        public ServiceInstanceBuilder memoryUsage(Double memoryUsage) { this.memoryUsage = memoryUsage; return this; }
        public ServiceInstanceBuilder requestCount(Long requestCount) { this.requestCount = requestCount; return this; }
        public ServiceInstanceBuilder errorRate(Double errorRate) { this.errorRate = errorRate; return this; }
        public ServiceInstanceBuilder responseTime(Double responseTime) { this.responseTime = responseTime; return this; }
        public ServiceInstanceBuilder startedAt(LocalDateTime startedAt) { this.startedAt = startedAt; return this; }
        public ServiceInstanceBuilder configurationItemId(String configurationItemId) { this.configurationItemId = configurationItemId; return this; }

        public ServiceInstance build() {
            return new ServiceInstance(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, logicalServiceId, environmentId, deploymentId, status, version,
                    hostname, ipAddress, port, healthCheckUrl, lastHealthCheck, healthStatus, cpuUsage,
                    memoryUsage, requestCount, errorRate, responseTime, startedAt, configurationItemId);
        }
    }
}
