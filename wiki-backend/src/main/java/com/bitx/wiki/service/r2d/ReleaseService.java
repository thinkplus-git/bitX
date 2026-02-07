package com.bitx.wiki.service.r2d;

import com.bitx.wiki.model.business.enums.ReleaseStatus;
import com.bitx.wiki.model.business.r2d.Release;
import com.bitx.wiki.repository.r2d.ReleaseRepository;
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
 * Service for managing Release entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class ReleaseService {

    private static final Logger log = LoggerFactory.getLogger(ReleaseService.class);

    private final ReleaseRepository releaseRepository;
    private final WorkspaceRepository workspaceRepository;

    public ReleaseService(ReleaseRepository releaseRepository,
                          WorkspaceRepository workspaceRepository) {
        this.releaseRepository = releaseRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<Release> getAll(String workspaceId) {
        log.debug("Fetching all releases for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return releaseRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<Release> getById(String workspaceId, String id) {
        log.debug("Fetching release {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return releaseRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<Release> getByStatus(String workspaceId, ReleaseStatus status) {
        log.debug("Fetching releases by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return releaseRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<Release> getByDigitalProductId(String workspaceId, String digitalProductId) {
        log.debug("Fetching releases for digital product {} in workspace {}", digitalProductId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return releaseRepository.findByWorkspaceIdAndDigitalProductId(workspaceId, digitalProductId);
    }

    @Transactional(readOnly = true)
    public List<Release> search(String workspaceId, String query) {
        log.debug("Searching releases with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return releaseRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public Release create(String workspaceId, Release release) {
        log.info("Creating release in workspace {}: {}", workspaceId, release.getName());
        validateWorkspaceExists(workspaceId);

        release.setWorkspaceId(workspaceId);

        if (release.getId() == null || release.getId().isEmpty()) {
            release.setId(generateId(workspaceId));
        } else {
            if (releaseRepository.existsByWorkspaceIdAndId(workspaceId, release.getId())) {
                throw new IllegalArgumentException("Release with ID already exists: " + release.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        release.setCreatedAt(now);
        release.setUpdatedAt(now);

        if (release.getStatus() == null) {
            release.setStatus(ReleaseStatus.DRAFT);
        }

        return releaseRepository.save(release);
    }

    @Transactional
    public Release update(String workspaceId, String id, Release updated) {
        log.info("Updating release {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        Release existing = releaseRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Release not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setStatus(updated.getStatus());
        existing.setVersion(updated.getVersion());
        existing.setReleaseType(updated.getReleaseType());
        existing.setReleaseNotes(updated.getReleaseNotes());
        existing.setPlannedDate(updated.getPlannedDate());
        existing.setActualDate(updated.getActualDate());
        existing.setApprovedBy(updated.getApprovedBy());
        existing.setApprovedAt(updated.getApprovedAt());
        existing.setArtifactUrl(updated.getArtifactUrl());
        existing.setChecksum(updated.getChecksum());
        existing.setDigitalProductId(updated.getDigitalProductId());
        existing.setBuildIds(updated.getBuildIds());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());

        return releaseRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting release {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!releaseRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Release not found: " + id);
        }

        releaseRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching release statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = releaseRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = releaseRepository.countByWorkspaceId(workspaceId);
        return String.format("REL-%03d", count + 1);
    }
}
