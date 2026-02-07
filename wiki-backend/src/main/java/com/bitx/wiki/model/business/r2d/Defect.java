package com.bitx.wiki.model.business.r2d;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.DefectSeverity;
import com.bitx.wiki.model.business.enums.DefectStatus;
import com.bitx.wiki.model.business.enums.Priority;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Defect - Bug and issue tracking.
 * Represents defects found during testing or production.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("Defect")
public class Defect extends WorkspaceScopedEntity {

    @Property("testExecutionId")
    private String testExecutionId;

    @Property("sourceCodeId")
    private String sourceCodeId;

    @Property("digitalProductId")
    private String digitalProductId;

    @Property("requirementId")
    private String requirementId;

    @Property("status")
    private DefectStatus status;

    @Property("severity")
    private DefectSeverity severity;

    @Property("priority")
    private Priority priority;

    @Property("type")
    private String type;

    @Property("component")
    private String component;

    @Property("stepsToReproduce")
    private String stepsToReproduce;

    @Property("expectedBehavior")
    private String expectedBehavior;

    @Property("actualBehavior")
    private String actualBehavior;

    @Property("environment")
    private String environment;

    @Property("browser")
    private String browser;

    @Property("assignee")
    private String assignee;

    @Property("reporter")
    private String reporter;

    @Property("resolvedBy")
    private String resolvedBy;

    @Property("resolvedAt")
    private LocalDateTime resolvedAt;

    @Property("resolution")
    private String resolution;

    @Property("fixVersion")
    private String fixVersion;

    @Property("affectedVersions")
    private Set<String> affectedVersions = new HashSet<>();

    @Property("attachments")
    private Set<String> attachments = new HashSet<>();

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public Defect() {
        super();
    }

