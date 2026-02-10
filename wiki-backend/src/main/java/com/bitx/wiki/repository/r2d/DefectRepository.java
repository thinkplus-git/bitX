package com.bitx.wiki.repository.r2d;

import com.bitx.wiki.model.business.enums.DefectSeverity;
import com.bitx.wiki.model.business.enums.DefectStatus;
import com.bitx.wiki.model.business.r2d.Defect;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Defect entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface DefectRepository extends Neo4jRepository<Defect, String> {

    @Query("MATCH (d:Defect) WHERE d.workspaceId = $workspaceId AND d.id = $id RETURN d")
    Optional<Defect> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (d:Defect) WHERE d.workspaceId = $workspaceId AND d.id = $id RETURN COUNT(d) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (d:Defect) WHERE d.workspaceId = $workspaceId RETURN d ORDER BY d.createdAt DESC")
    List<Defect> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (d:Defect) WHERE d.workspaceId = $workspaceId AND d.status = $status RETURN d ORDER BY d.createdAt DESC")
    List<Defect> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") DefectStatus status);

    @Query("MATCH (d:Defect) WHERE d.workspaceId = $workspaceId AND d.severity = $severity RETURN d ORDER BY d.createdAt DESC")
    List<Defect> findByWorkspaceIdAndSeverity(@Param("workspaceId") String workspaceId, @Param("severity") DefectSeverity severity);

    @Query("MATCH (d:Defect) WHERE d.workspaceId = $workspaceId AND d.assignee = $assignee RETURN d ORDER BY d.createdAt DESC")
    List<Defect> findByWorkspaceIdAndAssignee(@Param("workspaceId") String workspaceId, @Param("assignee") String assignee);

    @Query("MATCH (d:Defect) WHERE d.workspaceId = $workspaceId AND d.digitalProductId = $digitalProductId RETURN d ORDER BY d.createdAt DESC")
    List<Defect> findByWorkspaceIdAndDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);

    @Query("""
        MATCH (d:Defect)
        WHERE d.workspaceId = $workspaceId AND (toLower(d.name) CONTAINS toLower($query) OR toLower(d.description) CONTAINS toLower($query))
        RETURN d ORDER BY d.createdAt DESC
        """)
    List<Defect> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (d:Defect) WHERE d.workspaceId = $workspaceId AND d.id = $id DETACH DELETE d")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (d:Defect) WHERE d.workspaceId = $workspaceId RETURN COUNT(d)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (d:Defect) WHERE d.workspaceId = $workspaceId AND d.digitalProductId = $digitalProductId RETURN count(d)")
    long countByDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);

    @Query("MATCH (d:Defect) WHERE d.workspaceId = $workspaceId AND d.digitalProductId = $digitalProductId AND d.status <> 'CLOSED' AND d.status <> 'RESOLVED' RETURN count(d)")
    long countOpenByDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);

    @Query("MATCH (d:Defect) WHERE d.workspaceId = $workspaceId AND d.digitalProductId = $digitalProductId AND d.severity = 'CRITICAL' AND d.status <> 'CLOSED' AND d.status <> 'RESOLVED' RETURN count(d)")
    long countCriticalByDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);
}
