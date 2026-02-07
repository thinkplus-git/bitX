package com.bitx.wiki.service.r2f;

import com.bitx.wiki.model.business.r2f.FulfillmentRequest;
import com.bitx.wiki.model.business.enums.FulfillmentRequestStatus;
import com.bitx.wiki.repository.r2f.FulfillmentRequestRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Service for IT4IT FulfillmentRequest operations.
 * Provides workspace-scoped CRUD operations.
 */
@Service
@Transactional
public class FulfillmentRequestService {

    private final FulfillmentRequestRepository fulfillmentRequestRepository;

    public FulfillmentRequestService(FulfillmentRequestRepository fulfillmentRequestRepository) {
        this.fulfillmentRequestRepository = fulfillmentRequestRepository;
    }

    public List<FulfillmentRequest> getAll(String workspaceId) {
        return fulfillmentRequestRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<FulfillmentRequest> getById(String workspaceId, String id) {
        return fulfillmentRequestRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<FulfillmentRequest> getByStatus(String workspaceId, FulfillmentRequestStatus status) {
        return fulfillmentRequestRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public List<FulfillmentRequest> getByRequesterId(String workspaceId, String requesterId) {
        return fulfillmentRequestRepository.findByWorkspaceIdAndRequesterId(workspaceId, requesterId);
    }

    public List<FulfillmentRequest> getByCatalogEntryId(String workspaceId, String catalogEntryId) {
        return fulfillmentRequestRepository.findByWorkspaceIdAndCatalogEntryId(workspaceId, catalogEntryId);
    }

    public List<FulfillmentRequest> search(String workspaceId, String query) {
        return fulfillmentRequestRepository.searchByQuery(workspaceId, query);
    }

    public FulfillmentRequest create(String workspaceId, FulfillmentRequest fulfillmentRequest) {
        fulfillmentRequest.setId(generateId());
        fulfillmentRequest.setWorkspaceId(workspaceId);
        fulfillmentRequest.setCreatedAt(LocalDateTime.now());
        fulfillmentRequest.setUpdatedAt(LocalDateTime.now());
        fulfillmentRequest.setSubmittedAt(LocalDateTime.now());
        if (fulfillmentRequest.getStatus() == null) {
            fulfillmentRequest.setStatus(FulfillmentRequestStatus.SUBMITTED);
        }
        return fulfillmentRequestRepository.save(fulfillmentRequest);
    }

    public Optional<FulfillmentRequest> update(String workspaceId, String id, FulfillmentRequest updates) {
        return fulfillmentRequestRepository.findByWorkspaceIdAndId(workspaceId, id)
                .map(existing -> {
                    if (updates.getName() != null) existing.setName(updates.getName());
                    if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
                    if (updates.getSubscriptionId() != null) existing.setSubscriptionId(updates.getSubscriptionId());
                    if (updates.getCatalogEntryId() != null) existing.setCatalogEntryId(updates.getCatalogEntryId());
                    if (updates.getRequesterId() != null) existing.setRequesterId(updates.getRequesterId());
                    if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
                    if (updates.getPriority() != null) existing.setPriority(updates.getPriority());
                    if (updates.getRequestType() != null) existing.setRequestType(updates.getRequestType());
                    if (updates.getApprovedAt() != null) existing.setApprovedAt(updates.getApprovedAt());
                    if (updates.getApprovedBy() != null) existing.setApprovedBy(updates.getApprovedBy());
                    if (updates.getFulfilledAt() != null) existing.setFulfilledAt(updates.getFulfilledAt());
                    if (updates.getFulfilledBy() != null) existing.setFulfilledBy(updates.getFulfilledBy());
                    if (updates.getExpectedDelivery() != null) existing.setExpectedDelivery(updates.getExpectedDelivery());
                    if (updates.getActualDelivery() != null) existing.setActualDelivery(updates.getActualDelivery());
                    if (updates.getJustification() != null) existing.setJustification(updates.getJustification());
                    if (updates.getComments() != null) existing.setComments(updates.getComments());
                    if (updates.getTags() != null) existing.setTags(updates.getTags());
                    existing.setUpdatedAt(LocalDateTime.now());
                    existing.setUpdatedBy(updates.getUpdatedBy());
                    return fulfillmentRequestRepository.save(existing);
                });
    }

    public boolean delete(String workspaceId, String id) {
        if (fulfillmentRequestRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            fulfillmentRequestRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", fulfillmentRequestRepository.countByWorkspaceId(workspaceId));
        for (FulfillmentRequestStatus status : FulfillmentRequestStatus.values()) {
            stats.put(status.name().toLowerCase(), fulfillmentRequestRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "FR-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
