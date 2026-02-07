package com.bitx.wiki.model.business.s2p;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.ServicePortfolioStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;
import org.springframework.data.neo4j.core.schema.Relationship;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT ServicePortfolio - Collection of IT services.
 * Organizes conceptual services into a managed portfolio.
 */
@Node("ServicePortfolio")
public class ServicePortfolio extends WorkspaceScopedEntity {

    @Property("status")
    private ServicePortfolioStatus status;

    @Property("owner")
    private String owner;

    @Property("portfolioManager")
    private String portfolioManager;

    @Property("category")
    private String category;

    @Property("businessDomain")
    private String businessDomain;

    @Property("strategicAlignment")
    private String strategicAlignment;

    @Property("investmentProfile")
    private String investmentProfile;

    @Property("riskProfile")
    private String riskProfile;

    @Property("version")
    private String version;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    @Relationship(type = "CONTAINS_SERVICE", direction = Relationship.Direction.OUTGOING)
    private Set<ConceptualService> conceptualServices = new HashSet<>();

    public ServicePortfolio() {
        super();
    }

    public ServicePortfolio(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                            String workspaceId, String name, String description, String createdBy, String updatedBy,
                            ServicePortfolioStatus status, String owner, String portfolioManager, String category,
                            String businessDomain, String strategicAlignment, String investmentProfile,
                            String riskProfile, String version) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.status = status;
        this.owner = owner;
        this.portfolioManager = portfolioManager;
        this.category = category;
        this.businessDomain = businessDomain;
        this.strategicAlignment = strategicAlignment;
        this.investmentProfile = investmentProfile;
        this.riskProfile = riskProfile;
        this.version = version;
    }

    // Getters and Setters
    public ServicePortfolioStatus getStatus() { return status; }
    public void setStatus(ServicePortfolioStatus status) { this.status = status; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public String getPortfolioManager() { return portfolioManager; }
    public void setPortfolioManager(String portfolioManager) { this.portfolioManager = portfolioManager; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getBusinessDomain() { return businessDomain; }
    public void setBusinessDomain(String businessDomain) { this.businessDomain = businessDomain; }

    public String getStrategicAlignment() { return strategicAlignment; }
    public void setStrategicAlignment(String strategicAlignment) { this.strategicAlignment = strategicAlignment; }

    public String getInvestmentProfile() { return investmentProfile; }
    public void setInvestmentProfile(String investmentProfile) { this.investmentProfile = investmentProfile; }

    public String getRiskProfile() { return riskProfile; }
    public void setRiskProfile(String riskProfile) { this.riskProfile = riskProfile; }

    public String getVersion() { return version; }
    public void setVersion(String version) { this.version = version; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    public Set<ConceptualService> getConceptualServices() { return conceptualServices; }
    public void setConceptualServices(Set<ConceptualService> conceptualServices) { this.conceptualServices = conceptualServices; }

    // Builder
    public static ServicePortfolioBuilder builder() { return new ServicePortfolioBuilder(); }

    public static class ServicePortfolioBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private ServicePortfolioStatus status = ServicePortfolioStatus.DRAFT;
        private String owner;
        private String portfolioManager;
        private String category;
        private String businessDomain;
        private String strategicAlignment;
        private String investmentProfile;
        private String riskProfile;
        private String version = "1.0";

        public ServicePortfolioBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public ServicePortfolioBuilder id(String id) { this.id = id; return this; }
        public ServicePortfolioBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public ServicePortfolioBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public ServicePortfolioBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public ServicePortfolioBuilder name(String name) { this.name = name; return this; }
        public ServicePortfolioBuilder description(String description) { this.description = description; return this; }
        public ServicePortfolioBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public ServicePortfolioBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public ServicePortfolioBuilder status(ServicePortfolioStatus status) { this.status = status; return this; }
        public ServicePortfolioBuilder owner(String owner) { this.owner = owner; return this; }
        public ServicePortfolioBuilder portfolioManager(String portfolioManager) { this.portfolioManager = portfolioManager; return this; }
        public ServicePortfolioBuilder category(String category) { this.category = category; return this; }
        public ServicePortfolioBuilder businessDomain(String businessDomain) { this.businessDomain = businessDomain; return this; }
        public ServicePortfolioBuilder strategicAlignment(String strategicAlignment) { this.strategicAlignment = strategicAlignment; return this; }
        public ServicePortfolioBuilder investmentProfile(String investmentProfile) { this.investmentProfile = investmentProfile; return this; }
        public ServicePortfolioBuilder riskProfile(String riskProfile) { this.riskProfile = riskProfile; return this; }
        public ServicePortfolioBuilder version(String version) { this.version = version; return this; }

        public ServicePortfolio build() {
            return new ServicePortfolio(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, status, owner, portfolioManager, category, businessDomain,
                    strategicAlignment, investmentProfile, riskProfile, version);
        }
    }
}
