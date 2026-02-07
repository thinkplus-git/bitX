package com.bitx.wiki.repository;

import com.bitx.wiki.model.business.d2c.Incident;
import com.bitx.wiki.model.business.enums.IncidentSeverity;
import com.bitx.wiki.model.business.enums.IncidentStatus;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Incident entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface IncidentRepository extends Neo4jRepository<Incident, String> {

    @Query("MATCH (i:Incident) WHERE i.workspaceId = $workspaceId AND i.id = $id RETURN i")
    Optional<Incident> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (i:Incident) WHERE i.workspaceId = $workspaceId AND i.id = $id RETURN COUNT(i) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (i:Incident) WHERE i.workspaceId = $workspaceId RETURN i ORDER BY i.reportedAt DESC")
    List<Incident> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (i:Incident) WHERE i.workspaceId = $workspaceId AND i.status = $status RETURN i ORDER BY i.reportedAt DESC")
    List<Incident> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") IncidentStatus status);

    @Query("MATCH (i:Incident) WHERE i.workspaceId = $workspaceId AND i.severity = $severity RETURN i ORDER BY i.reportedAt DESC")
    List<Incident> findByWorkspaceIdAndSeverity(@Param("workspaceId") String workspaceId, @Param("severity") IncidentSeverity severity);

    @Query("""
        MATCH (i:Incident)
        WHERE i.workspaceId = $workspaceId AND (toLower(i.title) CONTAINS toLower($query) OR toLower(i.description) CONTAINS toLower($query))
        RETURN i ORDER BY i.reportedAt DESC
        """)
    List<Incident> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (i:Incident)-[:ESCALATES_TO]->(p:Problem) WHERE i.workspaceId = $workspaceId AND i.id = $incidentId CREATE (i)-[:ESCALATES_TO]->(problem:Problem {id: $problemId})")
    void addEscalation(@Param("workspaceId") String workspaceId, @Param("incidentId") String incidentId, @Param("problemId") String problemId);

    @Query("MATCH (i:Incident) WHERE i.workspaceId = $workspaceId AND i.id = $id DETACH DELETE i")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (i:Incident) WHERE i.workspaceId = $workspaceId RETURN COUNT(i)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (i:Incident) WHERE i.workspaceId = $workspaceId AND i.status = $status RETURN COUNT(i)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") IncidentStatus status);
}
