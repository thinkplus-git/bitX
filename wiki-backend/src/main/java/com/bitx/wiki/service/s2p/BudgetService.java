package com.bitx.wiki.service.s2p;

import com.bitx.wiki.model.business.enums.BudgetStatus;
import com.bitx.wiki.model.business.s2p.Budget;
import com.bitx.wiki.repository.WorkspaceRepository;
import com.bitx.wiki.repository.s2p.BudgetRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service for managing Budget entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class BudgetService {

    private static final Logger log = LoggerFactory.getLogger(BudgetService.class);

    private final BudgetRepository budgetRepository;
    private final WorkspaceRepository workspaceRepository;

    public BudgetService(BudgetRepository budgetRepository, WorkspaceRepository workspaceRepository) {
        this.budgetRepository = budgetRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<Budget> getAll(String workspaceId) {
        validateWorkspaceExists(workspaceId);
        return budgetRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<Budget> getById(String workspaceId, String id) {
        validateWorkspaceExists(workspaceId);
        return budgetRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<Budget> getByStatus(String workspaceId, BudgetStatus status) {
        validateWorkspaceExists(workspaceId);
        return budgetRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<Budget> getByFiscalYear(String workspaceId, Integer fiscalYear) {
        validateWorkspaceExists(workspaceId);
        return budgetRepository.findByWorkspaceIdAndFiscalYear(workspaceId, fiscalYear);
    }

    @Transactional(readOnly = true)
    public List<Budget> getByInitiativeId(String workspaceId, String initiativeId) {
        validateWorkspaceExists(workspaceId);
        return budgetRepository.findByWorkspaceIdAndInitiativeId(workspaceId, initiativeId);
    }

    @Transactional(readOnly = true)
    public List<Budget> getByProjectId(String workspaceId, String projectId) {
        validateWorkspaceExists(workspaceId);
        return budgetRepository.findByWorkspaceIdAndProjectId(workspaceId, projectId);
    }

    @Transactional(readOnly = true)
    public List<Budget> search(String workspaceId, String query) {
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return budgetRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public Budget create(String workspaceId, Budget budget) {
        log.info("Creating budget in workspace {}: {}", workspaceId, budget.getName());
        validateWorkspaceExists(workspaceId);

        budget.setWorkspaceId(workspaceId);

        if (budget.getId() == null || budget.getId().isEmpty()) {
            budget.setId(generateId(workspaceId));
        } else {
            if (budgetRepository.existsByWorkspaceIdAndId(workspaceId, budget.getId())) {
                throw new IllegalArgumentException("Budget with ID already exists: " + budget.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        budget.setCreatedAt(now);
        budget.setUpdatedAt(now);

        if (budget.getStatus() == null) {
            budget.setStatus(BudgetStatus.DRAFT);
        }

        return budgetRepository.save(budget);
    }

    @Transactional
    public Budget update(String workspaceId, String id, Budget updated) {
        log.info("Updating budget {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        Budget existing = budgetRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Budget not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setInitiativeId(updated.getInitiativeId());
        existing.setProjectId(updated.getProjectId());
        existing.setStatus(updated.getStatus());
        existing.setBudgetType(updated.getBudgetType());
        existing.setFiscalYear(updated.getFiscalYear());
        existing.setFiscalQuarter(updated.getFiscalQuarter());
        existing.setPlannedAmount(updated.getPlannedAmount());
        existing.setAllocatedAmount(updated.getAllocatedAmount());
        existing.setSpentAmount(updated.getSpentAmount());
        existing.setRemainingAmount(updated.getRemainingAmount());
        existing.setCurrency(updated.getCurrency());
        existing.setCostCenter(updated.getCostCenter());
        existing.setAccountCode(updated.getAccountCode());
        existing.setOwner(updated.getOwner());
        existing.setApprover(updated.getApprover());
        existing.setApprovalDate(updated.getApprovalDate());
        existing.setNotes(updated.getNotes());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());
        existing.setUpdatedBy(updated.getUpdatedBy());

        return budgetRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting budget {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!budgetRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Budget not found: " + id);
        }

        budgetRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        validateWorkspaceExists(workspaceId);
        long total = budgetRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = budgetRepository.countByWorkspaceId(workspaceId);
        return String.format("BUD-%03d", count + 1);
    }
}
