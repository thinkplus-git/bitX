package com.bitx.wiki.model.business.r2d;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.Priority;
import com.bitx.wiki.model.business.enums.TestCaseStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Test Case - Test case definitions.
 * Represents test scenarios that verify requirements are met.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("TestCase")
public class TestCase extends WorkspaceScopedEntity {

    @Property("requirementId")
    private String requirementId;

    @Property("digitalProductId")
    private String digitalProductId;

    @Property("status")
    private TestCaseStatus status;

    @Property("priority")
    private Priority priority;

    @Property("type")
    private String type;

    @Property("category")
    private String category;

    @Property("preconditions")
    private String preconditions;

    @Property("testSteps")
    private String testSteps;

    @Property("expectedResult")
    private String expectedResult;

    @Property("testData")
    private String testData;

    @Property("automated")
    private Boolean automated;

    @Property("automationScript")
    private String automationScript;

    @Property("estimatedDuration")
    private Integer estimatedDuration;

    @Property("author")
    private String author;

    @Property("reviewer")
    private String reviewer;

    @Property("lastExecutedAt")
    private LocalDateTime lastExecutedAt;

    @Property("lastResult")
    private String lastResult;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "HAS_EXECUTION", direction = Relationship.Direction.OUTGOING)
    private Set<TestExecution> executions = new HashSet<>();

    public TestCase() {
        super();
    }

    public TestCase(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                    String workspaceId, String name, String description, String createdBy, String updatedBy,
                    String requirementId, String digitalProductId, TestCaseStatus status, Priority priority,
                    String type, String category, String preconditions, String testSteps, String expectedResult,
                    String testData, Boolean automated, String automationScript, Integer estimatedDuration,
                    String author, String reviewer, LocalDateTime lastExecutedAt, String lastResult) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.requirementId = requirementId;
        this.digitalProductId = digitalProductId;
        this.status = status;
        this.priority = priority;
        this.type = type;
        this.category = category;
        this.preconditions = preconditions;
        this.testSteps = testSteps;
        this.expectedResult = expectedResult;
        this.testData = testData;
        this.automated = automated;
        this.automationScript = automationScript;
        this.estimatedDuration = estimatedDuration;
        this.author = author;
        this.reviewer = reviewer;
        this.lastExecutedAt = lastExecutedAt;
        this.lastResult = lastResult;
    }

    // Getters and Setters
    public String getRequirementId() { return requirementId; }
    public void setRequirementId(String requirementId) { this.requirementId = requirementId; }

    public String getDigitalProductId() { return digitalProductId; }
    public void setDigitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; }

    public TestCaseStatus getStatus() { return status; }
    public void setStatus(TestCaseStatus status) { this.status = status; }

    public Priority getPriority() { return priority; }
    public void setPriority(Priority priority) { this.priority = priority; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getPreconditions() { return preconditions; }
    public void setPreconditions(String preconditions) { this.preconditions = preconditions; }

    public String getTestSteps() { return testSteps; }
    public void setTestSteps(String testSteps) { this.testSteps = testSteps; }

    public String getExpectedResult() { return expectedResult; }
    public void setExpectedResult(String expectedResult) { this.expectedResult = expectedResult; }

    public String getTestData() { return testData; }
    public void setTestData(String testData) { this.testData = testData; }

    public Boolean getAutomated() { return automated; }
    public void setAutomated(Boolean automated) { this.automated = automated; }

    public String getAutomationScript() { return automationScript; }
    public void setAutomationScript(String automationScript) { this.automationScript = automationScript; }

    public Integer getEstimatedDuration() { return estimatedDuration; }
    public void setEstimatedDuration(Integer estimatedDuration) { this.estimatedDuration = estimatedDuration; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getReviewer() { return reviewer; }
    public void setReviewer(String reviewer) { this.reviewer = reviewer; }

    public LocalDateTime getLastExecutedAt() { return lastExecutedAt; }
    public void setLastExecutedAt(LocalDateTime lastExecutedAt) { this.lastExecutedAt = lastExecutedAt; }

    public String getLastResult() { return lastResult; }
    public void setLastResult(String lastResult) { this.lastResult = lastResult; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<TestExecution> getExecutions() { return executions; }
    public void setExecutions(Set<TestExecution> executions) { this.executions = executions; }

    // Builder
    public static TestCaseBuilder builder() { return new TestCaseBuilder(); }

    public static class TestCaseBuilder {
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
        private TestCaseStatus status = TestCaseStatus.DRAFT;
        private Priority priority = Priority.MEDIUM;
        private String type = "Functional";
        private String category;
        private String preconditions;
        private String testSteps;
        private String expectedResult;
        private String testData;
        private Boolean automated = false;
        private String automationScript;
        private Integer estimatedDuration;
        private String author;
        private String reviewer;
        private LocalDateTime lastExecutedAt;
        private String lastResult;

        public TestCaseBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public TestCaseBuilder id(String id) { this.id = id; return this; }
        public TestCaseBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public TestCaseBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public TestCaseBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public TestCaseBuilder name(String name) { this.name = name; return this; }
        public TestCaseBuilder description(String description) { this.description = description; return this; }
        public TestCaseBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public TestCaseBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public TestCaseBuilder requirementId(String requirementId) { this.requirementId = requirementId; return this; }
        public TestCaseBuilder digitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; return this; }
        public TestCaseBuilder status(TestCaseStatus status) { this.status = status; return this; }
        public TestCaseBuilder priority(Priority priority) { this.priority = priority; return this; }
        public TestCaseBuilder type(String type) { this.type = type; return this; }
        public TestCaseBuilder category(String category) { this.category = category; return this; }
        public TestCaseBuilder preconditions(String preconditions) { this.preconditions = preconditions; return this; }
        public TestCaseBuilder testSteps(String testSteps) { this.testSteps = testSteps; return this; }
        public TestCaseBuilder expectedResult(String expectedResult) { this.expectedResult = expectedResult; return this; }
        public TestCaseBuilder testData(String testData) { this.testData = testData; return this; }
        public TestCaseBuilder automated(Boolean automated) { this.automated = automated; return this; }
        public TestCaseBuilder automationScript(String automationScript) { this.automationScript = automationScript; return this; }
        public TestCaseBuilder estimatedDuration(Integer estimatedDuration) { this.estimatedDuration = estimatedDuration; return this; }
        public TestCaseBuilder author(String author) { this.author = author; return this; }
        public TestCaseBuilder reviewer(String reviewer) { this.reviewer = reviewer; return this; }
        public TestCaseBuilder lastExecutedAt(LocalDateTime lastExecutedAt) { this.lastExecutedAt = lastExecutedAt; return this; }
        public TestCaseBuilder lastResult(String lastResult) { this.lastResult = lastResult; return this; }

        public TestCase build() {
            return new TestCase(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, requirementId, digitalProductId, status, priority, type, category,
                    preconditions, testSteps, expectedResult, testData, automated, automationScript,
                    estimatedDuration, author, reviewer, lastExecutedAt, lastResult);
        }
    }
}
