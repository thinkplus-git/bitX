package com.bitx.wiki.service.r2f;

import com.bitx.wiki.model.business.r2f.ServiceCatalog;
import com.bitx.wiki.model.business.enums.ServiceCatalogStatus;
import com.bitx.wiki.repository.r2f.ServiceCatalogRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Service for IT4IT ServiceCatalog operations.
 * Provides workspace-scoped CRUD operations.
 */
@Service
@Transactional
public class ServiceCatalogService {

    private final ServiceCatalogRepository serviceCatalogRepository;

    public ServiceCatalogService(ServiceCatalogRepository serviceCatalogRepository) {
        this.serviceCatalogRepository = serviceCatalogRepository;
    }

    public List<ServiceCatalog> getAll(String workspaceId) {
        return serviceCatalogRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<ServiceCatalog> getById(String workspaceId, String id) {
        return serviceCatalogRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<ServiceCatalog> getByStatus(String workspaceId, ServiceCatalogStatus status) {
        return serviceCatalogRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public List<ServiceCatalog> search(String workspaceId, String query) {
        return serviceCatalogRepository.searchByQuery(workspaceId, query);
    }

    public ServiceCatalog create(String workspaceId, ServiceCatalog serviceCatalog) {
        serviceCatalog.setId(generateId());
        serviceCatalog.setWorkspaceId(workspaceId);
        serviceCatalog.setCreatedAt(LocalDateTime.now());
        serviceCatalog.setUpdatedAt(LocalDateTime.now());
        if (serviceCatalog.getStatus() == null) {
            serviceCatalog.setStatus(ServiceCatalogStatus.DRAFT);
        }
        return serviceCatalogRepository.save(serviceCatalog);
    }

    public Optional<ServiceCatalog> update(String workspaceId, String id, ServiceCatalog updates) {
        return serviceCatalogRepository.findByWorkspaceIdAndId(workspaceId, id)
                .map(existing -> {
                    if (updates.getName() != null) existing.setName(updates.getName());
                    if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
                    if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
                    if (updates.getVersion() != null) existing.setVersion(updates.getVersion());
                    if (updates.getOwner() != null) existing.setOwner(updates.getOwner());
                    if (updates.getPublishedAt() != null) existing.setPublishedAt(updates.getPublishedAt());
                    if (updates.getEffectiveDate() != null) existing.setEffectiveDate(updates.getEffectiveDate());
                    if (updates.getExpirationDate() != null) existing.setExpirationDate(updates.getExpirationDate());
                    if (updates.getAudience() != null) existing.setAudience(updates.getAudience());
                    if (updates.getCategory() != null) existing.setCategory(updates.getCategory());
                    if (updates.getTags() != null) existing.setTags(updates.getTags());
                    existing.setUpdatedAt(LocalDateTime.now());
                    existing.setUpdatedBy(updates.getUpdatedBy());
                    return serviceCatalogRepository.save(existing);
                });
    }

    public boolean delete(String workspaceId, String id) {
        if (serviceCatalogRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            serviceCatalogRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", serviceCatalogRepository.countByWorkspaceId(workspaceId));
        for (ServiceCatalogStatus status : ServiceCatalogStatus.values()) {
            stats.put(status.name().toLowerCase(), serviceCatalogRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "CAT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
