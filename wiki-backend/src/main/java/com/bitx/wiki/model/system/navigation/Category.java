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
 * Navigation Category - represents a grouping within a Phase.
 * This is system-level (global) data shared across all workspaces.
 */
@Node("Category")
public class Category {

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

    @Relationship(type = "HAS_PAGE", direction = Relationship.Direction.OUTGOING)
    private List<WikiPage> pages = new ArrayList<>();

    @Relationship(type = "HAS_CHILD", direction = Relationship.Direction.OUTGOING)
    private List<Category> children = new ArrayList<>();

    public Category() {}

    public Category(String nodeId, String id, String text, String icon, Integer sortOrder, Boolean expanded, String path, List<WikiPage> pages, List<Category> children) {
        this.nodeId = nodeId;
        this.id = id;
        this.text = text;
        this.icon = icon;
        this.sortOrder = sortOrder;
        this.expanded = expanded;
        this.path = path;
        this.pages = pages != null ? pages : new ArrayList<>();
        this.children = children != null ? children : new ArrayList<>();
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

    public List<WikiPage> getPages() { return pages; }
    public void setPages(List<WikiPage> pages) { this.pages = pages; }

    public List<Category> getChildren() { return children; }
    public void setChildren(List<Category> children) { this.children = children; }

    // Builder pattern
    public static CategoryBuilder builder() { return new CategoryBuilder(); }

    public static class CategoryBuilder {
        private String nodeId;
        private String id;
        private String text;
        private String icon;
        private Integer sortOrder;
        private Boolean expanded;
        private String path;
        private List<WikiPage> pages = new ArrayList<>();
        private List<Category> children = new ArrayList<>();

        public CategoryBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public CategoryBuilder id(String id) { this.id = id; return this; }
        public CategoryBuilder text(String text) { this.text = text; return this; }
        public CategoryBuilder icon(String icon) { this.icon = icon; return this; }
        public CategoryBuilder sortOrder(Integer sortOrder) { this.sortOrder = sortOrder; return this; }
        public CategoryBuilder expanded(Boolean expanded) { this.expanded = expanded; return this; }
        public CategoryBuilder path(String path) { this.path = path; return this; }
        public CategoryBuilder pages(List<WikiPage> pages) { this.pages = pages; return this; }
        public CategoryBuilder children(List<Category> children) { this.children = children; return this; }

        public Category build() {
            return new Category(nodeId, id, text, icon, sortOrder, expanded, path, pages, children);
        }
    }
}
