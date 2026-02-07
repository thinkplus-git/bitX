package com.bitx.wiki.service.s2p;

import com.bitx.wiki.model.business.enums.StakeholderType;
import com.bitx.wiki.model.business.s2p.Stakeholder;
import com.bitx.wiki.repository.WorkspaceRepository;
import com.bitx.wiki.repository.s2p.StakeholderRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service for managing Stakeholder entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class StakeholderService {

    private static final Logger log = LoggerFactory.getLogger(StakeholderService.class);

    private final StakeholderRepository stakeholderRepository;
    private final WorkspaceRepository workspaceRepository;

    public StakeholderService(StakeholderRepository stakeholderRepository, WorkspaceRepository workspaceRepository) {
        this.stakeholderRepository = stakeholderRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<Stakeholder> getAll(String workspaceId) {
        validateWorkspaceExists(workspaceId);
        return stakeholderRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<Stakeholder> getById(String workspaceId, String id) {
        validateWorkspaceExists(workspaceId);
        return stakeholderRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<Stakeholder> getByStakeholderType(String workspaceId, StakeholderType stakeholderType) {
        validateWorkspaceExists(workspaceId);
        return stakeholderRepository.findByWorkspaceIdAndStakeholderType(workspaceId, stakeholderType);
    }

    @Transactional(readOnly = true)
    public List<Stakeholder> getActive(String workspaceId) {
        validateWorkspaceExists(workspaceId);
        return stakeholderRepository.findActiveByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public List<Stakeholder> getByOrganization(String workspaceId, String organization) {
        validateWorkspaceExists(workspaceId);
        return stakeholderRepository.findByWorkspaceIdAndOrganization(workspaceId, organization);
    }

    @Transactional(readOnly = true)
    public List<Stakeholder> search(String workspaceId, String query) {
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return stakeholderRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public Stakeholder create(String workspaceId, Stakeholder stakeholder) {
        log.info("Creating stakeholder in workspace {}: {}", workspaceId, stakeholder.getName());
        validateWorkspaceExists(workspaceId);

        stakeholder.setWorkspaceId(workspaceId);

        if (stakeholder.getId() == null || stakeholder.getId().isEmpty()) {
            stakeholder.setId(generateId(workspaceId));
        } else {
            if (stakeholderRepository.existsByWorkspaceIdAndId(workspaceId, stakeholder.getId())) {
                throw new IllegalArgumentException("Stakeholder with ID already exists: " + stakeholder.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        stakeholder.setCreatedAt(now);
        stakeholder.setUpdatedAt(now);

        if (stakeholder.getStakeholderType() == null) {
            stakeholder.setStakeholderType(StakeholderType.BUSINESS_OWNER);
        }

        if (stakeholder.getIsActive() == null) {
            stakeholder.setIsActive(true);
        }

        return stakeholderRepository.save(stakeholder);
    }

    @Transactional
    public Stakeholder update(String workspaceId, String id, Stakeholder updated) {
        log.info("Updating stakeholder {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        Stakeholder existing = stakeholderRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Stakeholder not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setStakeholderType(updated.getStakeholderType());
        existing.setEmail(updated.getEmail());
        existing.setPhone(updated.getPhone());
        existing.setOrganization(updated.getOrganization());
        existing.setDepartment(updated.getDepartment());
        existing.setRole(updated.getRole());
        existing.setInfluenceLevel(updated.getInfluenceLevel());
        existing.setInterestLevel(updated.getInterestLevel());
        existing.setEngagementStrategy(updated.getEngagementStrategy());
        existing.setCommunicationPreference(updated.getCommunicationPreference());
        existing.setExpectations(updated.getExpectations());
        existing.setConcerns(updated.getConcerns());
        existing.setSupportLevel(updated.getSupportLevel());
        existing.setIsActive(updated.getIsActive());
        existing.setNotes(updated.getNotes());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());
        existing.setUpdatedBy(updated.getUpdatedBy());

        return stakeholderRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting stakeholder {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!stakeholderRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Stakeholder not found: " + id);
        }

        stakeholderRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        validateWorkspaceExists(workspaceId);
        long total = stakeholderRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = stakeholderRepository.countByWorkspaceId(workspaceId);
        return String.format("STK-%03d", count + 1);
    }
}
