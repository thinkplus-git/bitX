package com.bitx.wiki.repository.d2c;

import com.bitx.wiki.model.business.d2c.Incident;
import com.bitx.wiki.model.business.enums.IncidentStatus;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IncidentRepository extends Neo4jRepository<Incident, String> {

    @Query("MATCH (n:Incident) WHERE n.workspaceId = $workspaceId AND n.id = $id RETURN n")
    Optional<Incident> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:Incident) WHERE n.workspaceId = $workspaceId RETURN n ORDER BY n.reportedAt DESC")
    List<Incident> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:Incident) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN n ORDER BY n.reportedAt DESC")
    List<Incident> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") IncidentStatus status);

    @Query("MATCH (n:Incident) WHERE n.workspaceId = $workspaceId AND n.assignedTo = $assignedTo RETURN n ORDER BY n.reportedAt DESC")
    List<Incident> findByWorkspaceIdAndAssignedTo(@Param("workspaceId") String workspaceId, @Param("assignedTo") String assignedTo);

    @Query("MATCH (n:Incident) WHERE n.workspaceId = $workspaceId AND (toLower(n.name) CONTAINS toLower($query) OR toLower(n.description) CONTAINS toLower($query)) RETURN n ORDER BY n.reportedAt DESC")
    List<Incident> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (n:Incident) WHERE n.workspaceId = $workspaceId AND n.id = $id DELETE n")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:Incident) WHERE n.workspaceId = $workspaceId RETURN count(n)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:Incident) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN count(n)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") IncidentStatus status);

    // Digital Product linked queries
    @Query("MATCH (n:Incident) WHERE n.workspaceId = $workspaceId AND n.digitalProductId = $digitalProductId RETURN n ORDER BY n.reportedAt DESC")
    List<Incident> findByWorkspaceIdAndDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);

    @Query("MATCH (n:Incident) WHERE n.workspaceId = $workspaceId AND n.digitalProductId = $digitalProductId RETURN count(n)")
    long countByDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);

    @Query("MATCH (n:Incident) WHERE n.workspaceId = $workspaceId AND n.digitalProductId = $digitalProductId AND n.status <> 'RESOLVED' AND n.status <> 'CLOSED' RETURN count(n)")
    long countOpenByDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);

    @Query("MATCH (n:Incident) WHERE n.workspaceId = $workspaceId AND n.digitalProductId = $digitalProductId AND n.priority = 'CRITICAL' AND n.status <> 'RESOLVED' AND n.status <> 'CLOSED' RETURN count(n)")
    long countCriticalByDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);
}
