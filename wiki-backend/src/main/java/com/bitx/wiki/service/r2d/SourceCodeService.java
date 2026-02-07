package com.bitx.wiki.service.r2d;

import com.bitx.wiki.model.business.enums.SourceCodeStatus;
import com.bitx.wiki.model.business.r2d.SourceCode;
import com.bitx.wiki.repository.r2d.SourceCodeRepository;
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
 * Service for managing SourceCode entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class SourceCodeService {

    private static final Logger log = LoggerFactory.getLogger(SourceCodeService.class);

    private final SourceCodeRepository sourceCodeRepository;
    private final WorkspaceRepository workspaceRepository;

    public SourceCodeService(SourceCodeRepository sourceCodeRepository,
                             WorkspaceRepository workspaceRepository) {
        this.sourceCodeRepository = sourceCodeRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<SourceCode> getAll(String workspaceId) {
        log.debug("Fetching all source codes for workspace: {}", workspaceId);
        validateWorkspaceExists(workspaceId);
        return sourceCodeRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<SourceCode> getById(String workspaceId, String id) {
        log.debug("Fetching source code {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);
        return sourceCodeRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<SourceCode> getByStatus(String workspaceId, SourceCodeStatus status) {
        log.debug("Fetching source codes by status {} in workspace {}", status, workspaceId);
        validateWorkspaceExists(workspaceId);
        return sourceCodeRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<SourceCode> getByDigitalProductId(String workspaceId, String digitalProductId) {
        log.debug("Fetching source codes for digital product {} in workspace {}", digitalProductId, workspaceId);
        validateWorkspaceExists(workspaceId);
        return sourceCodeRepository.findByWorkspaceIdAndDigitalProductId(workspaceId, digitalProductId);
    }

    @Transactional(readOnly = true)
    public List<SourceCode> search(String workspaceId, String query) {
        log.debug("Searching source codes with query '{}' in workspace {}", query, workspaceId);
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return sourceCodeRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public SourceCode create(String workspaceId, SourceCode sourceCode) {
        log.info("Creating source code in workspace {}: {}", workspaceId, sourceCode.getName());
        validateWorkspaceExists(workspaceId);

        sourceCode.setWorkspaceId(workspaceId);

        if (sourceCode.getId() == null || sourceCode.getId().isEmpty()) {
            sourceCode.setId(generateId(workspaceId));
        } else {
            if (sourceCodeRepository.existsByWorkspaceIdAndId(workspaceId, sourceCode.getId())) {
                throw new IllegalArgumentException("Source code with ID already exists: " + sourceCode.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        sourceCode.setCreatedAt(now);
        sourceCode.setUpdatedAt(now);

        if (sourceCode.getStatus() == null) {
            sourceCode.setStatus(SourceCodeStatus.ACTIVE);
        }

        return sourceCodeRepository.save(sourceCode);
    }

    @Transactional
    public SourceCode update(String workspaceId, String id, SourceCode updated) {
        log.info("Updating source code {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        SourceCode existing = sourceCodeRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Source code not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setStatus(updated.getStatus());
        existing.setRepositoryUrl(updated.getRepositoryUrl());
        existing.setBranch(updated.getBranch());
        existing.setCommitHash(updated.getCommitHash());
        existing.setLanguage(updated.getLanguage());
        existing.setFramework(updated.getFramework());
        existing.setVersion(updated.getVersion());
        existing.setOwner(updated.getOwner());
        existing.setLinesOfCode(updated.getLinesOfCode());
        existing.setTestCoverage(updated.getTestCoverage());
        existing.setDesignSpecId(updated.getDesignSpecId());
        existing.setDigitalProductId(updated.getDigitalProductId());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());

        return sourceCodeRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting source code {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!sourceCodeRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Source code not found: " + id);
        }

        sourceCodeRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        log.debug("Fetching source code statistics for workspace {}", workspaceId);
        validateWorkspaceExists(workspaceId);

        long total = sourceCodeRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = sourceCodeRepository.countByWorkspaceId(workspaceId);
        return String.format("SC-%03d", count + 1);
    }
}
