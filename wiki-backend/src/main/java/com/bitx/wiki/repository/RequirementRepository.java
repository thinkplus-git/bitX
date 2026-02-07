package com.bitx.wiki.repository;

import com.bitx.wiki.model.business.Requirement;
import com.bitx.wiki.model.business.enums.Priority;
import com.bitx.wiki.model.business.enums.RequirementStatus;
import com.bitx.wiki.model.business.enums.RequirementType;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Requirement entities.
 * Provides CRUD operations and custom queries for requirements management.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface RequirementRepository extends Neo4jRepository<Requirement, String> {

    /**
     * Find a requirement by workspace and business ID.
     */
    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId AND r.id = $id RETURN r")
    Optional<Requirement> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    /**
     * Check if a requirement exists by workspace and business ID.
     */
    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId AND r.id = $id RETURN COUNT(r) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    /**
     * Find all requirements in a workspace ordered by ID.
     */
    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId RETURN r ORDER BY r.id")
    List<Requirement> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    /**
     * Find all requirements in a workspace ordered by creation date (newest first).
     */
    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId RETURN r ORDER BY r.createdAt DESC")
    List<Requirement> findByWorkspaceIdOrderByCreatedAtDesc(@Param("workspaceId") String workspaceId);

    /**
     * Find requirements by workspace and type.
     */
    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId AND r.type = $type RETURN r ORDER BY r.id")
    List<Requirement> findByWorkspaceIdAndType(@Param("workspaceId") String workspaceId, @Param("type") RequirementType type);

    /**
     * Find requirements by workspace and status.
     */
    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId AND r.status = $status RETURN r ORDER BY r.id")
    List<Requirement> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") RequirementStatus status);

    /**
     * Find requirements by workspace and priority.
     */
    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId AND r.priority = $priority RETURN r ORDER BY r.id")
    List<Requirement> findByWorkspaceIdAndPriority(@Param("workspaceId") String workspaceId, @Param("priority") Priority priority);

    /**
     * Search requirements by title or description (case-insensitive).
     */
    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId AND (toLower(r.title) CONTAINS toLower($query) OR toLower(r.description) CONTAINS toLower($query)) RETURN r ORDER BY r.id")
    List<Requirement> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    /**
     * Find requirements that depend on a specific requirement.
     */
    @Query("MATCH (r:Requirement)-[:DEPENDS_ON]->(target:Requirement) WHERE r.workspaceId = $workspaceId AND target.id = $requirementId RETURN r")
    List<Requirement> findDependentRequirements(@Param("workspaceId") String workspaceId, @Param("requirementId") String requirementId);

    /**
     * Find requirements that a specific requirement depends on.
     */
    @Query("MATCH (r:Requirement)-[:DEPENDS_ON]->(dependency:Requirement) WHERE r.workspaceId = $workspaceId AND r.id = $requirementId RETURN dependency")
    List<Requirement> findDependencies(@Param("workspaceId") String workspaceId, @Param("requirementId") String requirementId);

    /**
     * Find child requirements of a parent requirement.
     */
    @Query("MATCH (parent:Requirement)-[:PARENT_OF]->(child:Requirement) WHERE parent.workspaceId = $workspaceId AND parent.id = $parentId RETURN child")
    List<Requirement> findChildren(@Param("workspaceId") String workspaceId, @Param("parentId") String parentId);

    /**
     * Find requirements traced to a specific requirement.
     */
    @Query("MATCH (r:Requirement)-[:TRACES_TO]->(target:Requirement) WHERE r.workspaceId = $workspaceId AND r.id = $requirementId RETURN target")
    List<Requirement> findTracedRequirements(@Param("workspaceId") String workspaceId, @Param("requirementId") String requirementId);

    /**
     * Add a dependency relationship between requirements.
     */
    @Query("MATCH (r:Requirement), (dependency:Requirement) WHERE r.workspaceId = $workspaceId AND r.id = $requirementId AND dependency.workspaceId = $workspaceId AND dependency.id = $dependencyId CREATE (r)-[:DEPENDS_ON]->(dependency)")
    void addDependency(@Param("workspaceId") String workspaceId, @Param("requirementId") String requirementId, @Param("dependencyId") String dependencyId);

    /**
     * Remove a dependency relationship between requirements.
     */
    @Query("MATCH (r:Requirement)-[rel:DEPENDS_ON]->(dependency:Requirement) WHERE r.workspaceId = $workspaceId AND r.id = $requirementId AND dependency.id = $dependencyId DELETE rel")
    void removeDependency(@Param("workspaceId") String workspaceId, @Param("requirementId") String requirementId, @Param("dependencyId") String dependencyId);

    /**
     * Add a parent-child relationship between requirements.
     */
    @Query("MATCH (parent:Requirement), (child:Requirement) WHERE parent.workspaceId = $workspaceId AND parent.id = $parentId AND child.workspaceId = $workspaceId AND child.id = $childId CREATE (parent)-[:PARENT_OF]->(child)")
    void addChild(@Param("workspaceId") String workspaceId, @Param("parentId") String parentId, @Param("childId") String childId);

    /**
     * Add a trace relationship between requirements.
     */
    @Query("MATCH (source:Requirement), (target:Requirement) WHERE source.workspaceId = $workspaceId AND source.id = $sourceId AND target.workspaceId = $workspaceId AND target.id = $targetId CREATE (source)-[:TRACES_TO]->(target)")
    void addTrace(@Param("workspaceId") String workspaceId, @Param("sourceId") String sourceId, @Param("targetId") String targetId);

    /**
     * Delete by workspace and business ID.
     */
    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId AND r.id = $id DETACH DELETE r")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    /**
     * Delete all requirements in a workspace.
     */
    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId DETACH DELETE r")
    void deleteAllByWorkspaceId(@Param("workspaceId") String workspaceId);

    /**
     * Count requirements in a workspace.
     */
    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId RETURN COUNT(r)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    /**
     * Count requirements by workspace and status.
     */
    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId AND r.status = $status RETURN COUNT(r)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") RequirementStatus status);

    /**
     * Get traceability matrix data for a workspace.
     */
    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId OPTIONAL MATCH (r)-[:DEPENDS_ON]->(dep:Requirement) OPTIONAL MATCH (r)-[:TRACES_TO]->(trace:Requirement) RETURN r, collect(DISTINCT dep) as dependencies, collect(DISTINCT trace) as traces")
    List<Requirement> getTraceabilityMatrix(@Param("workspaceId") String workspaceId);
}
