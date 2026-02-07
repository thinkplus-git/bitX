package com.bitx.wiki.repository.r2d;

import com.bitx.wiki.model.business.enums.ServiceReleaseStatus;
import com.bitx.wiki.model.business.r2d.ServiceRelease;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for ServiceRelease entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface ServiceReleaseRepository extends Neo4jRepository<ServiceRelease, String> {

    @Query("MATCH (sr:ServiceRelease) WHERE sr.workspaceId = $workspaceId AND sr.id = $id RETURN sr")
    Optional<ServiceRelease> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (sr:ServiceRelease) WHERE sr.workspaceId = $workspaceId AND sr.id = $id RETURN COUNT(sr) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (sr:ServiceRelease) WHERE sr.workspaceId = $workspaceId RETURN sr ORDER BY sr.createdAt DESC")
    List<ServiceRelease> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (sr:ServiceRelease) WHERE sr.workspaceId = $workspaceId AND sr.status = $status RETURN sr ORDER BY sr.createdAt DESC")
    List<ServiceRelease> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ServiceReleaseStatus status);

    @Query("MATCH (sr:ServiceRelease) WHERE sr.workspaceId = $workspaceId AND sr.logicalServiceId = $logicalServiceId RETURN sr ORDER BY sr.createdAt DESC")
    List<ServiceRelease> findByWorkspaceIdAndLogicalServiceId(@Param("workspaceId") String workspaceId, @Param("logicalServiceId") String logicalServiceId);

    @Query("""
        MATCH (sr:ServiceRelease)
        WHERE sr.workspaceId = $workspaceId AND (toLower(sr.name) CONTAINS toLower($query) OR toLower(sr.version) CONTAINS toLower($query))
        RETURN sr ORDER BY sr.createdAt DESC
        """)
    List<ServiceRelease> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (sr:ServiceRelease) WHERE sr.workspaceId = $workspaceId AND sr.id = $id DETACH DELETE sr")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (sr:ServiceRelease) WHERE sr.workspaceId = $workspaceId RETURN COUNT(sr)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
