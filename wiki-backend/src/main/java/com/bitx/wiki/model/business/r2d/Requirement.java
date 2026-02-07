package com.bitx.wiki.model.business.r2d;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.Priority;
import com.bitx.wiki.model.business.enums.RequirementStatus;
import com.bitx.wiki.model.business.enums.RequirementType;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Requirement - Functional and non-functional requirements.
 * Captures what needs to be built to deliver product functionality.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("Requirement")
public class Requirement extends WorkspaceScopedEntity {

    @Property("digitalProductId")
    private String digitalProductId;

    @Property("status")
    private RequirementStatus status;

    @Property("type")
    private RequirementType type;

    @Property("priority")
    private Priority priority;

    @Property("source")
    private String source;

    @Property("rationale")
    private String rationale;

    @Property("acceptanceCriteria")
    private String acceptanceCriteria;

    @Property("version")
    private String version;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "HAS_REQUIREMENT_ITEM", direction = Relationship.Direction.OUTGOING)
    private Set<RequirementItem> items = new HashSet<>();

    @Relationship(type = "IMPLEMENTED_BY", direction = Relationship.Direction.OUTGOING)
    private Set<DesignSpecification> designSpecs = new HashSet<>();

    public Requirement() {
        super();
    }

    public Requirement(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                       String workspaceId, String name, String description, String createdBy, String updatedBy,
                       String digitalProductId, RequirementStatus status, RequirementType type, Priority priority,
                       String source, String rationale, String acceptanceCriteria, String version) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.digitalProductId = digitalProductId;
        this.status = status;
        this.type = type;
        this.priority = priority;
        this.source = source;
        this.rationale = rationale;
        this.acceptanceCriteria = acceptanceCriteria;
        this.version = version;
    }

    // Getters and Setters
    public String getDigitalProductId() { return digitalProductId; }
    public void setDigitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; }

    public RequirementStatus getStatus() { return status; }
    public void setStatus(RequirementStatus status) { this.status = status; }

    public RequirementType getType() { return type; }
    public void setType(RequirementType type) { this.type = type; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }

    public String getRationale() { return rationale; }
    public void setRationale(String rationale) { this.rationale = rationale; }

    public String getAcceptanceCriteria() { return acceptanceCriteria; }
    public void setAcceptanceCriteria(String acceptanceCriteria) { this.acceptanceCriteria = acceptanceCriteria; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<RequirementItem> getItems() { return items; }
    public void setItems(Set<RequirementItem> items) { this.items = items; }

    public Set<DesignSpecification> getDesignSpecs() { return designSpecs; }
    public void setDesignSpecs(Set<DesignSpecification> designSpecs) { this.designSpecs = designSpecs; }

    // Builder
    public static RequirementBuilder builder() { return new RequirementBuilder(); }

    public static class RequirementBuilder {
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
        private RequirementStatus status = RequirementStatus.DRAFT;
        private RequirementType type = RequirementType.FUNCTIONAL;
        private Priority priority = Priority.MEDIUM;
        private String source;
        private String rationale;
        private String acceptanceCriteria;
        private String version = "1.0";

        public RequirementBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public RequirementBuilder id(String id) { this.id = id; return this; }
        public RequirementBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public RequirementBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public RequirementBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public RequirementBuilder name(String name) { this.name = name; return this; }
        public RequirementBuilder description(String description) { this.description = description; return this; }
        public RequirementBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public RequirementBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public RequirementBuilder digitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; return this; }
        public RequirementBuilder status(RequirementStatus status) { this.status = status; return this; }
        public RequirementBuilder type(RequirementType type) { this.type = type; return this; }
        public RequirementBuilder priority(Priority priority) { this.priority = priority; return this; }
        public RequirementBuilder source(String source) { this.source = source; return this; }
        public RequirementBuilder rationale(String rationale) { this.rationale = rationale; return this; }
        public RequirementBuilder acceptanceCriteria(String acceptanceCriteria) { this.acceptanceCriteria = acceptanceCriteria; return this; }
        public RequirementBuilder version(String version) { this.version = version; return this; }

        public Requirement build() {
            return new Requirement(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, digitalProductId, status, type, priority, source, rationale,
                    acceptanceCriteria, version);
        }
    }
}
