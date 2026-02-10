package com.bitx.wiki.repository.d2c;

import com.bitx.wiki.model.business.d2c.Change;
import com.bitx.wiki.model.business.enums.ChangeStatus;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChangeRepository extends Neo4jRepository<Change, String> {

    @Query("MATCH (n:Change) WHERE n.workspaceId = $workspaceId AND n.id = $id RETURN n")
    Optional<Change> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:Change) WHERE n.workspaceId = $workspaceId RETURN n ORDER BY n.scheduledStart DESC")
    List<Change> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:Change) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN n ORDER BY n.scheduledStart DESC")
    List<Change> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ChangeStatus status);

    @Query("MATCH (n:Change) WHERE n.workspaceId = $workspaceId AND (toLower(n.name) CONTAINS toLower($query) OR toLower(n.description) CONTAINS toLower($query)) RETURN n ORDER BY n.scheduledStart DESC")
    List<Change> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (n:Change) WHERE n.workspaceId = $workspaceId AND n.id = $id DELETE n")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:Change) WHERE n.workspaceId = $workspaceId RETURN count(n)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:Change) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN count(n)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ChangeStatus status);

    // Digital Product linked queries
    @Query("MATCH (n:Change) WHERE n.workspaceId = $workspaceId AND n.digitalProductId = $digitalProductId RETURN n ORDER BY n.scheduledStart DESC")
    List<Change> findByWorkspaceIdAndDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);

    @Query("MATCH (n:Change) WHERE n.workspaceId = $workspaceId AND n.digitalProductId = $digitalProductId RETURN count(n)")
    long countByDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);

    @Query("MATCH (n:Change) WHERE n.workspaceId = $workspaceId AND n.digitalProductId = $digitalProductId AND n.status <> 'CLOSED' AND n.status <> 'CANCELLED' RETURN count(n)")
    long countOpenByDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);

    @Query("MATCH (n:Change) WHERE n.workspaceId = $workspaceId AND n.digitalProductId = $digitalProductId AND n.priority = 'CRITICAL' AND n.status <> 'CLOSED' AND n.status <> 'CANCELLED' RETURN count(n)")
    long countCriticalByDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);
}
