package com.bitx.wiki.service.r2d;

import com.bitx.wiki.model.business.enums.DefectSeverity;
import com.bitx.wiki.model.business.enums.DefectStatus;
import com.bitx.wiki.model.business.r2d.Defect;
import com.bitx.wiki.repository.r2d.DefectRepository;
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
 * Service for managing Defect entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class DefectService {

    private static final Logger log = LoggerFactory.getLogger(DefectService.class);

    private final DefectRepository defectRepository;
    private final WorkspaceRepository workspaceRepository;

    public DefectService(DefectRepository defectRepository,
                         WorkspaceRepository workspaceRepository) {
        this.defectRepository = defectRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<Defect> getAll(String workspaceId) {
        log.debug("Fetching all defects for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return defectRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<Defect> getById(String workspaceId, String id) {
        log.debug("Fetching defect {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return defectRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<Defect> getByStatus(String workspaceId, DefectStatus status) {
        log.debug("Fetching defects by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return defectRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<Defect> getBySeverity(String workspaceId, DefectSeverity severity) {
        log.debug("Fetching defects by severity {} in workspace {}", severity, workspaceId);
        validateWorkspaceExists(workspaceId);
        return defectRepository.findByWorkspaceIdAndSeverity(workspaceId, severity);
    }

    @Transactional(readOnly = true)
    public List<Defect> getByAssignee(String workspaceId, String assignee) {
        log.debug("Fetching defects assigned to {} in workspace {}", assignee, workspaceId);
        validateWorkspaceExists(workspaceId);
        return defectRepository.findByWorkspaceIdAndAssignee(workspaceId, assignee);
    }

    @Transactional(readOnly = true)
    public List<Defect> getByDigitalProductId(String workspaceId, String digitalProductId) {
        log.debug("Fetching defects for digital product {} in workspace {}", digitalProductId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return defectRepository.findByWorkspaceIdAndDigitalProductId(workspaceId, digitalProductId);
    }

    @Transactional(readOnly = true)
    public List<Defect> search(String workspaceId, String query) {
        log.debug("Searching defects with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return defectRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public Defect create(String workspaceId, Defect defect) {
        log.info("Creating defect in workspace {}: {}", workspaceId, defect.getName());
        validateWorkspaceExists(workspaceId);

        defect.setWorkspaceId(workspaceId);

        if (defect.getId() == null || defect.getId().isEmpty()) {
            defect.setId(generateId(workspaceId));
        } else {
            if (defectRepository.existsByWorkspaceIdAndId(workspaceId, defect.getId())) {
                throw new IllegalArgumentException("Defect with ID already exists: " + defect.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        defect.setCreatedAt(now);
        defect.setUpdatedAt(now);

        if (defect.getStatus() == null) {
            defect.setStatus(DefectStatus.NEW);
        }
        if (defect.getSeverity() == null) {
            defect.setSeverity(DefectSeverity.MAJOR);
        }

        return defectRepository.save(defect);
    }

    @Transactional
    public Defect update(String workspaceId, String id, Defect updated) {
        log.info("Updating defect {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        Defect existing = defectRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Defect not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setStatus(updated.getStatus());
        existing.setSeverity(updated.getSeverity());
        existing.setPriority(updated.getPriority());
        existing.setType(updated.getType());
        existing.setComponent(updated.getComponent());
        existing.setStepsToReproduce(updated.getStepsToReproduce());
        existing.setExpectedBehavior(updated.getExpectedBehavior());
        existing.setActualBehavior(updated.getActualBehavior());
        existing.setEnvironment(updated.getEnvironment());
        existing.setBrowser(updated.getBrowser());
        existing.setAssignee(updated.getAssignee());
        existing.setReporter(updated.getReporter());
        existing.setResolvedBy(updated.getResolvedBy());
        existing.setResolvedAt(updated.getResolvedAt());
        existing.setResolution(updated.getResolution());
        existing.setFixVersion(updated.getFixVersion());
        existing.setAffectedVersions(updated.getAffectedVersions());
        existing.setAttachments(updated.getAttachments());
        existing.setTestExecutionId(updated.getTestExecutionId());
        existing.setSourceCodeId(updated.getSourceCodeId());
        existing.setDigitalProductId(updated.getDigitalProductId());
        existing.setRequirementId(updated.getRequirementId());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());

        return defectRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting defect {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!defectRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Defect not found: " + id);
        }

        defectRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching defect statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = defectRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = defectRepository.countByWorkspaceId(workspaceId);
        return String.format("DEF-%03d", count + 1);
    }
}
