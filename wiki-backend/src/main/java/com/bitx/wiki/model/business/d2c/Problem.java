package com.bitx.wiki.model.business.d2c;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.Priority;
import com.bitx.wiki.model.business.enums.ProblemStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Problem - The underlying cause of one or more incidents.
 * The primary objectives of Problem Management are to prevent Incidents from happening,
 * and to minimize the impact of Incidents that cannot be prevented.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("Problem")
public class Problem extends WorkspaceScopedEntity {

    @Property("title")
    private String title;

    @Property("status")
    private ProblemStatus status;

    @Property("priority")
    private Priority priority;

    @Property("assignee")
    private String assignee;

    @Property("rootCause")
    private String rootCause;

    @Property("workaround")
    private String workaround;

    @Property("affectedService")
    private String affectedService;

    @Property("digitalProductId")
    private String digitalProductId;

    @Property("category")
    private String category;

    @Property("knownErrorId")
    private String knownErrorId;

    @Property("resolvedAt")
    private LocalDateTime resolvedAt;

    @Relationship(type = "FIXED_BY", direction = Relationship.Direction.OUTGOING)
    private Set<Change> fixes = new HashSet<>();

    @Relationship(type = "RELATED_TO", direction = Relationship.Direction.OUTGOING)
    private Set<Problem> relatedProblems = new HashSet<>();

    public Problem() {
        super();
    }

    public Problem(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                   String workspaceId, String name, String description, String createdBy, String updatedBy,
                   String title, ProblemStatus status, Priority priority, String assignee,
                   String rootCause, String workaround, String affectedService, String digitalProductId,
                   String category, String knownErrorId, LocalDateTime resolvedAt) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.title = title;
        this.status = status;
        this.priority = priority;
        this.assignee = assignee;
        this.rootCause = rootCause;
        this.workaround = workaround;
        this.affectedService = affectedService;
        this.digitalProductId = digitalProductId;
        this.category = category;
        this.knownErrorId = knownErrorId;
        this.resolvedAt = resolvedAt;
    }

    // Getters and Setters
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public ProblemStatus getStatus() { return status; }
    public void setStatus(ProblemStatus status) { this.status = status; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public String getAssignee() { return assignee; }
    public void setAssignee(String assignee) { this.assignee = assignee; }

    public String getRootCause() { return rootCause; }
    public void setRootCause(String rootCause) { this.rootCause = rootCause; }

    public String getWorkaround() { return workaround; }
    public void setWorkaround(String workaround) { this.workaround = workaround; }

    public String getAffectedService() { return affectedService; }
    public void setAffectedService(String affectedService) { this.affectedService = affectedService; }

    public String getDigitalProductId() { return digitalProductId; }
    public void setDigitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getKnownErrorId() { return knownErrorId; }
    public void setKnownErrorId(String knownErrorId) { this.knownErrorId = knownErrorId; }

    public LocalDateTime getResolvedAt() { return resolvedAt; }
    public void setResolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; }

    public Set<Change> getFixes() { return fixes; }
    public void setFixes(Set<Change> fixes) { this.fixes = fixes; }

    public Set<Problem> getRelatedProblems() { return relatedProblems; }
    public void setRelatedProblems(Set<Problem> relatedProblems) { this.relatedProblems = relatedProblems; }

    // Builder
    public static ProblemBuilder builder() { return new ProblemBuilder(); }

    public static class ProblemBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String title;
        private ProblemStatus status = ProblemStatus.NEW;
        private Priority priority = Priority.MEDIUM;
        private String assignee;
        private String rootCause;
        private String workaround;
        private String affectedService;
        private String digitalProductId;
        private String category;
        private String knownErrorId;
        private LocalDateTime resolvedAt;

        public ProblemBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public ProblemBuilder id(String id) { this.id = id; return this; }
        public ProblemBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ProblemBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public ProblemBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public ProblemBuilder name(String name) { this.name = name; return this; }
        public ProblemBuilder description(String description) { this.description = description; return this; }
        public ProblemBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public ProblemBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public ProblemBuilder title(String title) { this.title = title; return this; }
        public ProblemBuilder status(ProblemStatus status) { this.status = status; return this; }
        public ProblemBuilder priority(Priority priority) { this.priority = priority; return this; }
        public ProblemBuilder assignee(String assignee) { this.assignee = assignee; return this; }
        public ProblemBuilder rootCause(String rootCause) { this.rootCause = rootCause; return this; }
        public ProblemBuilder workaround(String workaround) { this.workaround = workaround; return this; }
        public ProblemBuilder affectedService(String affectedService) { this.affectedService = affectedService; return this; }
        public ProblemBuilder digitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; return this; }
        public ProblemBuilder category(String category) { this.category = category; return this; }
        public ProblemBuilder knownErrorId(String knownErrorId) { this.knownErrorId = knownErrorId; return this; }
        public ProblemBuilder resolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; return this; }

        public Problem build() {
            return new Problem(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, title, status, priority, assignee, rootCause, workaround,
                    affectedService, digitalProductId, category, knownErrorId, resolvedAt);
        }
    }
}
