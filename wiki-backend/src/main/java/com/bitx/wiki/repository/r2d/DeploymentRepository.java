package com.bitx.wiki.repository.r2d;

import com.bitx.wiki.model.business.enums.DeploymentStatus;
import com.bitx.wiki.model.business.r2d.Deployment;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Deployment entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface DeploymentRepository extends Neo4jRepository<Deployment, String> {

    @Query("MATCH (d:Deployment) WHERE d.workspaceId = $workspaceId AND d.id = $id RETURN d")
    Optional<Deployment> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (d:Deployment) WHERE d.workspaceId = $workspaceId AND d.id = $id RETURN COUNT(d) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (d:Deployment) WHERE d.workspaceId = $workspaceId RETURN d ORDER BY d.createdAt DESC")
    List<Deployment> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (d:Deployment) WHERE d.workspaceId = $workspaceId AND d.status = $status RETURN d ORDER BY d.createdAt DESC")
    List<Deployment> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") DeploymentStatus status);

    @Query("MATCH (d:Deployment) WHERE d.workspaceId = $workspaceId AND d.releaseId = $releaseId RETURN d ORDER BY d.createdAt DESC")
    List<Deployment> findByWorkspaceIdAndReleaseId(@Param("workspaceId") String workspaceId, @Param("releaseId") String releaseId);

    @Query("MATCH (d:Deployment) WHERE d.workspaceId = $workspaceId AND d.environmentId = $environmentId RETURN d ORDER BY d.createdAt DESC")
    List<Deployment> findByWorkspaceIdAndEnvironmentId(@Param("workspaceId") String workspaceId, @Param("environmentId") String environmentId);

    @Query("""
        MATCH (d:Deployment)
        WHERE d.workspaceId = $workspaceId AND (toLower(d.name) CONTAINS toLower($query) OR toLower(d.version) CONTAINS toLower($query))
        RETURN d ORDER BY d.createdAt DESC
        """)
    List<Deployment> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (d:Deployment) WHERE d.workspaceId = $workspaceId AND d.id = $id DETACH DELETE d")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (d:Deployment) WHERE d.workspaceId = $workspaceId RETURN COUNT(d)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
