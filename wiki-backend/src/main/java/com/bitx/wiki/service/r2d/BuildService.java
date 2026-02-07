package com.bitx.wiki.service.r2d;

import com.bitx.wiki.model.business.enums.BuildStatus;
import com.bitx.wiki.model.business.r2d.Build;
import com.bitx.wiki.repository.r2d.BuildRepository;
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
 * Service for managing Build entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class BuildService {

    private static final Logger log = LoggerFactory.getLogger(BuildService.class);

    private final BuildRepository buildRepository;
    private final WorkspaceRepository workspaceRepository;

    public BuildService(BuildRepository buildRepository,
                        WorkspaceRepository workspaceRepository) {
        this.buildRepository = buildRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<Build> getAll(String workspaceId) {
        log.debug("Fetching all builds for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return buildRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<Build> getById(String workspaceId, String id) {
        log.debug("Fetching build {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return buildRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<Build> getByStatus(String workspaceId, BuildStatus status) {
        log.debug("Fetching builds by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return buildRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<Build> getBySourceCodeId(String workspaceId, String sourceCodeId) {
        log.debug("Fetching builds for source code {} in workspace {}", sourceCodeId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return buildRepository.findByWorkspaceIdAndSourceCodeId(workspaceId, sourceCodeId);
    }

    @Transactional(readOnly = true)
    public List<Build> getByDigitalProductId(String workspaceId, String digitalProductId) {
        log.debug("Fetching builds for digital product {} in workspace {}", digitalProductId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return buildRepository.findByWorkspaceIdAndDigitalProductId(workspaceId, digitalProductId);
    }

    @Transactional(readOnly = true)
    public List<Build> search(String workspaceId, String query) {
        log.debug("Searching builds with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return buildRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public Build create(String workspaceId, Build build) {
        log.info("Creating build in workspace {}: {}", workspaceId, build.getName());
        validateWorkspaceExists(workspaceId);

        build.setWorkspaceId(workspaceId);

        if (build.getId() == null || build.getId().isEmpty()) {
            build.setId(generateId(workspaceId));
        } else {
            if (buildRepository.existsByWorkspaceIdAndId(workspaceId, build.getId())) {
                throw new IllegalArgumentException("Build with ID already exists: " + build.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        build.setCreatedAt(now);
        build.setUpdatedAt(now);

        if (build.getStatus() == null) {
            build.setStatus(BuildStatus.PENDING);
        }

        return buildRepository.save(build);
    }

    @Transactional
    public Build update(String workspaceId, String id, Build updated) {
        log.info("Updating build {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        Build existing = buildRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Build not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setStatus(updated.getStatus());
        existing.setBuildNumber(updated.getBuildNumber());
        existing.setVersion(updated.getVersion());
        existing.setCommitHash(updated.getCommitHash());
        existing.setBranch(updated.getBranch());
        existing.setArtifactUrl(updated.getArtifactUrl());
        existing.setPipelineUrl(updated.getPipelineUrl());
        existing.setStartedAt(updated.getStartedAt());
        existing.setCompletedAt(updated.getCompletedAt());
        existing.setDuration(updated.getDuration());
        existing.setTriggeredBy(updated.getTriggeredBy());
        existing.setTestsPassed(updated.getTestsPassed());
        existing.setTestsFailed(updated.getTestsFailed());
        existing.setTestsSkipped(updated.getTestsSkipped());
        existing.setSourceCodeId(updated.getSourceCodeId());
        existing.setDigitalProductId(updated.getDigitalProductId());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());

        return buildRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting build {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!buildRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Build not found: " + id);
        }

        buildRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching build statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = buildRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = buildRepository.countByWorkspaceId(workspaceId);
        return String.format("BLD-%03d", count + 1);
    }
}
