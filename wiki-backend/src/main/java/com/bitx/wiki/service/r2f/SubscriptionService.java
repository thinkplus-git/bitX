package com.bitx.wiki.service.r2f;

import com.bitx.wiki.model.business.r2f.Subscription;
import com.bitx.wiki.model.business.enums.SubscriptionStatus;
import com.bitx.wiki.repository.r2f.SubscriptionRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Service for IT4IT Subscription operations.
 * Provides workspace-scoped CRUD operations.
 */
@Service
@Transactional
public class SubscriptionService {

    private final SubscriptionRepository subscriptionRepository;

    public SubscriptionService(SubscriptionRepository subscriptionRepository) {
        this.subscriptionRepository = subscriptionRepository;
    }

    public List<Subscription> getAll(String workspaceId) {
        return subscriptionRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<Subscription> getById(String workspaceId, String id) {
        return subscriptionRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<Subscription> getByStatus(String workspaceId, SubscriptionStatus status) {
        return subscriptionRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public List<Subscription> getByCustomerId(String workspaceId, String customerId) {
        return subscriptionRepository.findByWorkspaceIdAndCustomerId(workspaceId, customerId);
    }

    public List<Subscription> getByOfferId(String workspaceId, String offerId) {
        return subscriptionRepository.findByWorkspaceIdAndOfferId(workspaceId, offerId);
    }

    public List<Subscription> search(String workspaceId, String query) {
        return subscriptionRepository.searchByQuery(workspaceId, query);
    }

    public Subscription create(String workspaceId, Subscription subscription) {
        subscription.setId(generateId());
        subscription.setWorkspaceId(workspaceId);
        subscription.setCreatedAt(LocalDateTime.now());
        subscription.setUpdatedAt(LocalDateTime.now());
        if (subscription.getStatus() == null) {
            subscription.setStatus(SubscriptionStatus.PENDING);
        }
        return subscriptionRepository.save(subscription);
    }

    public Optional<Subscription> update(String workspaceId, String id, Subscription updates) {
        return subscriptionRepository.findByWorkspaceIdAndId(workspaceId, id)
                .map(existing -> {
                    if (updates.getName() != null) existing.setName(updates.getName());
                    if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
                    if (updates.getOfferId() != null) existing.setOfferId(updates.getOfferId());
                    if (updates.getCatalogEntryId() != null) existing.setCatalogEntryId(updates.getCatalogEntryId());
                    if (updates.getCustomerId() != null) existing.setCustomerId(updates.getCustomerId());
                    if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
                    if (updates.getQuantity() != null) existing.setQuantity(updates.getQuantity());
                    if (updates.getStartDate() != null) existing.setStartDate(updates.getStartDate());
                    if (updates.getEndDate() != null) existing.setEndDate(updates.getEndDate());
                    if (updates.getRenewalDate() != null) existing.setRenewalDate(updates.getRenewalDate());
                    if (updates.getAutoRenew() != null) existing.setAutoRenew(updates.getAutoRenew());
                    if (updates.getBillingPeriod() != null) existing.setBillingPeriod(updates.getBillingPeriod());
                    if (updates.getCurrentBillingAmount() != null) existing.setCurrentBillingAmount(updates.getCurrentBillingAmount());
                    if (updates.getCurrency() != null) existing.setCurrency(updates.getCurrency());
                    if (updates.getLastBilledAt() != null) existing.setLastBilledAt(updates.getLastBilledAt());
                    if (updates.getNextBillingAt() != null) existing.setNextBillingAt(updates.getNextBillingAt());
                    if (updates.getAccountManager() != null) existing.setAccountManager(updates.getAccountManager());
                    if (updates.getContractNumber() != null) existing.setContractNumber(updates.getContractNumber());
                    if (updates.getTags() != null) existing.setTags(updates.getTags());
                    existing.setUpdatedAt(LocalDateTime.now());
                    existing.setUpdatedBy(updates.getUpdatedBy());
                    return subscriptionRepository.save(existing);
                });
    }

    public boolean delete(String workspaceId, String id) {
        if (subscriptionRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            subscriptionRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", subscriptionRepository.countByWorkspaceId(workspaceId));
        for (SubscriptionStatus status : SubscriptionStatus.values()) {
            stats.put(status.name().toLowerCase(), subscriptionRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "SUB-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
