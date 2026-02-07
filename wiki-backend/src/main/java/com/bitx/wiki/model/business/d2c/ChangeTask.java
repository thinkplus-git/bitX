package com.bitx.wiki.model.business.d2c;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.ChangeTaskStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Change Task - Individual task within a change.
 * Represents a specific activity to be completed as part of a change.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("ChangeTask")
public class ChangeTask extends WorkspaceScopedEntity {

    @Property("changeId")
    private String changeId;

    @Property("taskNumber")
    private String taskNumber;

    @Property("status")
    private ChangeTaskStatus status;

    @Property("taskType")
    private String taskType;

    @Property("sequence")
    private Integer sequence;

    @Property("assignedTo")
    private String assignedTo;

    @Property("assignedGroup")
    private String assignedGroup;

    @Property("assignedAt")
    private LocalDateTime assignedAt;

    @Property("plannedStart")
    private LocalDateTime plannedStart;

    @Property("plannedEnd")
    private LocalDateTime plannedEnd;

    @Property("actualStart")
    private LocalDateTime actualStart;

    @Property("actualEnd")
    private LocalDateTime actualEnd;

    @Property("completedBy")
    private String completedBy;

    @Property("instructions")
    private String instructions;

    @Property("completionNotes")
    private String completionNotes;

    @Property("configurationItemId")
    private String configurationItemId;

    @Property("dependsOnTaskId")
    private String dependsOnTaskId;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public ChangeTask() {
        super();
    }

