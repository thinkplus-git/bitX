package com.bitx.wiki.model.system.navigation;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;
import org.springframework.data.neo4j.core.support.UUIDStringGenerator;

import java.util.ArrayList;
import java.util.List;

/**
 * Navigation Phase - represents a top-level navigation item.
 * This is system-level (global) data shared across all workspaces.
 */
@Node("Phase")
public class Phase {

    @Id
    @GeneratedValue(UUIDStringGenerator.class)
    private String nodeId;

    @Property("id")
    private String id;

    @Property("text")
    private String text;

    @Property("icon")
    private String icon;

    @Property("sortOrder")
    private Integer sortOrder;

    @Property("expanded")
    private Boolean expanded;

    @Property("path")
    private String path;

    @Property("badge")
    private String badge;

    @Property("badgeColor")
    private String badgeColor;

    @Property("section")
    private String section;

    @Relationship(type = "HAS_CATEGORY", direction = Relationship.Direction.OUTGOING)
    private List<Category> categories = new ArrayList<>();

    @Relationship(type = "HAS_PAGE", direction = Relationship.Direction.OUTGOING)
    private List<WikiPage> directPages = new ArrayList<>();

    public Phase() {}

    public Phase(String nodeId, String id, String text, String icon, Integer sortOrder, Boolean expanded, String path,
                 String badge, String badgeColor, String section, List<Category> categories, List<WikiPage> directPages) {
        this.nodeId = nodeId;
        this.id = id;
        this.text = text;
        this.icon = icon;
        this.sortOrder = sortOrder;
        this.expanded = expanded;
        this.path = path;
        this.badge = badge;
        this.badgeColor = badgeColor;
        this.section = section;
        this.categories = categories != null ? categories : new ArrayList<>();
        this.directPages = directPages != null ? directPages : new ArrayList<>();
    }

    // Getters and Setters
    public String getNodeId() { return nodeId; }
    public void setNodeId(String nodeId) { this.nodeId = nodeId; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public Integer getSortOrder() { return sortOrder; }
    public void setSortOrder(Integer sortOrder) { this.sortOrder = sortOrder; }

    public Boolean getExpanded() { return expanded; }
    public void setExpanded(Boolean expanded) { this.expanded = expanded; }

    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }

    public String getBadge() { return badge; }
    public void setBadge(String badge) { this.badge = badge; }

    public String getBadgeColor() { return badgeColor; }
    public void setBadgeColor(String badgeColor) { this.badgeColor = badgeColor; }

    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }

    public List<Category> getCategories() { return categories; }
    public void setCategories(List<Category> categories) { this.categories = categories; }

    public List<WikiPage> getDirectPages() { return directPages; }
    public void setDirectPages(List<WikiPage> directPages) { this.directPages = directPages; }

    // Builder pattern
    public static PhaseBuilder builder() { return new PhaseBuilder(); }

    public static class PhaseBuilder {
        private String nodeId;
        private String id;
        private String text;
        private String icon;
        private Integer sortOrder;
        private Boolean expanded;
        private String path;
        private String badge;
        private String badgeColor;
        private String section;
        private List<Category> categories = new ArrayList<>();
        private List<WikiPage> directPages = new ArrayList<>();

        public PhaseBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public PhaseBuilder id(String id) { this.id = id; return this; }
        public PhaseBuilder text(String text) { this.text = text; return this; }
        public PhaseBuilder icon(String icon) { this.icon = icon; return this; }
        public PhaseBuilder sortOrder(Integer sortOrder) { this.sortOrder = sortOrder; return this; }
        public PhaseBuilder expanded(Boolean expanded) { this.expanded = expanded; return this; }
        public PhaseBuilder path(String path) { this.path = path; return this; }
        public PhaseBuilder badge(String badge) { this.badge = badge; return this; }
        public PhaseBuilder badgeColor(String badgeColor) { this.badgeColor = badgeColor; return this; }
        public PhaseBuilder section(String section) { this.section = section; return this; }
        public PhaseBuilder categories(List<Category> categories) { this.categories = categories; return this; }
        public PhaseBuilder directPages(List<WikiPage> directPages) { this.directPages = directPages; return this; }

        public Phase build() {
            return new Phase(nodeId, id, text, icon, sortOrder, expanded, path, badge, badgeColor, section, categories, directPages);
        }
    }
}
