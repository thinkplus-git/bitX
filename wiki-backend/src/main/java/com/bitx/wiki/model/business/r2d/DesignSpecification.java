package com.bitx.wiki.model.business.r2d;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.DesignSpecStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Design Specification - Technical design documents.
 * Describes how requirements will be implemented technically.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("DesignSpecification")
public class DesignSpecification extends WorkspaceScopedEntity {

    @Property("requirementId")
    private String requirementId;

    @Property("digitalProductId")
    private String digitalProductId;

    @Property("status")
    private DesignSpecStatus status;

    @Property("version")
    private String version;

    @Property("type")
    private String type;

    @Property("architect")
    private String architect;

    @Property("reviewedBy")
    private String reviewedBy;

    @Property("reviewedAt")
    private LocalDateTime reviewedAt;

    @Property("documentUrl")
    private String documentUrl;

    @Property("diagramUrl")
    private String diagramUrl;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "IMPLEMENTED_BY", direction = Relationship.Direction.OUTGOING)
    private Set<SourceCode> sourceCodes = new HashSet<>();

    public DesignSpecification() {
        super();
    }

    public DesignSpecification(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                               String workspaceId, String name, String description, String createdBy, String updatedBy,
                               String requirementId, String digitalProductId, DesignSpecStatus status, String version,
                               String type, String architect, String reviewedBy, LocalDateTime reviewedAt,
                               String documentUrl, String diagramUrl) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.requirementId = requirementId;
        this.digitalProductId = digitalProductId;
        this.status = status;
        this.version = version;
        this.type = type;
        this.architect = architect;
        this.reviewedBy = reviewedBy;
        this.reviewedAt = reviewedAt;
        this.documentUrl = documentUrl;
        this.diagramUrl = diagramUrl;
    }

    // Getters and Setters
    public String getRequirementId() { return requirementId; }
    public void setRequirementId(String requirementId) { this.requirementId = requirementId; }

    public String getDigitalProductId() { return digitalProductId; }
    public void setDigitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; }

    public DesignSpecStatus getStatus() { return status; }
    public void setStatus(DesignSpecStatus status) { this.status = status; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getArchitect() { return architect; }
    public void setArchitect(String architect) { this.architect = architect; }

    public String getReviewedBy() { return reviewedBy; }
    public void setReviewedBy(String reviewedBy) { this.reviewedBy = reviewedBy; }

    public LocalDateTime getReviewedAt() { return reviewedAt; }
    public void setReviewedAt(LocalDateTime reviewedAt) { this.reviewedAt = reviewedAt; }

    public String getDocumentUrl() { return documentUrl; }
    public void setDocumentUrl(String documentUrl) { this.documentUrl = documentUrl; }

    public String getDiagramUrl() { return diagramUrl; }
    public void setDiagramUrl(String diagramUrl) { this.diagramUrl = diagramUrl; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<SourceCode> getSourceCodes() { return sourceCodes; }
    public void setSourceCodes(Set<SourceCode> sourceCodes) { this.sourceCodes = sourceCodes; }

    // Builder
    public static DesignSpecificationBuilder builder() { return new DesignSpecificationBuilder(); }

    public static class DesignSpecificationBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String requirementId;
        private String digitalProductId;
        private DesignSpecStatus status = DesignSpecStatus.DRAFT;
        private String version = "1.0";
        private String type = "Technical";
        private String architect;
        private String reviewedBy;
        private LocalDateTime reviewedAt;
        private String documentUrl;
        private String diagramUrl;

        public DesignSpecificationBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public DesignSpecificationBuilder id(String id) { this.id = id; return this; }
        public DesignSpecificationBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public DesignSpecificationBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public DesignSpecificationBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public DesignSpecificationBuilder name(String name) { this.name = name; return this; }
        public DesignSpecificationBuilder description(String description) { this.description = description; return this; }
        public DesignSpecificationBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public DesignSpecificationBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public DesignSpecificationBuilder requirementId(String requirementId) { this.requirementId = requirementId; return this; }
        public DesignSpecificationBuilder digitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; return this; }
        public DesignSpecificationBuilder status(DesignSpecStatus status) { this.status = status; return this; }
        public DesignSpecificationBuilder version(String version) { this.version = version; return this; }
        public DesignSpecificationBuilder type(String type) { this.type = type; return this; }
        public DesignSpecificationBuilder architect(String architect) { this.architect = architect; return this; }
        public DesignSpecificationBuilder reviewedBy(String reviewedBy) { this.reviewedBy = reviewedBy; return this; }
        public DesignSpecificationBuilder reviewedAt(LocalDateTime reviewedAt) { this.reviewedAt = reviewedAt; return this; }
        public DesignSpecificationBuilder documentUrl(String documentUrl) { this.documentUrl = documentUrl; return this; }
        public DesignSpecificationBuilder diagramUrl(String diagramUrl) { this.diagramUrl = diagramUrl; return this; }

        public DesignSpecification build() {
            return new DesignSpecification(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, requirementId, digitalProductId, status, version, type, architect,
                    reviewedBy, reviewedAt, documentUrl, diagramUrl);
        }
    }
}