    public Defect(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                  String workspaceId, String name, String description, String createdBy, String updatedBy,
                  String testExecutionId, String sourceCodeId, String digitalProductId, String requirementId,
                  DefectStatus status, DefectSeverity severity, Priority priority, String type, String component,
                  String stepsToReproduce, String expectedBehavior, String actualBehavior, String environment,
                  String browser, String assignee, String reporter, String resolvedBy, LocalDateTime resolvedAt,
                  String resolution, String fixVersion) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.testExecutionId = testExecutionId;
        this.sourceCodeId = sourceCodeId;
        this.digitalProductId = digitalProductId;
        this.requirementId = requirementId;
        this.status = status;
        this.severity = severity;
        this.priority = priority;
        this.type = type;
        this.component = component;
        this.stepsToReproduce = stepsToReproduce;
        this.expectedBehavior = expectedBehavior;
        this.actualBehavior = actualBehavior;
        this.environment = environment;
        this.browser = browser;
        this.assignee = assignee;
        this.reporter = reporter;
        this.resolvedBy = resolvedBy;
        this.resolvedAt = resolvedAt;
        this.resolution = resolution;
        this.fixVersion = fixVersion;
    }

    // Getters and Setters
    public String getTestExecutionId() { return testExecutionId; }
    public void setTestExecutionId(String testExecutionId) { this.testExecutionId = testExecutionId; }

    public String getSourceCodeId() { return sourceCodeId; }
    public void setSourceCodeId(String sourceCodeId) { this.sourceCodeId = sourceCodeId; }

    public String getDigitalProductId() { return digitalProductId; }
    public void setDigitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; }

    public String getRequirementId() { return requirementId; }
    public void setRequirementId(String requirementId) { this.requirementId = requirementId; }

    public DefectStatus getStatus() { return status; }
    public void setStatus(DefectStatus status) { this.status = status; }

    public DefectSeverity getSeverity() { return severity; }
    public void setSeverity(DefectSeverity severity) { this.severity = severity; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getComponent() { return component; }
    public void setComponent(String component) { this.component = component; }

    public String getStepsToReproduce() { return stepsToReproduce; }
    public void setStepsToReproduce(String stepsToReproduce) { this.stepsToReproduce = stepsToReproduce; }

    public String getExpectedBehavior() { return expectedBehavior; }
    public void setExpectedBehavior(String expectedBehavior) { this.expectedBehavior = expectedBehavior; }

    public String getActualBehavior() { return actualBehavior; }
    public void setActualBehavior(String actualBehavior) { this.actualBehavior = actualBehavior; }

    public String getEnvironment() { return environment; }
    public void setEnvironment(String environment) { this.environment = environment; }

    public String getBrowser() { return browser; }
    public void setBrowser(String browser) { this.browser = browser; }

    public String getAssignee() { return assignee; }
    public void setAssignee(String assignee) { this.assignee = assignee; }

    public String getReporter() { return reporter; }
    public void setReporter(String reporter) { this.reporter = reporter; }

    public String getResolvedBy() { return resolvedBy; }
    public void setResolvedBy(String resolvedBy) { this.resolvedBy = resolvedBy; }

    public LocalDateTime getResolvedAt() { return resolvedAt; }
    public void setResolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; }

    public String getResolution() { return resolution; }
    public void setResolution(String resolution) { this.resolution = resolution; }

    public String getFixVersion() { return fixVersion; }
    public void setFixVersion(String fixVersion) { this.fixVersion = fixVersion; }

    public Set<String> getAffectedVersions() { return affectedVersions; }
    public void setAffectedVersions(Set<String> affectedVersions) { this.affectedVersions = affectedVersions; }

    public Set<String> getAttachments() { return attachments; }
    public void setAttachments(Set<String> attachments) { this.attachments = attachments; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static DefectBuilder builder() { return new DefectBuilder(); }

    public static class DefectBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String testExecutionId;
        private String sourceCodeId;
        private String digitalProductId;
        private String requirementId;
        private DefectStatus status = DefectStatus.NEW;
        private DefectSeverity severity = DefectSeverity.MAJOR;
        private Priority priority = Priority.MEDIUM;
        private String type = "Bug";
        private String component;
        private String stepsToReproduce;
        private String expectedBehavior;
        private String actualBehavior;
        private String environment;
        private String browser;
        private String assignee;
        private String reporter;
        private String resolvedBy;
        private LocalDateTime resolvedAt;
        private String resolution;
        private String fixVersion;

        public DefectBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public DefectBuilder id(String id) { this.id = id; return this; }
        public DefectBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public DefectBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public DefectBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public DefectBuilder name(String name) { this.name = name; return this; }
        public DefectBuilder description(String description) { this.description = description; return this; }
        public DefectBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public DefectBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public DefectBuilder testExecutionId(String testExecutionId) { this.testExecutionId = testExecutionId; return this; }
        public DefectBuilder sourceCodeId(String sourceCodeId) { this.sourceCodeId = sourceCodeId; return this; }
        public DefectBuilder digitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; return this; }
        public DefectBuilder requirementId(String requirementId) { this.requirementId = requirementId; return this; }
        public DefectBuilder status(DefectStatus status) { this.status = status; return this; }
        public DefectBuilder severity(DefectSeverity severity) { this.severity = severity; return this; }
        public DefectBuilder priority(Priority priority) { this.priority = priority; return this; }
        public DefectBuilder type(String type) { this.type = type; return this; }
        public DefectBuilder component(String component) { this.component = component; return this; }
        public DefectBuilder stepsToReproduce(String stepsToReproduce) { this.stepsToReproduce = stepsToReproduce; return this; }
        public DefectBuilder expectedBehavior(String expectedBehavior) { this.expectedBehavior = expectedBehavior; return this; }
        public DefectBuilder actualBehavior(String actualBehavior) { this.actualBehavior = actualBehavior; return this; }
        public DefectBuilder environment(String environment) { this.environment = environment; return this; }
        public DefectBuilder browser(String browser) { this.browser = browser; return this; }
        public DefectBuilder assignee(String assignee) { this.assignee = assignee; return this; }
        public DefectBuilder reporter(String reporter) { this.reporter = reporter; return this; }
        public DefectBuilder resolvedBy(String resolvedBy) { this.resolvedBy = resolvedBy; return this; }
        public DefectBuilder resolvedAt(LocalDateTime resolvedAt) { this.resolvedAt = resolvedAt; return this; }
        public DefectBuilder resolution(String resolution) { this.resolution = resolution; return this; }
        public DefectBuilder fixVersion(String fixVersion) { this.fixVersion = fixVersion; return this; }

        public Defect build() {
            return new Defect(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, testExecutionId, sourceCodeId, digitalProductId, requirementId,
                    status, severity, priority, type, component, stepsToReproduce, expectedBehavior,
                    actualBehavior, environment, browser, assignee, reporter, resolvedBy, resolvedAt,
                    resolution, fixVersion);
        }
    }
}
