package com.bitx.wiki.service.s2p;

import com.bitx.wiki.model.business.enums.DemandStatus;
import com.bitx.wiki.model.business.s2p.Demand;
import com.bitx.wiki.repository.WorkspaceRepository;
import com.bitx.wiki.repository.s2p.DemandRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service for managing Demand entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class DemandService {

    private static final Logger log = LoggerFactory.getLogger(DemandService.class);

    private final DemandRepository demandRepository;
    private final WorkspaceRepository workspaceRepository;

    public DemandService(DemandRepository demandRepository, WorkspaceRepository workspaceRepository) {
        this.demandRepository = demandRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<Demand> getAll(String workspaceId) {
        validateWorkspaceExists(workspaceId);
        return demandRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<Demand> getById(String workspaceId, String id) {
        validateWorkspaceExists(workspaceId);
        return demandRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<Demand> getByStatus(String workspaceId, DemandStatus status) {
        validateWorkspaceExists(workspaceId);
        return demandRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<Demand> getByInitiativeId(String workspaceId, String initiativeId) {
        validateWorkspaceExists(workspaceId);
        return demandRepository.findByWorkspaceIdAndInitiativeId(workspaceId, initiativeId);
    }

    @Transactional(readOnly = true)
    public List<Demand> search(String workspaceId, String query) {
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return demandRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public Demand create(String workspaceId, Demand demand) {
        log.info("Creating demand in workspace {}: {}", workspaceId, demand.getName());
        validateWorkspaceExists(workspaceId);

        demand.setWorkspaceId(workspaceId);

        if (demand.getId() == null || demand.getId().isEmpty()) {
            demand.setId(generateId(workspaceId));
        } else {
            if (demandRepository.existsByWorkspaceIdAndId(workspaceId, demand.getId())) {
                throw new IllegalArgumentException("Demand with ID already exists: " + demand.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        demand.setCreatedAt(now);
        demand.setUpdatedAt(now);

        if (demand.getStatus() == null) {
            demand.setStatus(DemandStatus.NEW);
        }

        return demandRepository.save(demand);
    }

    @Transactional
    public Demand update(String workspaceId, String id, Demand updated) {
        log.info("Updating demand {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        Demand existing = demandRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Demand not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setInitiativeId(updated.getInitiativeId());
        existing.setStatus(updated.getStatus());
        existing.setPriority(updated.getPriority());
        existing.setRequestor(updated.getRequestor());
        existing.setBusinessUnit(updated.getBusinessUnit());
        existing.setRequestDate(updated.getRequestDate());
        existing.setTargetDate(updated.getTargetDate());
        existing.setBusinessJustification(updated.getBusinessJustification());
        existing.setExpectedBenefits(updated.getExpectedBenefits());
        existing.setImpactAssessment(updated.getImpactAssessment());
        existing.setDemandType(updated.getDemandType());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());
        existing.setUpdatedBy(updated.getUpdatedBy());

        return demandRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting demand {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!demandRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Demand not found: " + id);
        }

        demandRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        validateWorkspaceExists(workspaceId);

        long total = demandRepository.countByWorkspaceId(workspaceId);
        long newDemands = demandRepository.countByWorkspaceIdAndStatus(workspaceId, DemandStatus.NEW);
        long inProgress = demandRepository.countByWorkspaceIdAndStatus(workspaceId, DemandStatus.IN_PROGRESS);

        return Map.of(
                "total", total,
                "new", newDemands,
                "inProgress", inProgress
        );
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = demandRepository.countByWorkspaceId(workspaceId);
        return String.format("DEM-%03d", count + 1);
    }
}