    public ChangeTask(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                      String workspaceId, String name, String description, String createdBy, String updatedBy,
                      String changeId, String taskNumber, ChangeTaskStatus status, String taskType, Integer sequence,
                      String assignedTo, String assignedGroup, LocalDateTime assignedAt, LocalDateTime plannedStart,
                      LocalDateTime plannedEnd, LocalDateTime actualStart, LocalDateTime actualEnd, String completedBy,
                      String instructions, String completionNotes, String configurationItemId, String dependsOnTaskId) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.changeId = changeId;
        this.taskNumber = taskNumber;
        this.status = status;
        this.taskType = taskType;
        this.sequence = sequence;
        this.assignedTo = assignedTo;
        this.assignedGroup = assignedGroup;
        this.assignedAt = assignedAt;
        this.plannedStart = plannedStart;
        this.plannedEnd = plannedEnd;
        this.actualStart = actualStart;
        this.actualEnd = actualEnd;
        this.completedBy = completedBy;
        this.instructions = instructions;
        this.completionNotes = completionNotes;
        this.configurationItemId = configurationItemId;
        this.dependsOnTaskId = dependsOnTaskId;
    }

    // Getters and Setters
    public String getChangeId() { return changeId; }
    public void setChangeId(String changeId) { this.changeId = changeId; }

    public String getTaskNumber() { return taskNumber; }
    public void setTaskNumber(String taskNumber) { this.taskNumber = taskNumber; }

    public ChangeTaskStatus getStatus() { return status; }
    public void setStatus(ChangeTaskStatus status) { this.status = status; }

    public String getTaskType() { return taskType; }
    public void setTaskType(String taskType) { this.taskType = taskType; }

    public Integer getSequence() { return sequence; }
    public void setSequence(Integer sequence) { this.sequence = sequence; }

    public String getAssignedTo() { return assignedTo; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }

    public String getAssignedGroup() { return assignedGroup; }
    public void setAssignedGroup(String assignedGroup) { this.assignedGroup = assignedGroup; }

    public LocalDateTime getAssignedAt() { return assignedAt; }
    public void setAssignedAt(LocalDateTime assignedAt) { this.assignedAt = assignedAt; }

    public LocalDateTime getPlannedStart() { return plannedStart; }
    public void setPlannedStart(LocalDateTime plannedStart) { this.plannedStart = plannedStart; }

    public LocalDateTime getPlannedEnd() { return plannedEnd; }
    public void setPlannedEnd(LocalDateTime plannedEnd) { this.plannedEnd = plannedEnd; }

    public LocalDateTime getActualStart() { return actualStart; }
    public void setActualStart(LocalDateTime actualStart) { this.actualStart = actualStart; }

    public LocalDateTime getActualEnd() { return actualEnd; }
    public void setActualEnd(LocalDateTime actualEnd) { this.actualEnd = actualEnd; }

    public String getCompletedBy() { return completedBy; }
    public void setCompletedBy(String completedBy) { this.completedBy = completedBy; }

    public String getInstructions() { return instructions; }
    public void setInstructions(String instructions) { this.instructions = instructions; }

    public String getCompletionNotes() { return completionNotes; }
    public void setCompletionNotes(String completionNotes) { this.completionNotes = completionNotes; }

    public String getConfigurationItemId() { return configurationItemId; }
    public void setConfigurationItemId(String configurationItemId) { this.configurationItemId = configurationItemId; }

    public String getDependsOnTaskId() { return dependsOnTaskId; }
    public void setDependsOnTaskId(String dependsOnTaskId) { this.dependsOnTaskId = dependsOnTaskId; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static ChangeTaskBuilder builder() { return new ChangeTaskBuilder(); }

    public static class ChangeTaskBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String changeId;
        private String taskNumber;
        private ChangeTaskStatus status = ChangeTaskStatus.PENDING;
        private String taskType = "Implementation";
        private Integer sequence = 1;
        private String assignedTo;
        private String assignedGroup;
        private LocalDateTime assignedAt;
        private LocalDateTime plannedStart;
        private LocalDateTime plannedEnd;
        private LocalDateTime actualStart;
        private LocalDateTime actualEnd;
        private String completedBy;
        private String instructions;
        private String completionNotes;
        private String configurationItemId;
        private String dependsOnTaskId;

        public ChangeTaskBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public ChangeTaskBuilder id(String id) { this.id = id; return this; }
        public ChangeTaskBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ChangeTaskBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public ChangeTaskBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public ChangeTaskBuilder name(String name) { this.name = name; return this; }
        public ChangeTaskBuilder description(String description) { this.description = description; return this; }
        public ChangeTaskBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public ChangeTaskBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public ChangeTaskBuilder changeId(String changeId) { this.changeId = changeId; return this; }
        public ChangeTaskBuilder taskNumber(String taskNumber) { this.taskNumber = taskNumber; return this; }
        public ChangeTaskBuilder status(ChangeTaskStatus status) { this.status = status; return this; }
        public ChangeTaskBuilder taskType(String taskType) { this.taskType = taskType; return this; }
        public ChangeTaskBuilder sequence(Integer sequence) { this.sequence = sequence; return this; }
        public ChangeTaskBuilder assignedTo(String assignedTo) { this.assignedTo = assignedTo; return this; }
        public ChangeTaskBuilder assignedGroup(String assignedGroup) { this.assignedGroup = assignedGroup; return this; }
        public ChangeTaskBuilder assignedAt(LocalDateTime assignedAt) { this.assignedAt = assignedAt; return this; }
        public ChangeTaskBuilder plannedStart(LocalDateTime plannedStart) { this.plannedStart = plannedStart; return this; }
        public ChangeTaskBuilder plannedEnd(LocalDateTime plannedEnd) { this.plannedEnd = plannedEnd; return this; }
        public ChangeTaskBuilder actualStart(LocalDateTime actualStart) { this.actualStart = actualStart; return this; }
        public ChangeTaskBuilder actualEnd(LocalDateTime actualEnd) { this.actualEnd = actualEnd; return this; }
        public ChangeTaskBuilder completedBy(String completedBy) { this.completedBy = completedBy; return this; }
        public ChangeTaskBuilder instructions(String instructions) { this.instructions = instructions; return this; }
        public ChangeTaskBuilder completionNotes(String completionNotes) { this.completionNotes = completionNotes; return this; }
        public ChangeTaskBuilder configurationItemId(String configurationItemId) { this.configurationItemId = configurationItemId; return this; }
        public ChangeTaskBuilder dependsOnTaskId(String dependsOnTaskId) { this.dependsOnTaskId = dependsOnTaskId; return this; }

        public ChangeTask build() {
            return new ChangeTask(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, changeId, taskNumber, status, taskType, sequence, assignedTo,
                    assignedGroup, assignedAt, plannedStart, plannedEnd, actualStart, actualEnd, completedBy,
                    instructions, completionNotes, configurationItemId, dependsOnTaskId);
        }
    }
}
