package com.bitx.wiki.service.s2p;

import com.bitx.wiki.model.business.enums.InitiativeStatus;
import com.bitx.wiki.model.business.s2p.Initiative;
import com.bitx.wiki.repository.WorkspaceRepository;
import com.bitx.wiki.repository.s2p.InitiativeRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service for managing Initiative entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class InitiativeService {

    private static final Logger log = LoggerFactory.getLogger(InitiativeService.class);

    private final InitiativeRepository initiativeRepository;
    private final WorkspaceRepository workspaceRepository;

    public InitiativeService(InitiativeRepository initiativeRepository, WorkspaceRepository workspaceRepository) {
        this.initiativeRepository = initiativeRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<Initiative> getAll(String workspaceId) {
        validateWorkspaceExists(workspaceId);
        return initiativeRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<Initiative> getById(String workspaceId, String id) {
        validateWorkspaceExists(workspaceId);
        return initiativeRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<Initiative> getByStatus(String workspaceId, InitiativeStatus status) {
        validateWorkspaceExists(workspaceId);
        return initiativeRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<Initiative> getByStrategyId(String workspaceId, String strategyId) {
        validateWorkspaceExists(workspaceId);
        return initiativeRepository.findByWorkspaceIdAndStrategyId(workspaceId, strategyId);
    }

    @Transactional(readOnly = true)
    public List<Initiative> search(String workspaceId, String query) {
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return initiativeRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public Initiative create(String workspaceId, Initiative initiative) {
        log.info("Creating initiative in workspace {}: {}", workspaceId, initiative.getName());
        validateWorkspaceExists(workspaceId);

        initiative.setWorkspaceId(workspaceId);

        if (initiative.getId() == null || initiative.getId().isEmpty()) {
            initiative.setId(generateId(workspaceId));
        } else {
            if (initiativeRepository.existsByWorkspaceIdAndId(workspaceId, initiative.getId())) {
                throw new IllegalArgumentException("Initiative with ID already exists: " + initiative.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        initiative.setCreatedAt(now);
        initiative.setUpdatedAt(now);

        if (initiative.getStatus() == null) {
            initiative.setStatus(InitiativeStatus.PROPOSED);
        }

        return initiativeRepository.save(initiative);
    }

    @Transactional
    public Initiative update(String workspaceId, String id, Initiative updated) {
        log.info("Updating initiative {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        Initiative existing = initiativeRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Initiative not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setStrategyId(updated.getStrategyId());
        existing.setStatus(updated.getStatus());
        existing.setStartDate(updated.getStartDate());
        existing.setTargetDate(updated.getTargetDate());
        existing.setActualEndDate(updated.getActualEndDate());
        existing.setPriority(updated.getPriority());
        existing.setOwner(updated.getOwner());
        existing.setSponsor(updated.getSponsor());
        existing.setEstimatedBudget(updated.getEstimatedBudget());
        existing.setActualBudget(updated.getActualBudget());
        existing.setBenefits(updated.getBenefits());
        existing.setRisks(updated.getRisks());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());
        existing.setUpdatedBy(updated.getUpdatedBy());

        return initiativeRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting initiative {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!initiativeRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Initiative not found: " + id);
        }

        initiativeRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        validateWorkspaceExists(workspaceId);

        long total = initiativeRepository.countByWorkspaceId(workspaceId);
        long inProgress = initiativeRepository.countByWorkspaceIdAndStatus(workspaceId, InitiativeStatus.IN_PROGRESS);
        long completed = initiativeRepository.countByWorkspaceIdAndStatus(workspaceId, InitiativeStatus.COMPLETED);

        return Map.of(
                "total", total,
                "inProgress", inProgress,
                "completed", completed
        );
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = initiativeRepository.countByWorkspaceId(workspaceId);
        return String.format("INIT-%03d", count + 1);
    }
}
