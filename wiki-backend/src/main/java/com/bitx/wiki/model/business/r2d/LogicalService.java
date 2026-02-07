package com.bitx.wiki.model.business.r2d;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.LogicalServiceStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Logical Service - Deployed service definition.
 * Represents a logical grouping of service functionality.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("LogicalService")
public class LogicalService extends WorkspaceScopedEntity {

    @Property("digitalProductId")
    private String digitalProductId;

    @Property("conceptualServiceId")
    private String conceptualServiceId;

    @Property("status")
    private LogicalServiceStatus status;

    @Property("version")
    private String version;

    @Property("serviceType")
    private String serviceType;

    @Property("owner")
    private String owner;

    @Property("supportTeam")
    private String supportTeam;

    @Property("slaLevel")
    private String slaLevel;

    @Property("availability")
    private Double availability;

    @Property("documentationUrl")
    private String documentationUrl;

    @Property("apiSpecUrl")
    private String apiSpecUrl;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "HAS_INSTANCE", direction = Relationship.Direction.OUTGOING)
    private Set<ServiceInstance> instances = new HashSet<>();

    @Relationship(type = "HAS_RELEASE", direction = Relationship.Direction.OUTGOING)
    private Set<ServiceRelease> releases = new HashSet<>();

    public LogicalService() {
        super();
    }

    public LogicalService(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                          String workspaceId, String name, String description, String createdBy, String updatedBy,
                          String digitalProductId, String conceptualServiceId, LogicalServiceStatus status,
                          String version, String serviceType, String owner, String supportTeam, String slaLevel,
                          Double availability, String documentationUrl, String apiSpecUrl) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.digitalProductId = digitalProductId;
        this.conceptualServiceId = conceptualServiceId;
        this.status = status;
        this.version = version;
        this.serviceType = serviceType;
        this.owner = owner;
        this.supportTeam = supportTeam;
        this.slaLevel = slaLevel;
        this.availability = availability;
        this.documentationUrl = documentationUrl;
        this.apiSpecUrl = apiSpecUrl;
    }

    // Getters and Setters
    public String getDigitalProductId() { return digitalProductId; }
    public void setDigitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; }

    public String getConceptualServiceId() { return conceptualServiceId; }
    public void setConceptualServiceId(String conceptualServiceId) { this.conceptualServiceId = conceptualServiceId; }

    public LogicalServiceStatus getStatus() { return status; }
    public void setStatus(LogicalServiceStatus status) { this.status = status; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public String getSupportTeam() { return supportTeam; }
    public void setSupportTeam(String supportTeam) { this.supportTeam = supportTeam; }

    public String getSlaLevel() { return slaLevel; }
    public void setSlaLevel(String slaLevel) { this.slaLevel = slaLevel; }

    public Double getAvailability() { return availability; }
    public void setAvailability(Double availability) { this.availability = availability; }

    public String getDocumentationUrl() { return documentationUrl; }
    public void setDocumentationUrl(String documentationUrl) { this.documentationUrl = documentationUrl; }

    public String getApiSpecUrl() { return apiSpecUrl; }
    public void setApiSpecUrl(String apiSpecUrl) { this.apiSpecUrl = apiSpecUrl; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<ServiceInstance> getInstances() { return instances; }
    public void setInstances(Set<ServiceInstance> instances) { this.instances = instances; }

    public Set<ServiceRelease> getReleases() { return releases; }
    public void setReleases(Set<ServiceRelease> releases) { this.releases = releases; }

    // Builder
    public static LogicalServiceBuilder builder() { return new LogicalServiceBuilder(); }

    public static class LogicalServiceBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String digitalProductId;
        private String conceptualServiceId;
        private LogicalServiceStatus status = LogicalServiceStatus.DESIGN;
        private String version = "1.0";
        private String serviceType = "API";
        private String owner;
        private String supportTeam;
        private String slaLevel = "Standard";
        private Double availability = 99.9;
        private String documentationUrl;
        private String apiSpecUrl;

        public LogicalServiceBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public LogicalServiceBuilder id(String id) { this.id = id; return this; }
        public LogicalServiceBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public LogicalServiceBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public LogicalServiceBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public LogicalServiceBuilder name(String name) { this.name = name; return this; }
        public LogicalServiceBuilder description(String description) { this.description = description; return this; }
        public LogicalServiceBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public LogicalServiceBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public LogicalServiceBuilder digitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; return this; }
        public LogicalServiceBuilder conceptualServiceId(String conceptualServiceId) { this.conceptualServiceId = conceptualServiceId; return this; }
        public LogicalServiceBuilder status(LogicalServiceStatus status) { this.status = status; return this; }
        public LogicalServiceBuilder version(String version) { this.version = version; return this; }
        public LogicalServiceBuilder serviceType(String serviceType) { this.serviceType = serviceType; return this; }
        public LogicalServiceBuilder owner(String owner) { this.owner = owner; return this; }
        public LogicalServiceBuilder supportTeam(String supportTeam) { this.supportTeam = supportTeam; return this; }
        public LogicalServiceBuilder slaLevel(String slaLevel) { this.slaLevel = slaLevel; return this; }
        public LogicalServiceBuilder availability(Double availability) { this.availability = availability; return this; }
        public LogicalServiceBuilder documentationUrl(String documentationUrl) { this.documentationUrl = documentationUrl; return this; }
        public LogicalServiceBuilder apiSpecUrl(String apiSpecUrl) { this.apiSpecUrl = apiSpecUrl; return this; }

        public LogicalService build() {
            return new LogicalService(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, digitalProductId, conceptualServiceId, status, version, serviceType,
                    owner, supportTeam, slaLevel, availability, documentationUrl, apiSpecUrl);
        }
    }
}
