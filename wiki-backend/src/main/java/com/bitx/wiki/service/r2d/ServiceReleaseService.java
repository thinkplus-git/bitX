package com.bitx.wiki.service.r2d;

import com.bitx.wiki.model.business.enums.ServiceReleaseStatus;
import com.bitx.wiki.model.business.r2d.ServiceRelease;
import com.bitx.wiki.repository.r2d.ServiceReleaseRepository;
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
 * Service for managing ServiceRelease entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class ServiceReleaseService {

    private static final Logger log = LoggerFactory.getLogger(ServiceReleaseService.class);

    private final ServiceReleaseRepository serviceReleaseRepository;
    private final WorkspaceRepository workspaceRepository;

    public ServiceReleaseService(ServiceReleaseRepository serviceReleaseRepository,
                                  WorkspaceRepository workspaceRepository) {
        this.serviceReleaseRepository = serviceReleaseRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<ServiceRelease> getAll(String workspaceId) {
        log.debug("Fetching all service releases for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return serviceReleaseRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<ServiceRelease> getById(String workspaceId, String id) {
        log.debug("Fetching service release {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return serviceReleaseRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<ServiceRelease> getByStatus(String workspaceId, ServiceReleaseStatus status) {
        log.debug("Fetching service releases by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return serviceReleaseRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<ServiceRelease> getByLogicalServiceId(String workspaceId, String logicalServiceId) {
        log.debug("Fetching service releases for logical service {} in workspace {}", logicalServiceId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return serviceReleaseRepository.findByWorkspaceIdAndLogicalServiceId(workspaceId, logicalServiceId);
    }

    @Transactional(readOnly = true)
    public List<ServiceRelease> search(String workspaceId, String query) {
        log.debug("Searching service releases with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return serviceReleaseRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public ServiceRelease create(String workspaceId, ServiceRelease serviceRelease) {
        log.info("Creating service release in workspace {}: {}", workspaceId, serviceRelease.getName());
        validateWorkspaceExists(workspaceId);

        serviceRelease.setWorkspaceId(workspaceId);

        if (serviceRelease.getId() == null || serviceRelease.getId().isEmpty()) {
            serviceRelease.setId(generateId(workspaceId));
        } else {
            if (serviceReleaseRepository.existsByWorkspaceIdAndId(workspaceId, serviceRelease.getId())) {
                throw new IllegalArgumentException("Service release with ID already exists: " + serviceRelease.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        serviceRelease.setCreatedAt(now);
        serviceRelease.setUpdatedAt(now);

        if (serviceRelease.getStatus() == null) {
            serviceRelease.setStatus(ServiceReleaseStatus.DRAFT);
        }

        return serviceReleaseRepository.save(serviceRelease);
    }

    @Transactional
    public ServiceRelease update(String workspaceId, String id, ServiceRelease updated) {
        log.info("Updating service release {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        ServiceRelease existing = serviceReleaseRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Service release not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setStatus(updated.getStatus());
        existing.setVersion(updated.getVersion());
        existing.setReleaseNotes(updated.getReleaseNotes());
        existing.setEffectiveDate(updated.getEffectiveDate());
        existing.setExpirationDate(updated.getExpirationDate());
        existing.setApprovedBy(updated.getApprovedBy());
        existing.setApprovedAt(updated.getApprovedAt());
        existing.setServiceLevel(updated.getServiceLevel());
        existing.setSupportContact(updated.getSupportContact());
        existing.setDocumentationUrl(updated.getDocumentationUrl());
        existing.setLogicalServiceId(updated.getLogicalServiceId());
        existing.setReleaseId(updated.getReleaseId());
        existing.setDigitalProductId(updated.getDigitalProductId());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());

        return serviceReleaseRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting service release {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!serviceReleaseRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Service release not found: " + id);
        }

        serviceReleaseRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching service release statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = serviceReleaseRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = serviceReleaseRepository.countByWorkspaceId(workspaceId);
        return String.format("SR-%03d", count + 1);
    }
}
