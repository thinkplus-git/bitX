package com.bitx.wiki.service.r2d;

import com.bitx.wiki.model.business.enums.EnvironmentStatus;
import com.bitx.wiki.model.business.enums.EnvironmentType;
import com.bitx.wiki.model.business.r2d.Environment;
import com.bitx.wiki.repository.r2d.EnvironmentRepository;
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
 * Service for managing Environment entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class EnvironmentService {

    private static final Logger log = LoggerFactory.getLogger(EnvironmentService.class);

    private final EnvironmentRepository environmentRepository;
    private final WorkspaceRepository workspaceRepository;

    public EnvironmentService(EnvironmentRepository environmentRepository,
                              WorkspaceRepository workspaceRepository) {
        this.environmentRepository = environmentRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<Environment> getAll(String workspaceId) {
        log.debug("Fetching all environments for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return environmentRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<Environment> getById(String workspaceId, String id) {
        log.debug("Fetching environment {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return environmentRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<Environment> getByStatus(String workspaceId, EnvironmentStatus status) {
        log.debug("Fetching environments by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return environmentRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<Environment> getByType(String workspaceId, EnvironmentType type) {
        log.debug("Fetching environments by type {} in workspace {}", type, workspaceId);
        validateWorkspaceExists(workspaceId);
        return environmentRepository.findByWorkspaceIdAndType(workspaceId, type);
    }

    @Transactional(readOnly = true)
    public List<Environment> search(String workspaceId, String query) {
        log.debug("Searching environments with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return environmentRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public Environment create(String workspaceId, Environment environment) {
        log.info("Creating environment in workspace {}: {}", workspaceId, environment.getName());
        validateWorkspaceExists(workspaceId);

        environment.setWorkspaceId(workspaceId);

        if (environment.getId() == null || environment.getId().isEmpty()) {
            environment.setId(generateId(workspaceId));
        } else {
            if (environmentRepository.existsByWorkspaceIdAndId(workspaceId, environment.getId())) {
                throw new IllegalArgumentException("Environment with ID already exists: " + environment.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        environment.setCreatedAt(now);
        environment.setUpdatedAt(now);

        if (environment.getStatus() == null) {
            environment.setStatus(EnvironmentStatus.PROVISIONING);
        }
        if (environment.getType() == null) {
            environment.setType(EnvironmentType.DEVELOPMENT);
        }

        return environmentRepository.save(environment);
    }

    @Transactional
    public Environment update(String workspaceId, String id, Environment updated) {
        log.info("Updating environment {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        Environment existing = environmentRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Environment not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setStatus(updated.getStatus());
        existing.setType(updated.getType());
        existing.setTier(updated.getTier());
        existing.setRegion(updated.getRegion());
        existing.setDatacenter(updated.getDatacenter());
        existing.setCloudProvider(updated.getCloudProvider());
        existing.setKubernetesCluster(updated.getKubernetesCluster());
        existing.setNamespace(updated.getNamespace());
        existing.setBaseUrl(updated.getBaseUrl());
        existing.setHealthCheckUrl(updated.getHealthCheckUrl());
        existing.setOwner(updated.getOwner());
        existing.setSupportTeam(updated.getSupportTeam());
        existing.setSlaLevel(updated.getSlaLevel());
        existing.setMaintenanceWindow(updated.getMaintenanceWindow());
        existing.setLastDeployedAt(updated.getLastDeployedAt());
        existing.setCurrentVersion(updated.getCurrentVersion());
        existing.setConfigurationData(updated.getConfigurationData());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());

        return environmentRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting environment {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!environmentRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Environment not found: " + id);
        }

        environmentRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching environment statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = environmentRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = environmentRepository.countByWorkspaceId(workspaceId);
        return String.format("ENV-%03d", count + 1);
    }
}
