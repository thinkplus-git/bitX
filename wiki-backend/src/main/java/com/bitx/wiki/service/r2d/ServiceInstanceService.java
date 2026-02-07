package com.bitx.wiki.service.r2d;

import com.bitx.wiki.model.business.enums.ServiceInstanceStatus;
import com.bitx.wiki.model.business.r2d.ServiceInstance;
import com.bitx.wiki.repository.r2d.ServiceInstanceRepository;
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
 * Service for managing ServiceInstance entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class ServiceInstanceService {

    private static final Logger log = LoggerFactory.getLogger(ServiceInstanceService.class);

    private final ServiceInstanceRepository serviceInstanceRepository;
    private final WorkspaceRepository workspaceRepository;

    public ServiceInstanceService(ServiceInstanceRepository serviceInstanceRepository,
                                   WorkspaceRepository workspaceRepository) {
        this.serviceInstanceRepository = serviceInstanceRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<ServiceInstance> getAll(String workspaceId) {
        log.debug("Fetching all service instances for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return serviceInstanceRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<ServiceInstance> getById(String workspaceId, String id) {
        log.debug("Fetching service instance {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return serviceInstanceRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<ServiceInstance> getByStatus(String workspaceId, ServiceInstanceStatus status) {
        log.debug("Fetching service instances by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return serviceInstanceRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<ServiceInstance> getByLogicalServiceId(String workspaceId, String logicalServiceId) {
        log.debug("Fetching service instances for logical service {} in workspace {}", logicalServiceId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return serviceInstanceRepository.findByWorkspaceIdAndLogicalServiceId(workspaceId, logicalServiceId);
    }

    @Transactional(readOnly = true)
    public List<ServiceInstance> getByEnvironmentId(String workspaceId, String environmentId) {
        log.debug("Fetching service instances for environment {} in workspace {}", environmentId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return serviceInstanceRepository.findByWorkspaceIdAndEnvironmentId(workspaceId, environmentId);
    }

    @Transactional(readOnly = true)
    public List<ServiceInstance> search(String workspaceId, String query) {
        log.debug("Searching service instances with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return serviceInstanceRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public ServiceInstance create(String workspaceId, ServiceInstance instance) {
        log.info("Creating service instance in workspace {}: {}", workspaceId, instance.getName());
        validateWorkspaceExists(workspaceId);

        instance.setWorkspaceId(workspaceId);

        if (instance.getId() == null || instance.getId().isEmpty()) {
            instance.setId(generateId(workspaceId));
        } else {
            if (serviceInstanceRepository.existsByWorkspaceIdAndId(workspaceId, instance.getId())) {
                throw new IllegalArgumentException("Service instance with ID already exists: " + instance.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        instance.setCreatedAt(now);
        instance.setUpdatedAt(now);

        if (instance.getStatus() == null) {
            instance.setStatus(ServiceInstanceStatus.PROVISIONING);
        }

        return serviceInstanceRepository.save(instance);
    }

    @Transactional
    public ServiceInstance update(String workspaceId, String id, ServiceInstance updated) {
        log.info("Updating service instance {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        ServiceInstance existing = serviceInstanceRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Service instance not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setStatus(updated.getStatus());
        existing.setVersion(updated.getVersion());
        existing.setHostname(updated.getHostname());
        existing.setIpAddress(updated.getIpAddress());
        existing.setPort(updated.getPort());
        existing.setHealthCheckUrl(updated.getHealthCheckUrl());
        existing.setLastHealthCheck(updated.getLastHealthCheck());
        existing.setHealthStatus(updated.getHealthStatus());
        existing.setCpuUsage(updated.getCpuUsage());
        existing.setMemoryUsage(updated.getMemoryUsage());
        existing.setRequestCount(updated.getRequestCount());
        existing.setErrorRate(updated.getErrorRate());
        existing.setResponseTime(updated.getResponseTime());
        existing.setStartedAt(updated.getStartedAt());
        existing.setLogicalServiceId(updated.getLogicalServiceId());
        existing.setEnvironmentId(updated.getEnvironmentId());
        existing.setDeploymentId(updated.getDeploymentId());
        existing.setConfigurationItemId(updated.getConfigurationItemId());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());

        return serviceInstanceRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting service instance {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!serviceInstanceRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Service instance not found: " + id);
        }

        serviceInstanceRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching service instance statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = serviceInstanceRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = serviceInstanceRepository.countByWorkspaceId(workspaceId);
        return String.format("SI-%03d", count + 1);
    }
}
