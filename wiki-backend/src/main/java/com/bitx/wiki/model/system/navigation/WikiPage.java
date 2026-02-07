package com.bitx.wiki.model.system.navigation;

import org.springframework.data.neo4j.core.schema.GeneratedValue;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.support.UUIDStringGenerator;

import java.time.LocalDateTime;
import java.util.List;

/**
 * Wiki Page - represents a documentation page.
 * This is system-level (global) data shared across all workspaces.
 */
@Node("WikiPage")
public class WikiPage {

    @Id
    @GeneratedValue(UUIDStringGenerator.class)
    private String nodeId;

    @Property("id")
    private String id;

    @Property("title")
    private String title;

    @Property("path")
    private String path;

    @Property("content")
    private String content;

    @Property("lastModified")
    private LocalDateTime lastModified;

    @Property("icon")
    private String icon;

    @Property("status")
    private String status;

    @Property("badge")
    private String badge;

    @Property("description")
    private String description;

    @Property("relatedPages")
    private List<String> relatedPages;

    public WikiPage() {}

    public WikiPage(String nodeId, String id, String title, String path, String content, LocalDateTime lastModified,
                    String icon, String status, String badge, String description, List<String> relatedPages) {
        this.nodeId = nodeId;
        this.id = id;
        this.title = title;
        this.path = path;
        this.content = content;
        this.lastModified = lastModified;
        this.icon = icon;
        this.status = status;
        this.badge = badge;
        this.description = description;
        this.relatedPages = relatedPages;
    }

    // Getters and Setters
    public String getNodeId() { return nodeId; }
    public void setNodeId(String nodeId) { this.nodeId = nodeId; }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getPath() { return path; }
    public void setPath(String path) { this.path = path; }

    public String getContent() { return content; }
    public void setContent(String content) { this.content = content; }

    public LocalDateTime getLastModified() { return lastModified; }
    public void setLastModified(LocalDateTime lastModified) { this.lastModified = lastModified; }

    public String getIcon() { return icon; }
    public void setIcon(String icon) { this.icon = icon; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getBadge() { return badge; }
    public void setBadge(String badge) { this.badge = badge; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public List<String> getRelatedPages() { return relatedPages; }
    public void setRelatedPages(List<String> relatedPages) { this.relatedPages = relatedPages; }

    // Builder pattern
    public static WikiPageBuilder builder() { return new WikiPageBuilder(); }

    public static class WikiPageBuilder {
        private String nodeId;
        private String id;
        private String title;
        private String path;
        private String content;
        private LocalDateTime lastModified;
        private String icon;
        private String status;
        private String badge;
        private String description;
        private List<String> relatedPages;

        public WikiPageBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public WikiPageBuilder id(String id) { this.id = id; return this; }
        public WikiPageBuilder title(String title) { this.title = title; return this; }
        public WikiPageBuilder path(String path) { this.path = path; return this; }
        public WikiPageBuilder content(String content) { this.content = content; return this; }
        public WikiPageBuilder lastModified(LocalDateTime lastModified) { this.lastModified = lastModified; return this; }
        public WikiPageBuilder icon(String icon) { this.icon = icon; return this; }
        public WikiPageBuilder status(String status) { this.status = status; return this; }
        public WikiPageBuilder badge(String badge) { this.badge = badge; return this; }
        public WikiPageBuilder description(String description) { this.description = description; return this; }
        public WikiPageBuilder relatedPages(List<String> relatedPages) { this.relatedPages = relatedPages; return this; }

        public WikiPage build() {
            return new WikiPage(nodeId, id, title, path, content, lastModified, icon, status, badge, description, relatedPages);
        }
    }
}
