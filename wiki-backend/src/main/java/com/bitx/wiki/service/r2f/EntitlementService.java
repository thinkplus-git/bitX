package com.bitx.wiki.service.r2f;

import com.bitx.wiki.model.business.r2f.Entitlement;
import com.bitx.wiki.model.business.enums.EntitlementStatus;
import com.bitx.wiki.repository.r2f.EntitlementRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Service for IT4IT Entitlement operations.
 * Provides workspace-scoped CRUD operations.
 */
@Service
@Transactional
public class EntitlementService {

    private final EntitlementRepository entitlementRepository;

    public EntitlementService(EntitlementRepository entitlementRepository) {
        this.entitlementRepository = entitlementRepository;
    }

    public List<Entitlement> getAll(String workspaceId) {
        return entitlementRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<Entitlement> getById(String workspaceId, String id) {
        return entitlementRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<Entitlement> getByStatus(String workspaceId, EntitlementStatus status) {
        return entitlementRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public List<Entitlement> getByUserId(String workspaceId, String userId) {
        return entitlementRepository.findByWorkspaceIdAndUserId(workspaceId, userId);
    }

    public List<Entitlement> getBySubscriptionId(String workspaceId, String subscriptionId) {
        return entitlementRepository.findByWorkspaceIdAndSubscriptionId(workspaceId, subscriptionId);
    }

    public List<Entitlement> search(String workspaceId, String query) {
        return entitlementRepository.searchByQuery(workspaceId, query);
    }

    public Entitlement create(String workspaceId, Entitlement entitlement) {
        entitlement.setId(generateId());
        entitlement.setWorkspaceId(workspaceId);
        entitlement.setCreatedAt(LocalDateTime.now());
        entitlement.setUpdatedAt(LocalDateTime.now());
        entitlement.setGrantedAt(LocalDateTime.now());
        if (entitlement.getStatus() == null) {
            entitlement.setStatus(EntitlementStatus.PENDING);
        }
        return entitlementRepository.save(entitlement);
    }

    public Optional<Entitlement> update(String workspaceId, String id, Entitlement updates) {
        return entitlementRepository.findByWorkspaceIdAndId(workspaceId, id)
                .map(existing -> {
                    if (updates.getName() != null) existing.setName(updates.getName());
                    if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
                    if (updates.getSubscriptionId() != null) existing.setSubscriptionId(updates.getSubscriptionId());
                    if (updates.getUserId() != null) existing.setUserId(updates.getUserId());
                    if (updates.getOrganizationId() != null) existing.setOrganizationId(updates.getOrganizationId());
                    if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
                    if (updates.getEntitlementType() != null) existing.setEntitlementType(updates.getEntitlementType());
                    if (updates.getResourceType() != null) existing.setResourceType(updates.getResourceType());
                    if (updates.getResourceId() != null) existing.setResourceId(updates.getResourceId());
                    if (updates.getAccessLevel() != null) existing.setAccessLevel(updates.getAccessLevel());
                    if (updates.getQuota() != null) existing.setQuota(updates.getQuota());
                    if (updates.getUsedQuota() != null) existing.setUsedQuota(updates.getUsedQuota());
                    if (updates.getEffectiveDate() != null) existing.setEffectiveDate(updates.getEffectiveDate());
                    if (updates.getExpirationDate() != null) existing.setExpirationDate(updates.getExpirationDate());
                    if (updates.getRevokedBy() != null) existing.setRevokedBy(updates.getRevokedBy());
                    if (updates.getRevokedAt() != null) existing.setRevokedAt(updates.getRevokedAt());
                    if (updates.getNotes() != null) existing.setNotes(updates.getNotes());
                    if (updates.getTags() != null) existing.setTags(updates.getTags());
                    existing.setUpdatedAt(LocalDateTime.now());
                    existing.setUpdatedBy(updates.getUpdatedBy());
                    return entitlementRepository.save(existing);
                });
    }

    public boolean delete(String workspaceId, String id) {
        if (entitlementRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            entitlementRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", entitlementRepository.countByWorkspaceId(workspaceId));
        for (EntitlementStatus status : EntitlementStatus.values()) {
            stats.put(status.name().toLowerCase(), entitlementRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "ENTL-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
