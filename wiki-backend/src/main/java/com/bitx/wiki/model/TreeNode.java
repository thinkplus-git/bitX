package com.bitx.wiki.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

/**
 * DTO for tree navigation structure matching Angular frontend expectations.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TreeNode {

    private String id;
    private String text;
    private String icon;
    private Boolean expanded;
    private Boolean selected;
    private String path;
    private List<TreeNode> children;
    private String badge;
    private String badgeColor;
    private String description;
    private String section;

    public TreeNode() {}

    public TreeNode(String id, String text, String icon, Boolean expanded, Boolean selected, String path,
                    List<TreeNode> children, String badge, String badgeColor, String description, String section) {
        this.id = id;
        this.text = text;
        this.icon = icon;
        this.expanded = expanded;
        this.selected = selected;
        this.path = path;
        this.children = children;
        this.badge = badge;
        this.badgeColor = badgeColor;
        this.description = description;
        this.section = section;
    }

    // Getters and Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getText() { return text; }
    public void setText(String text) { this.text = text; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public Boolean getExpanded() { return expanded; }
    public void setExpanded(Boolean expanded) { this.expanded = expanded; }

    public Boolean getSelected() { return selected; }
    public void setSelected(Boolean selected) { this.selected = selected; }

    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }

    public List<TreeNode> getChildren() { return children; }
    public void setChildren(List<TreeNode> children) { this.children = children; }

    public String getBadge() { return badge; }
    public void setBadge(String badge) { this.badge = badge; }

    public String getBadgeColor() { return badgeColor; }
    public void setBadgeColor(String badgeColor) { this.badgeColor = badgeColor; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }

    // Builder pattern
    public static TreeNodeBuilder builder() { return new TreeNodeBuilder(); }

    public static class TreeNodeBuilder {
        private String id;
        private String text;
        private String icon;
        private Boolean expanded;
        private Boolean selected;
        private String path;
        private List<TreeNode> children;
        private String badge;
        private String badgeColor;
        private String description;
        private String section;

        public TreeNodeBuilder id(String id) { this.id = id; return this; }
        public TreeNodeBuilder text(String text) { this.text = text; return this; }
        public TreeNodeBuilder icon(String icon) { this.icon = icon; return this; }
        public TreeNodeBuilder expanded(Boolean expanded) { this.expanded = expanded; return this; }
        public TreeNodeBuilder selected(Boolean selected) { this.selected = selected; return this; }
        public TreeNodeBuilder path(String path) { this.path = path; return this; }
        public TreeNodeBuilder children(List<TreeNode> children) { this.children = children; return this; }
        public TreeNodeBuilder badge(String badge) { this.badge = badge; return this; }
        public TreeNodeBuilder badgeColor(String badgeColor) { this.badgeColor = badgeColor; return this; }
        public TreeNodeBuilder description(String description) { this.description = description; return this; }
        public TreeNodeBuilder section(String section) { this.section = section; return this; }

        public TreeNode build() {
            return new TreeNode(id, text, icon, expanded, selected, path, children, badge, badgeColor, description, section);
        }
    }
}
