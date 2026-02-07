package com.bitx.wiki.service.s2p;

import com.bitx.wiki.model.business.enums.ProjectStatus;
import com.bitx.wiki.model.business.s2p.Project;
import com.bitx.wiki.repository.WorkspaceRepository;
import com.bitx.wiki.repository.s2p.ProjectRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service for managing Project entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class ProjectService {

    private static final Logger log = LoggerFactory.getLogger(ProjectService.class);

    private final ProjectRepository projectRepository;
    private final WorkspaceRepository workspaceRepository;

    public ProjectService(ProjectRepository projectRepository, WorkspaceRepository workspaceRepository) {
        this.projectRepository = projectRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<Project> getAll(String workspaceId) {
        validateWorkspaceExists(workspaceId);
        return projectRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<Project> getById(String workspaceId, String id) {
        validateWorkspaceExists(workspaceId);
        return projectRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<Project> getByStatus(String workspaceId, ProjectStatus status) {
        validateWorkspaceExists(workspaceId);
        return projectRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<Project> getByInitiativeId(String workspaceId, String initiativeId) {
        validateWorkspaceExists(workspaceId);
        return projectRepository.findByWorkspaceIdAndInitiativeId(workspaceId, initiativeId);
    }

    @Transactional(readOnly = true)
    public List<Project> getByProposalId(String workspaceId, String proposalId) {
        validateWorkspaceExists(workspaceId);
        return projectRepository.findByWorkspaceIdAndProposalId(workspaceId, proposalId);
    }

    @Transactional(readOnly = true)
    public List<Project> search(String workspaceId, String query) {
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return projectRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public Project create(String workspaceId, Project project) {
        log.info("Creating project in workspace {}: {}", workspaceId, project.getName());
        validateWorkspaceExists(workspaceId);

        project.setWorkspaceId(workspaceId);

        if (project.getId() == null || project.getId().isEmpty()) {
            project.setId(generateId(workspaceId));
        } else {
            if (projectRepository.existsByWorkspaceIdAndId(workspaceId, project.getId())) {
                throw new IllegalArgumentException("Project with ID already exists: " + project.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        project.setCreatedAt(now);
        project.setUpdatedAt(now);

        if (project.getStatus() == null) {
            project.setStatus(ProjectStatus.PROPOSED);
        }

        return projectRepository.save(project);
    }

    @Transactional
    public Project update(String workspaceId, String id, Project updated) {
        log.info("Updating project {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        Project existing = projectRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Project not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setProposalId(updated.getProposalId());
        existing.setInitiativeId(updated.getInitiativeId());
        existing.setStatus(updated.getStatus());
        existing.setProjectType(updated.getProjectType());
        existing.setMethodology(updated.getMethodology());
        existing.setStartDate(updated.getStartDate());
        existing.setPlannedEndDate(updated.getPlannedEndDate());
        existing.setActualEndDate(updated.getActualEndDate());
        existing.setProjectManager(updated.getProjectManager());
        existing.setSponsor(updated.getSponsor());
        existing.setTeamSize(updated.getTeamSize());
        existing.setEstimatedEffort(updated.getEstimatedEffort());
        existing.setActualEffort(updated.getActualEffort());
        existing.setEffortUnit(updated.getEffortUnit());
        existing.setBudgetId(updated.getBudgetId());
        existing.setScope(updated.getScope());
        existing.setObjectives(updated.getObjectives());
        existing.setDeliverables(updated.getDeliverables());
        existing.setRisks(updated.getRisks());
        existing.setMilestones(updated.getMilestones());
        existing.setPhase(updated.getPhase());
        existing.setHealthStatus(updated.getHealthStatus());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());
        existing.setUpdatedBy(updated.getUpdatedBy());

        return projectRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting project {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!projectRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Project not found: " + id);
        }

        projectRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        validateWorkspaceExists(workspaceId);

        long total = projectRepository.countByWorkspaceId(workspaceId);
        long inProgress = projectRepository.countByWorkspaceIdAndStatus(workspaceId, ProjectStatus.IN_PROGRESS);
        long completed = projectRepository.countByWorkspaceIdAndStatus(workspaceId, ProjectStatus.COMPLETED);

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
        long count = projectRepository.countByWorkspaceId(workspaceId);
        return String.format("PROJ-%03d", count + 1);
    }
}
