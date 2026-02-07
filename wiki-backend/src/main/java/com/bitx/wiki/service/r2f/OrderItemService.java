package com.bitx.wiki.service.r2f;

import com.bitx.wiki.model.business.r2f.OrderItem;
import com.bitx.wiki.model.business.enums.OrderItemStatus;
import com.bitx.wiki.repository.r2f.OrderItemRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Service for IT4IT OrderItem operations.
 * Provides workspace-scoped CRUD operations.
 */
@Service
@Transactional
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;

    public OrderItemService(OrderItemRepository orderItemRepository) {
        this.orderItemRepository = orderItemRepository;
    }

    public List<OrderItem> getAll(String workspaceId) {
        return orderItemRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<OrderItem> getById(String workspaceId, String id) {
        return orderItemRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<OrderItem> getByStatus(String workspaceId, OrderItemStatus status) {
        return orderItemRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public List<OrderItem> getByOrderId(String workspaceId, String orderId) {
        return orderItemRepository.findByWorkspaceIdAndOrderId(workspaceId, orderId);
    }

    public List<OrderItem> getByCatalogEntryId(String workspaceId, String catalogEntryId) {
        return orderItemRepository.findByWorkspaceIdAndCatalogEntryId(workspaceId, catalogEntryId);
    }

    public List<OrderItem> search(String workspaceId, String query) {
        return orderItemRepository.searchByQuery(workspaceId, query);
    }

    public OrderItem create(String workspaceId, OrderItem orderItem) {
        orderItem.setId(generateId());
        orderItem.setWorkspaceId(workspaceId);
        orderItem.setCreatedAt(LocalDateTime.now());
        orderItem.setUpdatedAt(LocalDateTime.now());
        if (orderItem.getStatus() == null) {
            orderItem.setStatus(OrderItemStatus.PENDING);
        }
        return orderItemRepository.save(orderItem);
    }

    public Optional<OrderItem> update(String workspaceId, String id, OrderItem updates) {
        return orderItemRepository.findByWorkspaceIdAndId(workspaceId, id)
                .map(existing -> {
                    if (updates.getName() != null) existing.setName(updates.getName());
                    if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
                    if (updates.getOrderId() != null) existing.setOrderId(updates.getOrderId());
                    if (updates.getCatalogEntryId() != null) existing.setCatalogEntryId(updates.getCatalogEntryId());
                    if (updates.getOfferId() != null) existing.setOfferId(updates.getOfferId());
                    if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
                    if (updates.getQuantity() != null) existing.setQuantity(updates.getQuantity());
                    if (updates.getUnitPrice() != null) existing.setUnitPrice(updates.getUnitPrice());
                    if (updates.getTotalPrice() != null) existing.setTotalPrice(updates.getTotalPrice());
                    if (updates.getCurrency() != null) existing.setCurrency(updates.getCurrency());
                    if (updates.getDiscountAmount() != null) existing.setDiscountAmount(updates.getDiscountAmount());
                    if (updates.getTaxAmount() != null) existing.setTaxAmount(updates.getTaxAmount());
                    if (updates.getLineNumber() != null) existing.setLineNumber(updates.getLineNumber());
                    if (updates.getConfiguration() != null) existing.setConfiguration(updates.getConfiguration());
                    if (updates.getNotes() != null) existing.setNotes(updates.getNotes());
                    if (updates.getTags() != null) existing.setTags(updates.getTags());
                    existing.setUpdatedAt(LocalDateTime.now());
                    existing.setUpdatedBy(updates.getUpdatedBy());
                    return orderItemRepository.save(existing);
                });
    }

    public boolean delete(String workspaceId, String id) {
        if (orderItemRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            orderItemRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", orderItemRepository.countByWorkspaceId(workspaceId));
        for (OrderItemStatus status : OrderItemStatus.values()) {
            stats.put(status.name().toLowerCase(), orderItemRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "OI-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
