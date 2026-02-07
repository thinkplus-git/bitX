package com.bitx.wiki.service.r2f;

import com.bitx.wiki.model.business.r2f.Offer;
import com.bitx.wiki.model.business.enums.OfferStatus;
import com.bitx.wiki.repository.r2f.OfferRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Service for IT4IT Offer operations.
 * Provides workspace-scoped CRUD operations.
 */
@Service
@Transactional
public class OfferService {

    private final OfferRepository offerRepository;

    public OfferService(OfferRepository offerRepository) {
        this.offerRepository = offerRepository;
    }

    public List<Offer> getAll(String workspaceId) {
        return offerRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<Offer> getById(String workspaceId, String id) {
        return offerRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<Offer> getByStatus(String workspaceId, OfferStatus status) {
        return offerRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public List<Offer> getByCatalogEntryId(String workspaceId, String catalogEntryId) {
        return offerRepository.findByWorkspaceIdAndCatalogEntryId(workspaceId, catalogEntryId);
    }

    public List<Offer> search(String workspaceId, String query) {
        return offerRepository.searchByQuery(workspaceId, query);
    }

    public Offer create(String workspaceId, Offer offer) {
        offer.setId(generateId());
        offer.setWorkspaceId(workspaceId);
        offer.setCreatedAt(LocalDateTime.now());
        offer.setUpdatedAt(LocalDateTime.now());
        if (offer.getStatus() == null) {
            offer.setStatus(OfferStatus.DRAFT);
        }
        return offerRepository.save(offer);
    }

    public Optional<Offer> update(String workspaceId, String id, Offer updates) {
        return offerRepository.findByWorkspaceIdAndId(workspaceId, id)
                .map(existing -> {
                    if (updates.getName() != null) existing.setName(updates.getName());
                    if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
                    if (updates.getCatalogEntryId() != null) existing.setCatalogEntryId(updates.getCatalogEntryId());
                    if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
                    if (updates.getOfferType() != null) existing.setOfferType(updates.getOfferType());
                    if (updates.getPrice() != null) existing.setPrice(updates.getPrice());
                    if (updates.getCurrency() != null) existing.setCurrency(updates.getCurrency());
                    if (updates.getBillingPeriod() != null) existing.setBillingPeriod(updates.getBillingPeriod());
                    if (updates.getContractTermMonths() != null) existing.setContractTermMonths(updates.getContractTermMonths());
                    if (updates.getSetupFee() != null) existing.setSetupFee(updates.getSetupFee());
                    if (updates.getDiscountPercent() != null) existing.setDiscountPercent(updates.getDiscountPercent());
                    if (updates.getEffectiveDate() != null) existing.setEffectiveDate(updates.getEffectiveDate());
                    if (updates.getExpirationDate() != null) existing.setExpirationDate(updates.getExpirationDate());
                    if (updates.getMinQuantity() != null) existing.setMinQuantity(updates.getMinQuantity());
                    if (updates.getMaxQuantity() != null) existing.setMaxQuantity(updates.getMaxQuantity());
                    if (updates.getTermsAndConditions() != null) existing.setTermsAndConditions(updates.getTermsAndConditions());
                    if (updates.getTags() != null) existing.setTags(updates.getTags());
                    existing.setUpdatedAt(LocalDateTime.now());
                    existing.setUpdatedBy(updates.getUpdatedBy());
                    return offerRepository.save(existing);
                });
    }

    public boolean delete(String workspaceId, String id) {
        if (offerRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            offerRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", offerRepository.countByWorkspaceId(workspaceId));
        for (OfferStatus status : OfferStatus.values()) {
            stats.put(status.name().toLowerCase(), offerRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "OFR-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
