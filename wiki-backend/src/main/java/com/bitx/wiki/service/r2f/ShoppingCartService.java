package com.bitx.wiki.service.r2f;

import com.bitx.wiki.model.business.r2f.ShoppingCart;
import com.bitx.wiki.model.business.enums.ShoppingCartStatus;
import com.bitx.wiki.repository.r2f.ShoppingCartRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

/**
 * Service for IT4IT ShoppingCart operations.
 * Provides workspace-scoped CRUD operations.
 */
@Service
@Transactional
public class ShoppingCartService {

    private final ShoppingCartRepository shoppingCartRepository;

    public ShoppingCartService(ShoppingCartRepository shoppingCartRepository) {
        this.shoppingCartRepository = shoppingCartRepository;
    }

    public List<ShoppingCart> getAll(String workspaceId) {
        return shoppingCartRepository.findByWorkspaceId(workspaceId);
    }

    public Optional<ShoppingCart> getById(String workspaceId, String id) {
        return shoppingCartRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    public List<ShoppingCart> getByStatus(String workspaceId, ShoppingCartStatus status) {
        return shoppingCartRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    public Optional<ShoppingCart> getActiveCartByUserId(String workspaceId, String userId) {
        return shoppingCartRepository.findActiveCartByWorkspaceIdAndUserId(workspaceId, userId);
    }

    public List<ShoppingCart> getByUserId(String workspaceId, String userId) {
        return shoppingCartRepository.findByWorkspaceIdAndUserId(workspaceId, userId);
    }

    public ShoppingCart create(String workspaceId, ShoppingCart shoppingCart) {
        shoppingCart.setId(generateId());
        shoppingCart.setWorkspaceId(workspaceId);
        shoppingCart.setCreatedAt(LocalDateTime.now());
        shoppingCart.setUpdatedAt(LocalDateTime.now());
        shoppingCart.setLastActivityAt(LocalDateTime.now());
        if (shoppingCart.getStatus() == null) {
            shoppingCart.setStatus(ShoppingCartStatus.ACTIVE);
        }
        return shoppingCartRepository.save(shoppingCart);
    }

    public Optional<ShoppingCart> update(String workspaceId, String id, ShoppingCart updates) {
        return shoppingCartRepository.findByWorkspaceIdAndId(workspaceId, id)
                .map(existing -> {
                    if (updates.getName() != null) existing.setName(updates.getName());
                    if (updates.getDescription() != null) existing.setDescription(updates.getDescription());
                    if (updates.getUserId() != null) existing.setUserId(updates.getUserId());
                    if (updates.getStatus() != null) existing.setStatus(updates.getStatus());
                    if (updates.getSessionId() != null) existing.setSessionId(updates.getSessionId());
                    if (updates.getTotalItems() != null) existing.setTotalItems(updates.getTotalItems());
                    if (updates.getSubtotal() != null) existing.setSubtotal(updates.getSubtotal());
                    if (updates.getTaxTotal() != null) existing.setTaxTotal(updates.getTaxTotal());
                    if (updates.getDiscountTotal() != null) existing.setDiscountTotal(updates.getDiscountTotal());
                    if (updates.getGrandTotal() != null) existing.setGrandTotal(updates.getGrandTotal());
                    if (updates.getCurrency() != null) existing.setCurrency(updates.getCurrency());
                    if (updates.getExpiresAt() != null) existing.setExpiresAt(updates.getExpiresAt());
                    if (updates.getNotes() != null) existing.setNotes(updates.getNotes());
                    if (updates.getTags() != null) existing.setTags(updates.getTags());
                    existing.setLastActivityAt(LocalDateTime.now());
                    existing.setUpdatedAt(LocalDateTime.now());
                    existing.setUpdatedBy(updates.getUpdatedBy());
                    return shoppingCartRepository.save(existing);
                });
    }

    public boolean delete(String workspaceId, String id) {
        if (shoppingCartRepository.findByWorkspaceIdAndId(workspaceId, id).isPresent()) {
            shoppingCartRepository.deleteByWorkspaceIdAndId(workspaceId, id);
            return true;
        }
        return false;
    }

    public Map<String, Object> getStatistics(String workspaceId) {
        Map<String, Object> stats = new HashMap<>();
        stats.put("total", shoppingCartRepository.countByWorkspaceId(workspaceId));
        for (ShoppingCartStatus status : ShoppingCartStatus.values()) {
            stats.put(status.name().toLowerCase(), shoppingCartRepository.countByWorkspaceIdAndStatus(workspaceId, status));
        }
        return stats;
    }

    private String generateId() {
        return "CART-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }
}
