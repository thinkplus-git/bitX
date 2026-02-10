package com.bitx.wiki.repository.r2d;

import com.bitx.wiki.model.business.enums.ReleaseStatus;
import com.bitx.wiki.model.business.r2d.Release;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Release entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface ReleaseRepository extends Neo4jRepository<Release, String> {

    @Query("MATCH (r:Release) WHERE r.workspaceId = $workspaceId AND r.id = $id RETURN r")
    Optional<Release> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (r:Release) WHERE r.workspaceId = $workspaceId AND r.id = $id RETURN COUNT(r) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (r:Release) WHERE r.workspaceId = $workspaceId RETURN r ORDER BY r.createdAt DESC")
    List<Release> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (r:Release) WHERE r.workspaceId = $workspaceId AND r.status = $status RETURN r ORDER BY r.createdAt DESC")
    List<Release> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ReleaseStatus status);

    @Query("MATCH (r:Release) WHERE r.workspaceId = $workspaceId AND r.digitalProductId = $digitalProductId RETURN r ORDER BY r.createdAt DESC")
    List<Release> findByWorkspaceIdAndDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);

    @Query("""
        MATCH (r:Release)
        WHERE r.workspaceId = $workspaceId AND (toLower(r.name) CONTAINS toLower($query) OR toLower(r.version) CONTAINS toLower($query))
        RETURN r ORDER BY r.createdAt DESC
        """)
    List<Release> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (r:Release) WHERE r.workspaceId = $workspaceId AND r.id = $id DETACH DELETE r")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (r:Release) WHERE r.workspaceId = $workspaceId RETURN COUNT(r)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (r:Release) WHERE r.workspaceId = $workspaceId AND r.digitalProductId = $digitalProductId RETURN count(r)")
    long countByDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);

    @Query("MATCH (r:Release) WHERE r.workspaceId = $workspaceId AND r.digitalProductId = $digitalProductId AND r.status <> 'RELEASED' AND r.status <> 'CANCELLED' RETURN count(r)")
    long countPendingByDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);
}
