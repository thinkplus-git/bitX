package com.bitx.wiki.model.business.r2d;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.SourceCodeStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Source Code - Code artifacts and repositories.
 * Represents source code components that implement design specifications.
 *
 * Workspace-scoped entity for multi-tenant isolation.
 */
@Node("SourceCode")
public class SourceCode extends WorkspaceScopedEntity {

    @Property("designSpecId")
    private String designSpecId;

    @Property("digitalProductId")
    private String digitalProductId;

    @Property("status")
    private SourceCodeStatus status;

    @Property("repositoryUrl")
    private String repositoryUrl;

    @Property("branch")
    private String branch;

    @Property("commitHash")
    private String commitHash;

    @Property("language")
    private String language;

    @Property("framework")
    private String framework;

    @Property("version")
    private String version;

    @Property("owner")
    private String owner;

    @Property("linesOfCode")
    private Integer linesOfCode;

    @Property("testCoverage")
    private Double testCoverage;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "PRODUCES", direction = Relationship.Direction.OUTGOING)
    private Set<Build> builds = new HashSet<>();

    public SourceCode() {
        super();
    }

    public SourceCode(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                      String workspaceId, String name, String description, String createdBy, String updatedBy,
                      String designSpecId, String digitalProductId, SourceCodeStatus status, String repositoryUrl,
                      String branch, String commitHash, String language, String framework, String version,
                      String owner, Integer linesOfCode, Double testCoverage) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.designSpecId = designSpecId;
        this.digitalProductId = digitalProductId;
        this.status = status;
        this.repositoryUrl = repositoryUrl;
        this.branch = branch;
        this.commitHash = commitHash;
        this.language = language;
        this.framework = framework;
        this.version = version;
        this.owner = owner;
        this.linesOfCode = linesOfCode;
        this.testCoverage = testCoverage;
    }

    // Getters and Setters
    public String getDesignSpecId() { return designSpecId; }
    public void setDesignSpecId(String designSpecId) { this.designSpecId = designSpecId; }

    public String getDigitalProductId() { return digitalProductId; }
    public void setDigitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; }

    public SourceCodeStatus getStatus() { return status; }
    public void setStatus(SourceCodeStatus status) { this.status = status; }

    public String getRepositoryUrl() { return repositoryUrl; }
    public void setRepositoryUrl(String repositoryUrl) { this.repositoryUrl = repositoryUrl; }

    public String getBranch() { return branch; }
    public void setBranch(String branch) { this.branch = branch; }

    public String getCommitHash() { return commitHash; }
    public void setCommitHash(String commitHash) { this.commitHash = commitHash; }

    public String getLanguage() { return language; }
    public void setLanguage(String language) { this.language = language; }

    public String getFramework() { return framework; }
    public void setFramework(String framework) { this.framework = framework; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public Integer getLinesOfCode() { return linesOfCode; }
    public void setLinesOfCode(Integer linesOfCode) { this.linesOfCode = linesOfCode; }

    public Double getTestCoverage() { return testCoverage; }
    public void setTestCoverage(Double testCoverage) { this.testCoverage = testCoverage; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<Build> getBuilds() { return builds; }
    public void setBuilds(Set<Build> builds) { this.builds = builds; }

    // Builder
    public static SourceCodeBuilder builder() { return new SourceCodeBuilder(); }

    public static class SourceCodeBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String designSpecId;
        private String digitalProductId;
        private SourceCodeStatus status = SourceCodeStatus.ACTIVE;
        private String repositoryUrl;
        private String branch = "main";
        private String commitHash;
        private String language;
        private String framework;
        private String version;
        private String owner;
        private Integer linesOfCode;
        private Double testCoverage;

        public SourceCodeBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public SourceCodeBuilder id(String id) { this.id = id; return this; }
        public SourceCodeBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public SourceCodeBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public SourceCodeBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public SourceCodeBuilder name(String name) { this.name = name; return this; }
        public SourceCodeBuilder description(String description) { this.description = description; return this; }
        public SourceCodeBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public SourceCodeBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public SourceCodeBuilder designSpecId(String designSpecId) { this.designSpecId = designSpecId; return this; }
        public SourceCodeBuilder digitalProductId(String digitalProductId) { this.digitalProductId = digitalProductId; return this; }
        public SourceCodeBuilder status(SourceCodeStatus status) { this.status = status; return this; }
        public SourceCodeBuilder repositoryUrl(String repositoryUrl) { this.repositoryUrl = repositoryUrl; return this; }
        public SourceCodeBuilder branch(String branch) { this.branch = branch; return this; }
        public SourceCodeBuilder commitHash(String commitHash) { this.commitHash = commitHash; return this; }
        public SourceCodeBuilder language(String language) { this.language = language; return this; }
        public SourceCodeBuilder framework(String framework) { this.framework = framework; return this; }
        public SourceCodeBuilder version(String version) { this.version = version; return this; }
        public SourceCodeBuilder owner(String owner) { this.owner = owner; return this; }
        public SourceCodeBuilder linesOfCode(Integer linesOfCode) { this.linesOfCode = linesOfCode; return this; }
        public SourceCodeBuilder testCoverage(Double testCoverage) { this.testCoverage = testCoverage; return this; }

        public SourceCode build() {
            return new SourceCode(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, designSpecId, digitalProductId, status, repositoryUrl, branch,
                    commitHash, language, framework, version, owner, linesOfCode, testCoverage);
        }
    }
}
