package com.bitx.wiki.service;

import com.bitx.wiki.model.business.Workspace;
import com.bitx.wiki.model.business.enums.WorkspaceStatus;
import com.bitx.wiki.repository.WorkspaceRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Service for managing Workspace entities.
 * Handles CRUD operations, search, and validation for workspaces.
 */
@Service
public class WorkspaceService {

    private static final Logger log = LoggerFactory.getLogger(WorkspaceService.class);

    private final WorkspaceRepository workspaceRepository;

    public WorkspaceService(WorkspaceRepository workspaceRepository) {
        this.workspaceRepository = workspaceRepository;
    }

    /**
     * Get all workspaces ordered by name.
     */
    @Transactional(readOnly = true)
    public List<Workspace> getAllWorkspaces() {
        log.debug("Fetching all workspaces");
        return workspaceRepository.findAllOrderByName();
    }

    /**
     * Get all active workspaces.
     */
    @Transactional(readOnly = true)
    public List<Workspace> getActiveWorkspaces() {
        log.debug("Fetching active workspaces");
        return workspaceRepository.findActiveWorkspaces();
    }

    /**
     * Get a workspace by its ID.
     */
    @Transactional(readOnly = true)
    public Optional<Workspace> getWorkspaceById(String id) {
        log.debug("Fetching workspace by id: {}", id);
        return workspaceRepository.findByIdProperty(id);
    }

    /**
     * Get a workspace by its name (case-insensitive).
     */
    @Transactional(readOnly = true)
    public Optional<Workspace> getWorkspaceByName(String name) {
        log.debug("Fetching workspace by name: {}", name);
        return workspaceRepository.findByNameIgnoreCase(name);
    }

    /**
     * Search workspaces by query.
     */
    @Transactional(readOnly = true)
    public List<Workspace> searchWorkspaces(String query) {
        log.debug("Searching workspaces with query: {}", query);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return workspaceRepository.searchByQuery(query.trim());
    }

    /**
     * Get workspaces by status.
     */
    @Transactional(readOnly = true)
    public List<Workspace> getWorkspacesByStatus(WorkspaceStatus status) {
        log.debug("Fetching workspaces by status: {}", status);
        return workspaceRepository.findByStatus(status);
    }

    /**
     * Create a new workspace.
     * Validates that the name doesn't already exist (case-insensitive).
     */
    @Transactional
    public Workspace createWorkspace(Workspace workspace) {
        log.info("Creating new workspace: {}", workspace.getName());

        // Validate name uniqueness
        if (workspaceRepository.existsByNameIgnoreCase(workspace.getName())) {
            throw new IllegalArgumentException("Workspace with name already exists: " + workspace.getName());
        }

        // Generate business ID if not provided
        if (workspace.getId() == null || workspace.getId().isEmpty()) {
            workspace.setId(generateWorkspaceId(workspace.getName()));
        } else {
            // Validate ID uniqueness
            if (workspaceRepository.existsByIdProperty(workspace.getId())) {
                throw new IllegalArgumentException("Workspace with ID already exists: " + workspace.getId());
            }
        }

        // Set timestamps
        LocalDateTime now = LocalDateTime.now();
        workspace.setCreatedAt(now);
        workspace.setUpdatedAt(now);

        // Set default status
        if (workspace.getStatus() == null) {
            workspace.setStatus(WorkspaceStatus.ACTIVE);
        }

        return workspaceRepository.save(workspace);
    }

    /**
     * Update an existing workspace.
     * Validates that the new name doesn't conflict with another workspace.
     */
    @Transactional
    public Workspace updateWorkspace(String id, Workspace updatedWorkspace) {
        log.info("Updating workspace: {}", id);

        Workspace existing = workspaceRepository.findByIdProperty(id)
                .orElseThrow(() -> new IllegalArgumentException("Workspace not found: " + id));

        // Check for name conflict with other workspaces
        if (!existing.getName().equalsIgnoreCase(updatedWorkspace.getName()) &&
                workspaceRepository.existsByNameIgnoreCaseExcludingId(updatedWorkspace.getName(), id)) {
            throw new IllegalArgumentException("Workspace with name already exists: " + updatedWorkspace.getName());
        }

        // Update fields
        existing.setName(updatedWorkspace.getName());
        existing.setDescription(updatedWorkspace.getDescription());
        if (updatedWorkspace.getStatus() != null) {
            existing.setStatus(updatedWorkspace.getStatus());
        }
        existing.setUpdatedAt(LocalDateTime.now());

        return workspaceRepository.save(existing);
    }

    /**
     * Delete a workspace by its ID.
     */
    @Transactional
    public void deleteWorkspace(String id) {
        log.info("Deleting workspace: {}", id);

        if (!workspaceRepository.existsByIdProperty(id)) {
            throw new IllegalArgumentException("Workspace not found: " + id);
        }

        workspaceRepository.deleteByIdProperty(id);
    }

    /**
     * Archive a workspace (set status to ARCHIVED).
     */
    @Transactional
    public Workspace archiveWorkspace(String id) {
        log.info("Archiving workspace: {}", id);

        Workspace existing = workspaceRepository.findByIdProperty(id)
                .orElseThrow(() -> new IllegalArgumentException("Workspace not found: " + id));

        existing.setStatus(WorkspaceStatus.ARCHIVED);
        existing.setUpdatedAt(LocalDateTime.now());

        return workspaceRepository.save(existing);
    }

    /**
     * Activate a workspace (set status to ACTIVE).
     */
    @Transactional
    public Workspace activateWorkspace(String id) {
        log.info("Activating workspace: {}", id);

        Workspace existing = workspaceRepository.findByIdProperty(id)
                .orElseThrow(() -> new IllegalArgumentException("Workspace not found: " + id));

        existing.setStatus(WorkspaceStatus.ACTIVE);
        existing.setUpdatedAt(LocalDateTime.now());

        return workspaceRepository.save(existing);
    }

    /**
     * Check if a workspace exists.
     */
    @Transactional(readOnly = true)
    public boolean workspaceExists(String id) {
        return workspaceRepository.existsByIdProperty(id);
    }

    /**
     * Get total count of workspaces.
     */
    @Transactional(readOnly = true)
    public long countWorkspaces() {
        return workspaceRepository.countWorkspaces();
    }

    /**
     * Get count of active workspaces.
     */
    @Transactional(readOnly = true)
    public long countActiveWorkspaces() {
        return workspaceRepository.countActiveWorkspaces();
    }

    /**
     * Generate a URL-safe workspace ID from name.
     */
    private String generateWorkspaceId(String name) {
        String baseId = name.toLowerCase()
                .replaceAll("[^a-z0-9]+", "-")
                .replaceAll("^-|-$", "");

        if (baseId.isEmpty()) {
            baseId = "workspace";
        }

        // Add short UUID suffix to ensure uniqueness
        String suffix = UUID.randomUUID().toString().substring(0, 8);
        return baseId + "-" + suffix;
    }
}
