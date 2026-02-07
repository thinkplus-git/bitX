package com.bitx.wiki.model;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.support.UUIDStringGenerator;

import java.time.LocalDateTime;

/**
 * Represents a term/abbreviation definition for the glossary system.
 * Supports WCAG 3.1.3 (Unusual Words) and 3.1.4 (Abbreviations) compliance.
 */
@Node("Definition")
public class Definition {

    @Id
    @GeneratedValue(UUIDStringGenerator.class)
    private String nodeId;

    @Property("id")
    private String id;

    @Property("term")
    private String term;

    @Property("fullForm")
    private String fullForm;

    @Property("description")
    private String description;

    @Property("category")
    private String category;

    @Property("workspaceId")
    private String workspaceId;

    @Property("isAbbreviation")
    private Boolean isAbbreviation;

    @Property("caseSensitive")
    private Boolean caseSensitive;

    @Property("createdAt")
    private LocalDateTime createdAt;

    @Property("updatedAt")
    private LocalDateTime updatedAt;

    public Definition() {}

    public Definition(String nodeId, String id, String term, String fullForm, String description,
                      String category, String workspaceId, Boolean isAbbreviation, Boolean caseSensitive,
                      LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.nodeId = nodeId;
        this.id = id;
        this.term = term;
        this.fullForm = fullForm;
        this.description = description;
        this.category = category;
        this.workspaceId = workspaceId;
        this.isAbbreviation = isAbbreviation;
        this.caseSensitive = caseSensitive;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    // Getters and Setters
    public String getNodeId() { return nodeId; }
    public void setNodeId(String nodeId) { this.nodeId = nodeId; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTerm() { return term; }
    public void setTerm(String term) { this.term = term; }

    public String getFullForm() { return fullForm; }
    public void setFullForm(String fullForm) { this.fullForm = fullForm; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getWorkspaceId() { return workspaceId; }
    public void setWorkspaceId(String workspaceId) { this.workspaceId = workspaceId; }

    public Boolean getIsAbbreviation() { return isAbbreviation; }
    public void setIsAbbreviation(Boolean isAbbreviation) { this.isAbbreviation = isAbbreviation; }

    public Boolean getCaseSensitive() { return caseSensitive; }
    public void setCaseSensitive(Boolean caseSensitive) { this.caseSensitive = caseSensitive; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    // Builder pattern
    public static DefinitionBuilder builder() { return new DefinitionBuilder(); }

    public static class DefinitionBuilder {
        private String nodeId;
        private String id;
        private String term;
        private String fullForm;
        private String description;
        private String category;
        private String workspaceId;
        private Boolean isAbbreviation = true;
        private Boolean caseSensitive = false;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;

        public DefinitionBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public DefinitionBuilder id(String id) { this.id = id; return this; }
        public DefinitionBuilder term(String term) { this.term = term; return this; }
        public DefinitionBuilder fullForm(String fullForm) { this.fullForm = fullForm; return this; }
        public DefinitionBuilder description(String description) { this.description = description; return this; }
        public DefinitionBuilder category(String category) { this.category = category; return this; }
        public DefinitionBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public DefinitionBuilder isAbbreviation(Boolean isAbbreviation) { this.isAbbreviation = isAbbreviation; return this; }
        public DefinitionBuilder caseSensitive(Boolean caseSensitive) { this.caseSensitive = caseSensitive; return this; }
        public DefinitionBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public DefinitionBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }

        public Definition build() {
            return new Definition(nodeId, id, term, fullForm, description, category, workspaceId,
                    isAbbreviation, caseSensitive, createdAt, updatedAt);
        }
    }
}
