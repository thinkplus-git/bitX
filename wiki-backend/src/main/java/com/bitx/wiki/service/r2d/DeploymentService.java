package com.bitx.wiki.service.r2d;

import com.bitx.wiki.model.business.enums.DeploymentStatus;
import com.bitx.wiki.model.business.r2d.Deployment;
import com.bitx.wiki.repository.r2d.DeploymentRepository;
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
 * Service for managing Deployment entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class DeploymentService {

    private static final Logger log = LoggerFactory.getLogger(DeploymentService.class);

    private final DeploymentRepository deploymentRepository;
    private final WorkspaceRepository workspaceRepository;

    public DeploymentService(DeploymentRepository deploymentRepository,
                             WorkspaceRepository workspaceRepository) {
        this.deploymentRepository = deploymentRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<Deployment> getAll(String workspaceId) {
        log.debug("Fetching all deployments for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return deploymentRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<Deployment> getById(String workspaceId, String id) {
        log.debug("Fetching deployment {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return deploymentRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<Deployment> getByStatus(String workspaceId, DeploymentStatus status) {
        log.debug("Fetching deployments by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return deploymentRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<Deployment> getByReleaseId(String workspaceId, String releaseId) {
        log.debug("Fetching deployments for release {} in workspace {}", releaseId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return deploymentRepository.findByWorkspaceIdAndReleaseId(workspaceId, releaseId);
    }

    @Transactional(readOnly = true)
    public List<Deployment> getByEnvironmentId(String workspaceId, String environmentId) {
        log.debug("Fetching deployments for environment {} in workspace {}", environmentId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return deploymentRepository.findByWorkspaceIdAndEnvironmentId(workspaceId, environmentId);
    }

    @Transactional(readOnly = true)
    public List<Deployment> search(String workspaceId, String query) {
        log.debug("Searching deployments with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return deploymentRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public Deployment create(String workspaceId, Deployment deployment) {
        log.info("Creating deployment in workspace {}: {}", workspaceId, deployment.getName());
        validateWorkspaceExists(workspaceId);

        deployment.setWorkspaceId(workspaceId);

        if (deployment.getId() == null || deployment.getId().isEmpty()) {
            deployment.setId(generateId(workspaceId));
        } else {
            if (deploymentRepository.existsByWorkspaceIdAndId(workspaceId, deployment.getId())) {
                throw new IllegalArgumentException("Deployment with ID already exists: " + deployment.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        deployment.setCreatedAt(now);
        deployment.setUpdatedAt(now);

        if (deployment.getStatus() == null) {
            deployment.setStatus(DeploymentStatus.PENDING);
        }

        return deploymentRepository.save(deployment);
    }

    @Transactional
    public Deployment update(String workspaceId, String id, Deployment updated) {
        log.info("Updating deployment {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        Deployment existing = deploymentRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Deployment not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setStatus(updated.getStatus());
        existing.setVersion(updated.getVersion());
        existing.setDeploymentType(updated.getDeploymentType());
        existing.setStrategy(updated.getStrategy());
        existing.setScheduledAt(updated.getScheduledAt());
        existing.setStartedAt(updated.getStartedAt());
        existing.setCompletedAt(updated.getCompletedAt());
        existing.setDuration(updated.getDuration());
        existing.setDeployedBy(updated.getDeployedBy());
        existing.setApprovedBy(updated.getApprovedBy());
        existing.setRollbackVersion(updated.getRollbackVersion());
        existing.setPipelineUrl(updated.getPipelineUrl());
        existing.setHealthCheckUrl(updated.getHealthCheckUrl());
        existing.setReleaseId(updated.getReleaseId());
        existing.setEnvironmentId(updated.getEnvironmentId());
        existing.setDigitalProductId(updated.getDigitalProductId());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());

        return deploymentRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting deployment {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!deploymentRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Deployment not found: " + id);
        }

        deploymentRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching deployment statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = deploymentRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = deploymentRepository.countByWorkspaceId(workspaceId);
        return String.format("DEP-%03d", count + 1);
    }
}
