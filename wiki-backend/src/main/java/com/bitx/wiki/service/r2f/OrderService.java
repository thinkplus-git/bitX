package com.bitx.wiki.service.r2f;

import com.bitx.wiki.model.business.r2f.Order;
import com.bitx.wiki.model.business.enums.OrderStatus;
import com.bitx.wiki.repository.r2f.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Service for IT4IT Order operations.
 * Provides workspace-scoped CRUD operations.
 */
@Service
@Transactional
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> getAll(String workspaceId) {
        return orderRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<Order> getById(String workspaceId, String id) {
        return orderRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<Order> getByStatus(String workspaceId, OrderStatus status) {
        return orderRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public List<Order> getByCustomerId(String workspaceId, String customerId) {
        return orderRepository.findByWorkspaceIdAndCustomerId(workspaceId, customerId);
    }

    public Optional<Order> getByOrderNumber(String workspaceId, String orderNumber) {
        return orderRepository.findByWorkspaceIdAndOrderNumber(workspaceId, orderNumber);
    }

    public List<Order> search(String workspaceId, String query) {
        return orderRepository.searchByQuery(workspaceId, query);
    }

    public Order create(String workspaceId, Order order) {
        order.setId(generateId());
        order.setWorkspaceId(workspaceId);
        order.setCreatedAt(LocalDateTime.now());
        order.setUpdatedAt(LocalDateTime.now());
        order.setOrderDate(LocalDateTime.now());
        if (order.getOrderNumber() == null) {
            order.setOrderNumber(generateOrderNumber());
        }
        if (order.getStatus() == null) {
            order.setStatus(OrderStatus.PENDING);
        }
        return orderRepository.save(order);
    }

    public Optional<Order> update(String workspaceId, String id, Order updates) {
        return orderRepository.findByWorkspaceIdAndId(workspaceId, id)
                .map(existing -> {
                    if (updates.getName() != null) existing.setName(updates.getName());
                    if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
                    if (updates.getFulfillmentRequestId() != null) existing.setFulfillmentRequestId(updates.getFulfillmentRequestId());
                    if (updates.getCustomerId() != null) existing.setCustomerId(updates.getCustomerId());
                    if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
                    if (updates.getTotalAmount() != null) existing.setTotalAmount(updates.getTotalAmount());
                    if (updates.getCurrency() != null) existing.setCurrency(updates.getCurrency());
                    if (updates.getShippingAddress() != null) existing.setShippingAddress(updates.getShippingAddress());
                    if (updates.getBillingAddress() != null) existing.setBillingAddress(updates.getBillingAddress());
                    if (updates.getPaymentMethod() != null) existing.setPaymentMethod(updates.getPaymentMethod());
                    if (updates.getPaymentStatus() != null) existing.setPaymentStatus(updates.getPaymentStatus());
                    if (updates.getEstimatedDelivery() != null) existing.setEstimatedDelivery(updates.getEstimatedDelivery());
                    if (updates.getActualDelivery() != null) existing.setActualDelivery(updates.getActualDelivery());
                    if (updates.getNotes() != null) existing.setNotes(updates.getNotes());
                    if (updates.getTags() != null) existing.setTags(updates.getTags());
                    existing.setUpdatedAt(LocalDateTime.now());
                    existing.setUpdatedBy(updates.getUpdatedBy());
                    return orderRepository.save(existing);
                });
    }

    public boolean delete(String workspaceId, String id) {
        if (orderRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            orderRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", orderRepository.countByWorkspaceId(workspaceId));
        for (OrderStatus status : OrderStatus.values()) {
            stats.put(status.name().toLowerCase(), orderRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "ORD-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    private String generateOrderNumber() {
        return "ON-" + System.currentTimeMillis() + "-" + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
    }
}
