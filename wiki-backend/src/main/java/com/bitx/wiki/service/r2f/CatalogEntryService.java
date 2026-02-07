package com.bitx.wiki.service.r2f;

import com.bitx.wiki.model.business.r2f.CatalogEntry;
import com.bitx.wiki.model.business.enums.CatalogEntryStatus;
import com.bitx.wiki.repository.r2f.CatalogEntryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Service for IT4IT CatalogEntry operations.
 * Provides workspace-scoped CRUD operations.
 */
@Service
@Transactional
public class CatalogEntryService {

    private final CatalogEntryRepository catalogEntryRepository;

    public CatalogEntryService(CatalogEntryRepository catalogEntryRepository) {
        this.catalogEntryRepository = catalogEntryRepository;
    }

    public List<CatalogEntry> getAll(String workspaceId) {
        return catalogEntryRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<CatalogEntry> getById(String workspaceId, String id) {
        return catalogEntryRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<CatalogEntry> getByStatus(String workspaceId, CatalogEntryStatus status) {
        return catalogEntryRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public List<CatalogEntry> getByCatalogId(String workspaceId, String catalogId) {
        return catalogEntryRepository.findByWorkspaceIdAndCatalogId(workspaceId, catalogId);
    }

    public List<CatalogEntry> getByCategory(String workspaceId, String category) {
        return catalogEntryRepository.findByWorkspaceIdAndCategory(workspaceId, category);
    }

    public List<CatalogEntry> getFeatured(String workspaceId) {
        return catalogEntryRepository.findFeaturedByWorkspaceId(workspaceId);
    }

    public List<CatalogEntry> search(String workspaceId, String query) {
        return catalogEntryRepository.searchByQuery(workspaceId, query);
    }

    public CatalogEntry create(String workspaceId, CatalogEntry catalogEntry) {
        catalogEntry.setId(generateId());
        catalogEntry.setWorkspaceId(workspaceId);
        catalogEntry.setCreatedAt(LocalDateTime.now());
        catalogEntry.setUpdatedAt(LocalDateTime.now());
        if (catalogEntry.getStatus() == null) {
            catalogEntry.setStatus(CatalogEntryStatus.DRAFT);
        }
        return catalogEntryRepository.save(catalogEntry);
    }

    public Optional<CatalogEntry> update(String workspaceId, String id, CatalogEntry updates) {
        return catalogEntryRepository.findByWorkspaceIdAndId(workspaceId, id)
                .map(existing -> {
                    if (updates.getName() != null) existing.setName(updates.getName());
                    if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
                    if (updates.getCatalogId() != null) existing.setCatalogId(updates.getCatalogId());
                    if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
                    if (updates.getCategory() != null) existing.setCategory(updates.getCategory());
                    if (updates.getSubcategory() != null) existing.setSubcategory(updates.getSubcategory());
                    if (updates.getServiceType() != null) existing.setServiceType(updates.getServiceType());
                    if (updates.getIcon() != null) existing.setIcon(updates.getIcon());
                    if (updates.getImageUrl() != null) existing.setImageUrl(updates.getImageUrl());
                    if (updates.getDocumentationUrl() != null) existing.setDocumentationUrl(updates.getDocumentationUrl());
                    if (updates.getSlaLevel() != null) existing.setSlaLevel(updates.getSlaLevel());
                    if (updates.getDeliveryTime() != null) existing.setDeliveryTime(updates.getDeliveryTime());
                    if (updates.getSupportLevel() != null) existing.setSupportLevel(updates.getSupportLevel());
                    if (updates.getFeatured() != null) existing.setFeatured(updates.getFeatured());
                    if (updates.getSortOrder() != null) existing.setSortOrder(updates.getSortOrder());
                    if (updates.getTags() != null) existing.setTags(updates.getTags());
                    existing.setUpdatedAt(LocalDateTime.now());
                    existing.setUpdatedBy(updates.getUpdatedBy());
                    return catalogEntryRepository.save(existing);
                });
    }

    public boolean delete(String workspaceId, String id) {
        if (catalogEntryRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            catalogEntryRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", catalogEntryRepository.countByWorkspaceId(workspaceId));
        for (CatalogEntryStatus status : CatalogEntryStatus.values()) {
            stats.put(status.name().toLowerCase(), catalogEntryRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "ENT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
