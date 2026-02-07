package com.bitx.wiki.service.r2d;

import com.bitx.wiki.model.business.enums.LogicalServiceStatus;
import com.bitx.wiki.model.business.r2d.LogicalService;
import com.bitx.wiki.repository.r2d.LogicalServiceRepository;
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
 * Service for managing LogicalService entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class LogicalServiceService {

    private static final Logger log = LoggerFactory.getLogger(LogicalServiceService.class);

    private final LogicalServiceRepository logicalServiceRepository;
    private final WorkspaceRepository workspaceRepository;

    public LogicalServiceService(LogicalServiceRepository logicalServiceRepository,
                                  WorkspaceRepository workspaceRepository) {
        this.logicalServiceRepository = logicalServiceRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<LogicalService> getAll(String workspaceId) {
        log.debug("Fetching all logical services for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return logicalServiceRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<LogicalService> getById(String workspaceId, String id) {
        log.debug("Fetching logical service {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return logicalServiceRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<LogicalService> getByStatus(String workspaceId, LogicalServiceStatus status) {
        log.debug("Fetching logical services by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return logicalServiceRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<LogicalService> getByDigitalProductId(String workspaceId, String digitalProductId) {
        log.debug("Fetching logical services for digital product {} in workspace {}", digitalProductId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return logicalServiceRepository.findByWorkspaceIdAndDigitalProductId(workspaceId, digitalProductId);
    }

    @Transactional(readOnly = true)
    public List<LogicalService> search(String workspaceId, String query) {
        log.debug("Searching logical services with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return logicalServiceRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public LogicalService create(String workspaceId, LogicalService logicalService) {
        log.info("Creating logical service in workspace {}: {}", workspaceId, logicalService.getName());
        validateWorkspaceExists(workspaceId);

        logicalService.setWorkspaceId(workspaceId);

        if (logicalService.getId() == null || logicalService.getId().isEmpty()) {
            logicalService.setId(generateId(workspaceId));
        } else {
            if (logicalServiceRepository.existsByWorkspaceIdAndId(workspaceId, logicalService.getId())) {
                throw new IllegalArgumentException("Logical service with ID already exists: " + logicalService.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        logicalService.setCreatedAt(now);
        logicalService.setUpdatedAt(now);

        if (logicalService.getStatus() == null) {
            logicalService.setStatus(LogicalServiceStatus.DESIGN);
        }

        return logicalServiceRepository.save(logicalService);
    }

    @Transactional
    public LogicalService update(String workspaceId, String id, LogicalService updated) {
        log.info("Updating logical service {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        LogicalService existing = logicalServiceRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Logical service not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setStatus(updated.getStatus());
        existing.setVersion(updated.getVersion());
        existing.setServiceType(updated.getServiceType());
        existing.setOwner(updated.getOwner());
        existing.setSupportTeam(updated.getSupportTeam());
        existing.setSlaLevel(updated.getSlaLevel());
        existing.setAvailability(updated.getAvailability());
        existing.setDocumentationUrl(updated.getDocumentationUrl());
        existing.setApiSpecUrl(updated.getApiSpecUrl());
        existing.setDigitalProductId(updated.getDigitalProductId());
        existing.setConceptualServiceId(updated.getConceptualServiceId());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());

        return logicalServiceRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting logical service {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!logicalServiceRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Logical service not found: " + id);
        }

        logicalServiceRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching logical service statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = logicalServiceRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = logicalServiceRepository.countByWorkspaceId(workspaceId);
        return String.format("LS-%03d", count + 1);
    }
}
