package com.bitx.wiki.model.business.r2d;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.ReleaseStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Release - Release packages and bundles.
 * Represents versioned software packages ready for deployment.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("Release")
public class Release extends WorkspaceScopedEntity {

    @Property("digitalProductId")
    private String digitalProductId;

    @Property("status")
    private ReleaseStatus status;

    @Property("version")
    private String version;

    @Property("releaseType")
    private String releaseType;

    @Property("releaseNotes")
    private String releaseNotes;

    @Property("plannedDate")
    private LocalDateTime plannedDate;

    @Property("actualDate")
    private LocalDateTime actualDate;

    @Property("approvedBy")
    private String approvedBy;

    @Property("approvedAt")
    private LocalDateTime approvedAt;

    @Property("artifactUrl")
    private String artifactUrl;

    @Property("checksum")
    private String checksum;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Property("buildIds")
    private Set<String> buildIds = new HashSet<>();

    @Relationship(type = "DEPLOYED_TO", direction = Relationship.Direction.OUTGOING)
    private Set<Deployment> deployments = new HashSet<>();

    public Release() {
        super();
    }

    public Release(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                   String workspaceId, String name, String description, String createdBy, String updatedBy,
                   String digitalProductId, ReleaseStatus status, String version, String releaseType,
                   String releaseNotes, LocalDateTime plannedDate, LocalDateTime actualDate,
                   String approvedBy, LocalDateTime approvedAt, String artifactUrl, String checksum) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.digitalProductId = digitalProductId;
        this.status = status;
        this.version = version;
        this.releaseType = releaseType;
        this.releaseNotes = releaseNotes;
        this.plannedDate = plannedDate;
        this.actualDate = actualDate;
        this.approvedBy = approvedBy;
        this.approvedAt = approvedAt;
        this.artifactUrl = artifactUrl;
        this.checksum = checksum;
    }

    // Getters and Setters
    public String getDigitalProductId() { return digitalProductId; }
    public void setDigitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; }

    public ReleaseStatus getStatus() { return status; }
    public void setStatus(ReleaseStatus status) { this.status = status; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getReleaseType() { return releaseType; }
    public void setReleaseType(String releaseType) { this.releaseType = releaseType; }

    public String getReleaseNotes() { return releaseNotes; }
    public void setReleaseNotes(String releaseNotes) { this.releaseNotes = releaseNotes; }

    public LocalDateTime getPlannedDate() { return plannedDate; }
    public void setPlannedDate(LocalDateTime plannedDate) { this.plannedDate = plannedDate; }

    public LocalDateTime getActualDate() { return actualDate; }
    public void setActualDate(LocalDateTime actualDate) { this.actualDate = actualDate; }

    public String getApprovedBy() { return approvedBy; }
    public void setApprovedBy(String approvedBy) { this.approvedBy = approvedBy; }

    public LocalDateTime getApprovedAt() { return approvedAt; }
    public void setApprovedAt(LocalDateTime approvedAt) { this.approvedAt = approvedAt; }

    public String getArtifactUrl() { return artifactUrl; }
    public void setArtifactUrl(String artifactUrl) { this.artifactUrl = artifactUrl; }

    public String getChecksum() { return checksum; }
    public void setChecksum(String checksum) { this.checksum = checksum; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<String> getBuildIds() { return buildIds; }
    public void setBuildIds(Set<String> buildIds) { this.buildIds = buildIds; }

    public Set<Deployment> getDeployments() { return deployments; }
    public void setDeployments(Set<Deployment> deployments) { this.deployments = deployments; }

    // Builder
    public static ReleaseBuilder builder() { return new ReleaseBuilder(); }

    public static class ReleaseBuilder {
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
        private ReleaseStatus status = ReleaseStatus.DRAFT;
        private String version;
        private String releaseType = "Standard";
        private String releaseNotes;
        private LocalDateTime plannedDate;
        private LocalDateTime actualDate;
        private String approvedBy;
        private LocalDateTime approvedAt;
        private String artifactUrl;
        private String checksum;

        public ReleaseBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public ReleaseBuilder id(String id) { this.id = id; return this; }
        public ReleaseBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ReleaseBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public ReleaseBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public ReleaseBuilder name(String name) { this.name = name; return this; }
        public ReleaseBuilder description(String description) { this.description = description; return this; }
        public ReleaseBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public ReleaseBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public ReleaseBuilder digitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; return this; }
        public ReleaseBuilder status(ReleaseStatus status) { this.status = status; return this; }
        public ReleaseBuilder version(String version) { this.version = version; return this; }
        public ReleaseBuilder releaseType(String releaseType) { this.releaseType = releaseType; return this; }
        public ReleaseBuilder releaseNotes(String releaseNotes) { this.releaseNotes = releaseNotes; return this; }
        public ReleaseBuilder plannedDate(LocalDateTime plannedDate) { this.plannedDate = plannedDate; return this; }
        public ReleaseBuilder actualDate(LocalDateTime actualDate) { this.actualDate = actualDate; return this; }
        public ReleaseBuilder approvedBy(String approvedBy) { this.approvedBy = approvedBy; return this; }
        public ReleaseBuilder approvedAt(LocalDateTime approvedAt) { this.approvedAt = approvedAt; return this; }
        public ReleaseBuilder artifactUrl(String artifactUrl) { this.artifactUrl = artifactUrl; return this; }
        public ReleaseBuilder checksum(String checksum) { this.checksum = checksum; return this; }

        public Release build() {
            return new Release(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, digitalProductId, status, version, releaseType, releaseNotes,
                    plannedDate, actualDate, approvedBy, approvedAt, artifactUrl, checksum);
        }
    }
}
