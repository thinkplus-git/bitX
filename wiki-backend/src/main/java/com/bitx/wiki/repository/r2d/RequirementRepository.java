package com.bitx.wiki.repository.r2d;

import com.bitx.wiki.model.business.enums.RequirementStatus;
import com.bitx.wiki.model.business.r2d.Requirement;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Requirement entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface RequirementRepository extends Neo4jRepository<Requirement, String> {

    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId AND r.id = $id RETURN r")
    Optional<Requirement> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId AND r.id = $id RETURN COUNT(r) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId RETURN r ORDER BY r.name")
    List<Requirement> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId AND r.status = $status RETURN r ORDER BY r.name")
    List<Requirement> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") RequirementStatus status);

    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId AND r.digitalProductId = $digitalProductId RETURN r ORDER BY r.name")
    List<Requirement> findByWorkspaceIdAndDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);

    @Query("""
        MATCH (r:Requirement)
        WHERE r.workspaceId = $workspaceId AND (toLower(r.name) CONTAINS toLower($query) OR toLower(r.description) CONTAINS toLower($query))
        RETURN r ORDER BY r.name
        """)
    List<Requirement> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId AND r.id = $id DETACH DELETE r")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId RETURN COUNT(r)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId AND r.digitalProductId = $digitalProductId RETURN count(r)")
    long countByDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);

    @Query("MATCH (r:Requirement) WHERE r.workspaceId = $workspaceId AND r.digitalProductId = $digitalProductId AND r.status <> 'COMPLETED' AND r.status <> 'REJECTED' RETURN count(r)")
    long countOpenByDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);
}
