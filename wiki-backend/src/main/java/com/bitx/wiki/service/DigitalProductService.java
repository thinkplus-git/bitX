package com.bitx.wiki.service;

import com.bitx.wiki.model.business.enums.DigitalProductStatus;
import com.bitx.wiki.model.business.r2d.DigitalProduct;
import com.bitx.wiki.repository.DigitalProductRepository;
import com.bitx.wiki.repository.WorkspaceRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service for managing Digital Product entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class DigitalProductService {

    private static final Logger log = LoggerFactory.getLogger(DigitalProductService.class);

    private final DigitalProductRepository digitalProductRepository;
    private final WorkspaceRepository workspaceRepository;

    public DigitalProductService(DigitalProductRepository digitalProductRepository,
                                  WorkspaceRepository workspaceRepository) {
        this.digitalProductRepository = digitalProductRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<DigitalProduct> getAllDigitalProducts(String workspaceId) {
        log.debug("Fetching all digital products for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return digitalProductRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<DigitalProduct> getDigitalProductById(String workspaceId, String id) {
        log.debug("Fetching digital product {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return digitalProductRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<DigitalProduct> getDigitalProductsByStatus(String workspaceId, DigitalProductStatus status) {
        log.debug("Fetching digital products by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return digitalProductRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<DigitalProduct> searchDigitalProducts(String workspaceId, String query) {
        log.debug("Searching digital products with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return digitalProductRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public DigitalProduct createDigitalProduct(String workspaceId, DigitalProduct digitalProduct) {
        log.info("Creating digital product in workspace {}: {}", workspaceId, digitalProduct.getName());
        validateWorkspaceExists(workspaceId);

        digitalProduct.setWorkspaceId(workspaceId);

        if (digitalProduct.getId() == null || digitalProduct.getId().isEmpty()) {
            digitalProduct.setId(generateDigitalProductId(workspaceId));
        } else {
            if (digitalProductRepository.existsByWorkspaceIdAndId(workspaceId, digitalProduct.getId())) {
                throw new IllegalArgumentException("Digital product with ID already exists: " + digitalProduct.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        digitalProduct.setCreatedAt(now);
        digitalProduct.setUpdatedAt(now);

        if (digitalProduct.getStatus() == null) {
            digitalProduct.setStatus(DigitalProductStatus.CONCEPTUAL);
        }

        return digitalProductRepository.save(digitalProduct);
    }

    @Transactional
    public DigitalProduct updateDigitalProduct(String workspaceId, String id, DigitalProduct updatedProduct) {
        log.info("Updating digital product {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        DigitalProduct existing = digitalProductRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Digital product not found: " + id));

        existing.setName(updatedProduct.getName());
        existing.setDescription(updatedProduct.getDescription());
        existing.setVersion(updatedProduct.getVersion());
        existing.setStatus(updatedProduct.getStatus());
        existing.setOwner(updatedProduct.getOwner());
        existing.setProductManager(updatedProduct.getProductManager());
        existing.setValueStreamId(updatedProduct.getValueStreamId());
        existing.setTags(updatedProduct.getTags());
        existing.setUpdatedAt(LocalDateTime.now());

        return digitalProductRepository.save(existing);
    }

    @Transactional
    public void deleteDigitalProduct(String workspaceId, String id) {
        log.info("Deleting digital product {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!digitalProductRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Digital product not found: " + id);
        }

        digitalProductRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching digital product statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = digitalProductRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateDigitalProductId(String workspaceId) {
        long count = digitalProductRepository.countByWorkspaceId(workspaceId);
        return String.format("DP-%03d", count + 1);
    }
}
