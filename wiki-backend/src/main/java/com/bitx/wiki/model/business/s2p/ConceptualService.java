package com.bitx.wiki.model.business.s2p;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.ConceptualServiceStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT ConceptualService - Blueprint for a service.
 * Abstract definition that becomes LogicalService when implemented.
 */
@Node("ConceptualService")
public class ConceptualService extends WorkspaceScopedEntity {

    @Property("portfolioId")
    private String portfolioId;

    @Property("status")
    private ConceptualServiceStatus status;

    @Property("serviceType")
    private String serviceType;

    @Property("serviceCategory")
    private String serviceCategory;

    @Property("owner")
    private String owner;

    @Property("architect")
    private String architect;

    @Property("version")
    private String version;

    @Property("capabilities")
    private String capabilities;

    @Property("interfaces")
    private String interfaces;

    @Property("dependencies")
    private String dependencies;

    @Property("qualityAttributes")
    private String qualityAttributes;

    @Property("constraints")
    private String constraints;

    @Property("assumptions")
    private String assumptions;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "HAS_CONTRACT", direction = Relationship.Direction.OUTGOING)
    private Set<ServiceContract> contracts = new HashSet<>();

    public ConceptualService() {
        super();
    }

    public ConceptualService(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                             String workspaceId, String name, String description, String createdBy, String updatedBy,
                             String portfolioId, ConceptualServiceStatus status, String serviceType,
                             String serviceCategory, String owner, String architect, String version,
                             String capabilities, String interfaces, String dependencies,
                             String qualityAttributes, String constraints, String assumptions) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.portfolioId = portfolioId;
        this.status = status;
        this.serviceType = serviceType;
        this.serviceCategory = serviceCategory;
        this.owner = owner;
        this.architect = architect;
        this.version = version;
        this.capabilities = capabilities;
        this.interfaces = interfaces;
        this.dependencies = dependencies;
        this.qualityAttributes = qualityAttributes;
        this.constraints = constraints;
        this.assumptions = assumptions;
    }

    // Getters and Setters
    public String getPortfolioId() { return portfolioId; }
    public void setPortfolioId(String portfolioId) { this.portfolioId = portfolioId; }

    public ConceptualServiceStatus getStatus() { return status; }
    public void setStatus(ConceptualServiceStatus status) { this.status = status; }

    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }

    public String getServiceCategory() { return serviceCategory; }
    public void setServiceCategory(String serviceCategory) { this.serviceCategory = serviceCategory; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public String getArchitect() { return architect; }
    public void setArchitect(String architect) { this.architect = architect; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public String getCapabilities() { return capabilities; }
    public void setCapabilities(String capabilities) { this.capabilities = capabilities; }

    public String getInterfaces() { return interfaces; }
    public void setInterfaces(String interfaces) { this.interfaces = interfaces; }

    public String getDependencies() { return dependencies; }
    public void setDependencies(String dependencies) { this.dependencies = dependencies; }

    public String getQualityAttributes() { return qualityAttributes; }
    public void setQualityAttributes(String qualityAttributes) { this.qualityAttributes = qualityAttributes; }

    public String getConstraints() { return constraints; }
    public void setConstraints(String constraints) { this.constraints = constraints; }

    public String getAssumptions() { return assumptions; }
    public void setAssumptions(String assumptions) { this.assumptions = assumptions; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<ServiceContract> getContracts() { return contracts; }
    public void setContracts(Set<ServiceContract> contracts) { this.contracts = contracts; }

    // Builder
    public static ConceptualServiceBuilder builder() { return new ConceptualServiceBuilder(); }

    public static class ConceptualServiceBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String portfolioId;
        private ConceptualServiceStatus status = ConceptualServiceStatus.CONCEPTUAL;
        private String serviceType;
        private String serviceCategory;
        private String owner;
        private String architect;
        private String version = "1.0";
        private String capabilities;
        private String interfaces;
        private String dependencies;
        private String qualityAttributes;
        private String constraints;
        private String assumptions;

        public ConceptualServiceBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public ConceptualServiceBuilder id(String id) { this.id = id; return this; }
        public ConceptualServiceBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ConceptualServiceBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public ConceptualServiceBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public ConceptualServiceBuilder name(String name) { this.name = name; return this; }
        public ConceptualServiceBuilder description(String description) { this.description = description; return this; }
        public ConceptualServiceBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public ConceptualServiceBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public ConceptualServiceBuilder portfolioId(String portfolioId) { this.portfolioId = portfolioId; return this; }
        public ConceptualServiceBuilder status(ConceptualServiceStatus status) { this.status = status; return this; }
        public ConceptualServiceBuilder serviceType(String serviceType) { this.serviceType = serviceType; return this; }
        public ConceptualServiceBuilder serviceCategory(String serviceCategory) { this.serviceCategory = serviceCategory; return this; }
        public ConceptualServiceBuilder owner(String owner) { this.owner = owner; return this; }
        public ConceptualServiceBuilder architect(String architect) { this.architect = architect; return this; }
        public ConceptualServiceBuilder version(String version) { this.version = version; return this; }
        public ConceptualServiceBuilder capabilities(String capabilities) { this.capabilities = capabilities; return this; }
        public ConceptualServiceBuilder interfaces(String interfaces) { this.interfaces = interfaces; return this; }
        public ConceptualServiceBuilder dependencies(String dependencies) { this.dependencies = dependencies; return this; }
        public ConceptualServiceBuilder qualityAttributes(String qualityAttributes) { this.qualityAttributes = qualityAttributes; return this; }
        public ConceptualServiceBuilder constraints(String constraints) { this.constraints = constraints; return this; }
        public ConceptualServiceBuilder assumptions(String assumptions) { this.assumptions = assumptions; return this; }

        public ConceptualService build() {
            return new ConceptualService(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, portfolioId, status, serviceType, serviceCategory, owner, architect,
                    version, capabilities, interfaces, dependencies, qualityAttributes, constraints, assumptions);
        }
    }
}
