package com.bitx.wiki.model.business.d2c;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.ConfigurationItemStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Configuration Item - CMDB item.
 * Represents any component that needs to be managed for IT service delivery.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("ConfigurationItem")
public class ConfigurationItem extends WorkspaceScopedEntity {

    @Property("ciNumber")
    private String ciNumber;

    @Property("status")
    private ConfigurationItemStatus status;

    @Property("ciType")
    private String ciType;

    @Property("ciClass")
    private String ciClass;

    @Property("category")
    private String category;

    @Property("manufacturer")
    private String manufacturer;

    @Property("model")
    private String model;

    @Property("version")
    private String version;

    @Property("serialNumber")
    private String serialNumber;

    @Property("assetTag")
    private String assetTag;

    @Property("location")
    private String location;

    @Property("environment")
    private String environment;

    @Property("owner")
    private String owner;

    @Property("supportGroup")
    private String supportGroup;

    @Property("criticality")
    private String criticality;

    @Property("installedAt")
    private LocalDateTime installedAt;

    @Property("lastAuditedAt")
    private LocalDateTime lastAuditedAt;

    @Property("warrantyExpiry")
    private LocalDateTime warrantyExpiry;

    @Property("endOfLife")
    private LocalDateTime endOfLife;

    @Property("parentCiId")
    private String parentCiId;

    @Property("serviceInstanceId")
    private String serviceInstanceId;

    @Property("ipAddress")
    private String ipAddress;

    @Property("fqdn")
    private String fqdn;

    @Property("operatingSystem")
    private String operatingSystem;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public ConfigurationItem() {
        super();
    }

