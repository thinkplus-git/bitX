package com.bitx.wiki.model.business.r2d;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.ServiceReleaseStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Service Release - Production release of a service.
 * Represents a service version that is released to production.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("ServiceRelease")
public class ServiceRelease extends WorkspaceScopedEntity {

    @Property("logicalServiceId")
    private String logicalServiceId;

    @Property("releaseId")
    private String releaseId;

    @Property("digitalProductId")
    private String digitalProductId;

    @Property("status")
    private ServiceReleaseStatus status;

    @Property("version")
    private String version;

    @Property("releaseNotes")
    private String releaseNotes;

    @Property("effectiveDate")
    private LocalDateTime effectiveDate;

    @Property("expirationDate")
    private LocalDateTime expirationDate;

    @Property("approvedBy")
    private String approvedBy;

    @Property("approvedAt")
    private LocalDateTime approvedAt;

    @Property("serviceLevel")
    private String serviceLevel;

    @Property("supportContact")
    private String supportContact;

    @Property("documentationUrl")
    private String documentationUrl;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public ServiceRelease() {
        super();
    }

    public ServiceRelease(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                          String workspaceId, String name, String description, String createdBy, String updatedBy,
                          String logicalServiceId, String releaseId, String digitalProductId,
                          ServiceReleaseStatus status, String version, String releaseNotes,
                          LocalDateTime effectiveDate, LocalDateTime expirationDate, String approvedBy,
                          LocalDateTime approvedAt, String serviceLevel, String supportContact, String documentationUrl) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.logicalServiceId = logicalServiceId;
        this.releaseId = releaseId;
        this.digitalProductId = digitalProductId;
        this.status = status;
        this.version = version;
        this.releaseNotes = releaseNotes;
        this.effectiveDate = effectiveDate;
        this.expirationDate = expirationDate;
        this.approvedBy = approvedBy;
        this.approvedAt = approvedAt;
        this.serviceLevel = serviceLevel;
        this.supportContact = supportContact;
        this.documentationUrl = documentationUrl;
    }

    // Getters and Setters
    public String getLogicalServiceId() { return logicalServiceId; }
    public void setLogicalServiceId(String logicalServiceId) { this.logicalServiceId = logicalServiceId; }

    public String getReleaseId() { return releaseId; }
    public void setReleaseId(String releaseId) { this.releaseId = releaseId; }

    public String getDigitalProductId() { return digitalProductId; }
    public void setDigitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; }

    public ServiceReleaseStatus getStatus() { return status; }
    public void setStatus(ServiceReleaseStatus status) { this.status = status; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getReleaseNotes() { return releaseNotes; }
    public void setReleaseNotes(String releaseNotes) { this.releaseNotes = releaseNotes; }

    public LocalDateTime getEffectiveDate() { return effectiveDate; }
    public void setEffectiveDate(LocalDateTime effectiveDate) { this.effectiveDate = effectiveDate; }

    public LocalDateTime getExpirationDate() { return expirationDate; }
    public void setExpirationDate(LocalDateTime expirationDate) { this.expirationDate = expirationDate; }

    public String getApprovedBy() { return approvedBy; }
    public void setApprovedBy(String approvedBy) { this.approvedBy = approvedBy; }

    public LocalDateTime getApprovedAt() { return approvedAt; }
    public void setApprovedAt(LocalDateTime approvedAt) { this.approvedAt = approvedAt; }

    public String getServiceLevel() { return serviceLevel; }
    public void setServiceLevel(String serviceLevel) { this.serviceLevel = serviceLevel; }

    public String getSupportContact() { return supportContact; }
    public void setSupportContact(String supportContact) { this.supportContact = supportContact; }

    public String getDocumentationUrl() { return documentationUrl; }
    public void setDocumentationUrl(String documentationUrl) { this.documentationUrl = documentationUrl; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static ServiceReleaseBuilder builder() { return new ServiceReleaseBuilder(); }

    public static class ServiceReleaseBuilder {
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
        private String releaseId;
        private String digitalProductId;
        private ServiceReleaseStatus status = ServiceReleaseStatus.DRAFT;
        private String version;
        private String releaseNotes;
        private LocalDateTime effectiveDate;
        private LocalDateTime expirationDate;
        private String approvedBy;
        private LocalDateTime approvedAt;
        private String serviceLevel = "Standard";
        private String supportContact;
        private String documentationUrl;

        public ServiceReleaseBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public ServiceReleaseBuilder id(String id) { this.id = id; return this; }
        public ServiceReleaseBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ServiceReleaseBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public ServiceReleaseBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public ServiceReleaseBuilder name(String name) { this.name = name; return this; }
        public ServiceReleaseBuilder description(String description) { this.description = description; return this; }
        public ServiceReleaseBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public ServiceReleaseBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public ServiceReleaseBuilder logicalServiceId(String logicalServiceId) { this.logicalServiceId = logicalServiceId; return this; }
        public ServiceReleaseBuilder releaseId(String releaseId) { this.releaseId = releaseId; return this; }
        public ServiceReleaseBuilder digitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; return this; }
        public ServiceReleaseBuilder status(ServiceReleaseStatus status) { this.status = status; return this; }
        public ServiceReleaseBuilder version(String version) { this.version = version; return this; }
        public ServiceReleaseBuilder releaseNotes(String releaseNotes) { this.releaseNotes = releaseNotes; return this; }
        public ServiceReleaseBuilder effectiveDate(LocalDateTime effectiveDate) { this.effectiveDate = effectiveDate; return this; }
        public ServiceReleaseBuilder expirationDate(LocalDateTime expirationDate) { this.expirationDate = expirationDate; return this; }
        public ServiceReleaseBuilder approvedBy(String approvedBy) { this.approvedBy = approvedBy; return this; }
        public ServiceReleaseBuilder approvedAt(LocalDateTime approvedAt) { this.approvedAt = approvedAt; return this; }
        public ServiceReleaseBuilder serviceLevel(String serviceLevel) { this.serviceLevel = serviceLevel; return this; }
        public ServiceReleaseBuilder supportContact(String supportContact) { this.supportContact = supportContact; return this; }
        public ServiceReleaseBuilder documentationUrl(String documentationUrl) { this.documentationUrl = documentationUrl; return this; }

        public ServiceRelease build() {
            return new ServiceRelease(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, logicalServiceId, releaseId, digitalProductId, status, version,
                    releaseNotes, effectiveDate, expirationDate, approvedBy, approvedAt, serviceLevel,
                    supportContact, documentationUrl);
        }
    }
}
