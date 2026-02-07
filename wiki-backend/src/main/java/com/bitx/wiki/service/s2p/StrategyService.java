package com.bitx.wiki.service.s2p;

import com.bitx.wiki.model.business.enums.StrategyStatus;
import com.bitx.wiki.model.business.s2p.Strategy;
import com.bitx.wiki.repository.WorkspaceRepository;
import com.bitx.wiki.repository.s2p.StrategyRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service for managing Strategy entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class StrategyService {

    private static final Logger log = LoggerFactory.getLogger(StrategyService.class);

    private final StrategyRepository strategyRepository;
    private final WorkspaceRepository workspaceRepository;

    public StrategyService(StrategyRepository strategyRepository, WorkspaceRepository workspaceRepository) {
        this.strategyRepository = strategyRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<Strategy> getAll(String workspaceId) {
        log.debug("Fetching all strategies for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return strategyRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<Strategy> getById(String workspaceId, String id) {
        log.debug("Fetching strategy {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return strategyRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<Strategy> getByStatus(String workspaceId, StrategyStatus status) {
        log.debug("Fetching strategies by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return strategyRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<Strategy> search(String workspaceId, String query) {
        log.debug("Searching strategies with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return strategyRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public Strategy create(String workspaceId, Strategy strategy) {
        log.info("Creating strategy in workspace {}: {}", workspaceId, strategy.getName());
        validateWorkspaceExists(workspaceId);

        strategy.setWorkspaceId(workspaceId);

        if (strategy.getId() == null || strategy.getId().isEmpty()) {
            strategy.setId(generateId(workspaceId));
        } else {
            if (strategyRepository.existsByWorkspaceIdAndId(workspaceId, strategy.getId())) {
                throw new IllegalArgumentException("Strategy with ID already exists: " + strategy.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        strategy.setCreatedAt(now);
        strategy.setUpdatedAt(now);

        if (strategy.getStatus() == null) {
            strategy.setStatus(StrategyStatus.DRAFT);
        }

        return strategyRepository.save(strategy);
    }

    @Transactional
    public Strategy update(String workspaceId, String id, Strategy updated) {
        log.info("Updating strategy {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        Strategy existing = strategyRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Strategy not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setVision(updated.getVision());
        existing.setObjectives(updated.getObjectives());
        existing.setStatus(updated.getStatus());
        existing.setStartDate(updated.getStartDate());
        existing.setEndDate(updated.getEndDate());
        existing.setPriority(updated.getPriority());
        existing.setOwner(updated.getOwner());
        existing.setSponsor(updated.getSponsor());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());
        existing.setUpdatedBy(updated.getUpdatedBy());

        return strategyRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting strategy {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!strategyRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Strategy not found: " + id);
        }

        strategyRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching strategy statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = strategyRepository.countByWorkspaceId(workspaceId);
        long active = strategyRepository.countByWorkspaceIdAndStatus(workspaceId, StrategyStatus.ACTIVE);
        long draft = strategyRepository.countByWorkspaceIdAndStatus(workspaceId, StrategyStatus.DRAFT);

        return Map.of(
                "total", total,
                "active", active,
                "draft", draft
        );
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = strategyRepository.countByWorkspaceId(workspaceId);
        return String.format("STRAT-%03d", count + 1);
    }
}
