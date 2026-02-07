package com.bitx.wiki.service.s2p;

import com.bitx.wiki.model.business.enums.ConceptualServiceStatus;
import com.bitx.wiki.model.business.s2p.ConceptualService;
import com.bitx.wiki.repository.WorkspaceRepository;
import com.bitx.wiki.repository.s2p.ConceptualServiceRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service for managing ConceptualService entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class ConceptualServiceService {

    private static final Logger log = LoggerFactory.getLogger(ConceptualServiceService.class);

    private final ConceptualServiceRepository conceptualServiceRepository;
    private final WorkspaceRepository workspaceRepository;

    public ConceptualServiceService(ConceptualServiceRepository conceptualServiceRepository, WorkspaceRepository workspaceRepository) {
        this.conceptualServiceRepository = conceptualServiceRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<ConceptualService> getAll(String workspaceId) {
        validateWorkspaceExists(workspaceId);
        return conceptualServiceRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<ConceptualService> getById(String workspaceId, String id) {
        validateWorkspaceExists(workspaceId);
        return conceptualServiceRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<ConceptualService> getByStatus(String workspaceId, ConceptualServiceStatus status) {
        validateWorkspaceExists(workspaceId);
        return conceptualServiceRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<ConceptualService> getByPortfolioId(String workspaceId, String portfolioId) {
        validateWorkspaceExists(workspaceId);
        return conceptualServiceRepository.findByWorkspaceIdAndPortfolioId(workspaceId, portfolioId);
    }

    @Transactional(readOnly = true)
    public List<ConceptualService> search(String workspaceId, String query) {
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return conceptualServiceRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public ConceptualService create(String workspaceId, ConceptualService service) {
        log.info("Creating conceptual service in workspace {}: {}", workspaceId, service.getName());
        validateWorkspaceExists(workspaceId);

        service.setWorkspaceId(workspaceId);

        if (service.getId() == null || service.getId().isEmpty()) {
            service.setId(generateId(workspaceId));
        } else {
            if (conceptualServiceRepository.existsByWorkspaceIdAndId(workspaceId, service.getId())) {
                throw new IllegalArgumentException("Conceptual Service with ID already exists: " + service.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        service.setCreatedAt(now);
        service.setUpdatedAt(now);

        if (service.getStatus() == null) {
            service.setStatus(ConceptualServiceStatus.CONCEPTUAL);
        }

        return conceptualServiceRepository.save(service);
    }

    @Transactional
    public ConceptualService update(String workspaceId, String id, ConceptualService updated) {
        log.info("Updating conceptual service {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        ConceptualService existing = conceptualServiceRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Conceptual Service not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setPortfolioId(updated.getPortfolioId());
        existing.setStatus(updated.getStatus());
        existing.setServiceType(updated.getServiceType());
        existing.setServiceCategory(updated.getServiceCategory());
        existing.setOwner(updated.getOwner());
        existing.setArchitect(updated.getArchitect());
        existing.setVersion(updated.getVersion());
        existing.setCapabilities(updated.getCapabilities());
        existing.setInterfaces(updated.getInterfaces());
        existing.setDependencies(updated.getDependencies());
        existing.setQualityAttributes(updated.getQualityAttributes());
        existing.setConstraints(updated.getConstraints());
        existing.setAssumptions(updated.getAssumptions());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());
        existing.setUpdatedBy(updated.getUpdatedBy());

        return conceptualServiceRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting conceptual service {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!conceptualServiceRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Conceptual Service not found: " + id);
        }

        conceptualServiceRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        validateWorkspaceExists(workspaceId);
        long total = conceptualServiceRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = conceptualServiceRepository.countByWorkspaceId(workspaceId);
        return String.format("CSVC-%03d", count + 1);
    }
}
