package com.bitx.wiki.service.r2f;

import com.bitx.wiki.model.business.r2f.UsageRecord;
import com.bitx.wiki.model.business.enums.UsageRecordStatus;
import com.bitx.wiki.repository.r2f.UsageRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Service for IT4IT UsageRecord operations.
 * Provides workspace-scoped CRUD operations.
 */
@Service
@Transactional
public class UsageRecordService {

    private final UsageRecordRepository usageRecordRepository;

    public UsageRecordService(UsageRecordRepository usageRecordRepository) {
        this.usageRecordRepository = usageRecordRepository;
    }

    public List<UsageRecord> getAll(String workspaceId) {
        return usageRecordRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<UsageRecord> getById(String workspaceId, String id) {
        return usageRecordRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<UsageRecord> getByStatus(String workspaceId, UsageRecordStatus status) {
        return usageRecordRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public List<UsageRecord> getBySubscriptionId(String workspaceId, String subscriptionId) {
        return usageRecordRepository.findByWorkspaceIdAndSubscriptionId(workspaceId, subscriptionId);
    }

    public List<UsageRecord> getByUserId(String workspaceId, String userId) {
        return usageRecordRepository.findByWorkspaceIdAndUserId(workspaceId, userId);
    }

    public List<UsageRecord> getByPeriod(String workspaceId, LocalDateTime startDate, LocalDateTime endDate) {
        return usageRecordRepository.findByWorkspaceIdAndPeriod(workspaceId, startDate, endDate);
    }

    public UsageRecord create(String workspaceId, UsageRecord usageRecord) {
        usageRecord.setId(generateId());
        usageRecord.setWorkspaceId(workspaceId);
        usageRecord.setCreatedAt(LocalDateTime.now());
        usageRecord.setUpdatedAt(LocalDateTime.now());
        usageRecord.setRecordedAt(LocalDateTime.now());
        if (usageRecord.getStatus() == null) {
            usageRecord.setStatus(UsageRecordStatus.RECORDED);
        }
        return usageRecordRepository.save(usageRecord);
    }

    public Optional<UsageRecord> update(String workspaceId, String id, UsageRecord updates) {
        return usageRecordRepository.findByWorkspaceIdAndId(workspaceId, id)
                .map(existing -> {
                    if (updates.getName() != null) existing.setName(updates.getName());
                    if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
                    if (updates.getSubscriptionId() != null) existing.setSubscriptionId(updates.getSubscriptionId());
                    if (updates.getEntitlementId() != null) existing.setEntitlementId(updates.getEntitlementId());
                    if (updates.getUserId() != null) existing.setUserId(updates.getUserId());
                    if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
                    if (updates.getUsageType() != null) existing.setUsageType(updates.getUsageType());
                    if (updates.getResourceType() != null) existing.setResourceType(updates.getResourceType());
                    if (updates.getResourceId() != null) existing.setResourceId(updates.getResourceId());
                    if (updates.getQuantity() != null) existing.setQuantity(updates.getQuantity());
                    if (updates.getUnit() != null) existing.setUnit(updates.getUnit());
                    if (updates.getUnitCost() != null) existing.setUnitCost(updates.getUnitCost());
                    if (updates.getTotalCost() != null) existing.setTotalCost(updates.getTotalCost());
                    if (updates.getCurrency() != null) existing.setCurrency(updates.getCurrency());
                    if (updates.getPeriodStart() != null) existing.setPeriodStart(updates.getPeriodStart());
                    if (updates.getPeriodEnd() != null) existing.setPeriodEnd(updates.getPeriodEnd());
                    if (updates.getBilledAt() != null) existing.setBilledAt(updates.getBilledAt());
                    if (updates.getInvoiceId() != null) existing.setInvoiceId(updates.getInvoiceId());
                    if (updates.getMetadata() != null) existing.setMetadata(updates.getMetadata());
                    if (updates.getTags() != null) existing.setTags(updates.getTags());
                    existing.setUpdatedAt(LocalDateTime.now());
                    existing.setUpdatedBy(updates.getUpdatedBy());
                    return usageRecordRepository.save(existing);
                });
    }

    public boolean delete(String workspaceId, String id) {
        if (usageRecordRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            usageRecordRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", usageRecordRepository.countByWorkspaceId(workspaceId));
        for (UsageRecordStatus status : UsageRecordStatus.values()) {
            stats.put(status.name().toLowerCase(), usageRecordRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "USG-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