    public ConfigurationItem(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                             String workspaceId, String name, String description, String createdBy, String updatedBy,
                             String ciNumber, ConfigurationItemStatus status, String ciType, String ciClass,
                             String category, String manufacturer, String model, String version, String serialNumber,
                             String assetTag, String location, String environment, String owner, String supportGroup,
                             String criticality, LocalDateTime installedAt, LocalDateTime lastAuditedAt,
                             LocalDateTime warrantyExpiry, LocalDateTime endOfLife, String parentCiId,
                             String serviceInstanceId, String ipAddress, String fqdn, String operatingSystem) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.ciNumber = ciNumber;
        this.status = status;
        this.ciType = ciType;
        this.ciClass = ciClass;
        this.category = category;
        this.manufacturer = manufacturer;
        this.model = model;
        this.version = version;
        this.serialNumber = serialNumber;
        this.assetTag = assetTag;
        this.location = location;
        this.environment = environment;
        this.owner = owner;
        this.supportGroup = supportGroup;
        this.criticality = criticality;
        this.installedAt = installedAt;
        this.lastAuditedAt = lastAuditedAt;
        this.warrantyExpiry = warrantyExpiry;
        this.endOfLife = endOfLife;
        this.parentCiId = parentCiId;
        this.serviceInstanceId = serviceInstanceId;
        this.ipAddress = ipAddress;
        this.fqdn = fqdn;
        this.operatingSystem = operatingSystem;
    }

    // Getters and Setters
    public String getCiNumber() { return ciNumber; }
    public void setCiNumber(String ciNumber) { this.ciNumber = ciNumber; }

    public ConfigurationItemStatus getStatus() { return status; }
    public void setStatus(ConfigurationItemStatus status) { this.status = status; }

    public String getCiType() { return ciType; }
    public void setCiType(String ciType) { this.ciType = ciType; }

    public String getCiClass() { return ciClass; }
    public void setCiClass(String ciClass) { this.ciClass = ciClass; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getManufacturer() { return manufacturer; }
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; }

    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getSerialNumber() { return serialNumber; }
    public void setSerialNumber(String serialNumber) { this.serialNumber = serialNumber; }

    public String getAssetTag() { return assetTag; }
    public void setAssetTag(String assetTag) { this.assetTag = assetTag; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getEnvironment() { return environment; }
    public void setEnvironment(String environment) { this.environment = environment; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public String getSupportGroup() { return supportGroup; }
    public void setSupportGroup(String supportGroup) { this.supportGroup = supportGroup; }

    public String getCriticality() { return criticality; }
    public void setCriticality(String criticality) { this.criticality = criticality; }

    public LocalDateTime getInstalledAt() { return installedAt; }
    public void setInstalledAt(LocalDateTime installedAt) { this.installedAt = installedAt; }

    public LocalDateTime getLastAuditedAt() { return lastAuditedAt; }
    public void setLastAuditedAt(LocalDateTime lastAuditedAt) { this.lastAuditedAt = lastAuditedAt; }

    public LocalDateTime getWarrantyExpiry() { return warrantyExpiry; }
    public void setWarrantyExpiry(LocalDateTime warrantyExpiry) { this.warrantyExpiry = warrantyExpiry; }

    public LocalDateTime getEndOfLife() { return endOfLife; }
    public void setEndOfLife(LocalDateTime endOfLife) { this.endOfLife = endOfLife; }

    public String getParentCiId() { return parentCiId; }
    public void setParentCiId(String parentCiId) { this.parentCiId = parentCiId; }

    public String getServiceInstanceId() { return serviceInstanceId; }
    public void setServiceInstanceId(String serviceInstanceId) { this.serviceInstanceId = serviceInstanceId; }

    public String getIpAddress() { return ipAddress; }
    public void setIpAddress(String ipAddress) { this.ipAddress = ipAddress; }

    public String getFqdn() { return fqdn; }
    public void setFqdn(String fqdn) { this.fqdn = fqdn; }

    public String getOperatingSystem() { return operatingSystem; }
    public void setOperatingSystem(String operatingSystem) { this.operatingSystem = operatingSystem; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static ConfigurationItemBuilder builder() { return new ConfigurationItemBuilder(); }

    public static class ConfigurationItemBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String ciNumber;
        private ConfigurationItemStatus status = ConfigurationItemStatus.PLANNED;
        private String ciType = "Hardware";
        private String ciClass;
        private String category;
        private String manufacturer;
        private String model;
        private String version;
        private String serialNumber;
        private String assetTag;
        private String location;
        private String environment = "Production";
        private String owner;
        private String supportGroup;
        private String criticality = "Medium";
        private LocalDateTime installedAt;
        private LocalDateTime lastAuditedAt;
        private LocalDateTime warrantyExpiry;
        private LocalDateTime endOfLife;
        private String parentCiId;
        private String serviceInstanceId;
        private String ipAddress;
        private String fqdn;
        private String operatingSystem;

        public ConfigurationItemBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public ConfigurationItemBuilder id(String id) { this.id = id; return this; }
        public ConfigurationItemBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ConfigurationItemBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public ConfigurationItemBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public ConfigurationItemBuilder name(String name) { this.name = name; return this; }
        public ConfigurationItemBuilder description(String description) { this.description = description; return this; }
        public ConfigurationItemBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public ConfigurationItemBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public ConfigurationItemBuilder ciNumber(String ciNumber) { this.ciNumber = ciNumber; return this; }
        public ConfigurationItemBuilder status(ConfigurationItemStatus status) { this.status = status; return this; }
        public ConfigurationItemBuilder ciType(String ciType) { this.ciType = ciType; return this; }
        public ConfigurationItemBuilder ciClass(String ciClass) { this.ciClass = ciClass; return this; }
        public ConfigurationItemBuilder category(String category) { this.category = category; return this; }
        public ConfigurationItemBuilder manufacturer(String manufacturer) { this.manufacturer = manufacturer; return this; }
        public ConfigurationItemBuilder model(String model) { this.model = model; return this; }
        public ConfigurationItemBuilder version(String version) { this.version = version; return this; }
        public ConfigurationItemBuilder serialNumber(String serialNumber) { this.serialNumber = serialNumber; return this; }
        public ConfigurationItemBuilder assetTag(String assetTag) { this.assetTag = assetTag; return this; }
        public ConfigurationItemBuilder location(String location) { this.location = location; return this; }
        public ConfigurationItemBuilder environment(String environment) { this.environment = environment; return this; }
        public ConfigurationItemBuilder owner(String owner) { this.owner = owner; return this; }
        public ConfigurationItemBuilder supportGroup(String supportGroup) { this.supportGroup = supportGroup; return this; }
        public ConfigurationItemBuilder criticality(String criticality) { this.criticality = criticality; return this; }
        public ConfigurationItemBuilder installedAt(LocalDateTime installedAt) { this.installedAt = installedAt; return this; }
        public ConfigurationItemBuilder lastAuditedAt(LocalDateTime lastAuditedAt) { this.lastAuditedAt = lastAuditedAt; return this; }
        public ConfigurationItemBuilder warrantyExpiry(LocalDateTime warrantyExpiry) { this.warrantyExpiry = warrantyExpiry; return this; }
        public ConfigurationItemBuilder endOfLife(LocalDateTime endOfLife) { this.endOfLife = endOfLife; return this; }
        public ConfigurationItemBuilder parentCiId(String parentCiId) { this.parentCiId = parentCiId; return this; }
        public ConfigurationItemBuilder serviceInstanceId(String serviceInstanceId) { this.serviceInstanceId = serviceInstanceId; return this; }
        public ConfigurationItemBuilder ipAddress(String ipAddress) { this.ipAddress = ipAddress; return this; }
        public ConfigurationItemBuilder fqdn(String fqdn) { this.fqdn = fqdn; return this; }
        public ConfigurationItemBuilder operatingSystem(String operatingSystem) { this.operatingSystem = operatingSystem; return this; }

        public ConfigurationItem build() {
            return new ConfigurationItem(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, ciNumber, status, ciType, ciClass, category, manufacturer, model,
                    version, serialNumber, assetTag, location, environment, owner, supportGroup, criticality,
                    installedAt, lastAuditedAt, warrantyExpiry, endOfLife, parentCiId, serviceInstanceId,
                    ipAddress, fqdn, operatingSystem);
        }
    }
}
