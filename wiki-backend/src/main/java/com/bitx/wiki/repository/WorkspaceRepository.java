package com.bitx.wiki.repository;

import com.bitx.wiki.model.business.Workspace;
import com.bitx.wiki.model.business.enums.WorkspaceStatus;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Workspace entities.
 * Provides CRUD operations and custom queries for workspace management.
 */
@Repository
public interface WorkspaceRepository extends Neo4jRepository<Workspace, String> {

    /**
     * Find a workspace by its business ID.
     */
    @Query("MATCH (w:Workspace) WHERE w.id = $id RETURN w")
    Optional<Workspace> findByIdProperty(@Param("id") String id);

    /**
     * Check if a workspace exists by business ID.
     */
    @Query("MATCH (w:Workspace) WHERE w.id = $id RETURN COUNT(w) > 0")
    boolean existsByIdProperty(@Param("id") String id);

    /**
     * Find a workspace by name (case-insensitive).
     */
    @Query("MATCH (w:Workspace) WHERE toLower(w.name) = toLower($name) RETURN w")
    Optional<Workspace> findByNameIgnoreCase(@Param("name") String name);

    /**
     * Check if a workspace with name exists (case-insensitive).
     */
    @Query("MATCH (w:Workspace) WHERE toLower(w.name) = toLower($name) RETURN COUNT(w) > 0")
    boolean existsByNameIgnoreCase(@Param("name") String name);

    /**
     * Check if a workspace with name exists excluding a specific ID (for updates).
     */
    @Query("MATCH (w:Workspace) WHERE toLower(w.name) = toLower($name) AND w.id <> $excludeId RETURN COUNT(w) > 0")
    boolean existsByNameIgnoreCaseExcludingId(@Param("name") String name, @Param("excludeId") String excludeId);

    /**
     * Find all workspaces ordered by name.
     */
    @Query("MATCH (w:Workspace) RETURN w ORDER BY w.name")
    List<Workspace> findAllOrderByName();

    /**
     * Find workspaces by status.
     */
    @Query("MATCH (w:Workspace) WHERE w.status = $status RETURN w ORDER BY w.name")
    List<Workspace> findByStatus(@Param("status") WorkspaceStatus status);

    /**
     * Find active workspaces.
     */
    @Query("MATCH (w:Workspace) WHERE w.status = 'ACTIVE' RETURN w ORDER BY w.name")
    List<Workspace> findActiveWorkspaces();

    /**
     * Search workspaces by name or description (case-insensitive).
     */
    @Query("MATCH (w:Workspace) WHERE toLower(w.name) CONTAINS toLower($query) OR toLower(w.description) CONTAINS toLower($query) RETURN w ORDER BY w.name")
    List<Workspace> searchByQuery(@Param("query") String query);

    /**
     * Delete by business ID.
     */
    @Query("MATCH (w:Workspace) WHERE w.id = $id DELETE w")
    void deleteByIdProperty(@Param("id") String id);

    /**
     * Count all workspaces.
     */
    @Query("MATCH (w:Workspace) RETURN COUNT(w)")
    long countWorkspaces();

    /**
     * Count active workspaces.
     */
    @Query("MATCH (w:Workspace) WHERE w.status = 'ACTIVE' RETURN COUNT(w)")
    long countActiveWorkspaces();
}
