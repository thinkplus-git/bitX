package com.bitx.wiki.repository;

import com.bitx.wiki.model.business.d2c.Change;
import com.bitx.wiki.model.business.enums.ChangeStatus;
import com.bitx.wiki.model.business.enums.ChangeType;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Change entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface ChangeRepository extends Neo4jRepository<Change, String> {

    @Query("MATCH (c:Change) WHERE c.workspaceId = $workspaceId AND c.id = $id RETURN c")
    Optional<Change> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (c:Change) WHERE c.workspaceId = $workspaceId AND c.id = $id RETURN COUNT(c) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (c:Change) WHERE c.workspaceId = $workspaceId RETURN c ORDER BY c.createdAt DESC")
    List<Change> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (c:Change) WHERE c.workspaceId = $workspaceId AND c.status = $status RETURN c ORDER BY c.scheduledStart")
    List<Change> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ChangeStatus status);

    @Query("MATCH (c:Change) WHERE c.workspaceId = $workspaceId AND c.type = $type RETURN c ORDER BY c.createdAt DESC")
    List<Change> findByWorkspaceIdAndType(@Param("workspaceId") String workspaceId, @Param("type") ChangeType type);

    @Query("""
        MATCH (c:Change)
        WHERE c.workspaceId = $workspaceId AND (toLower(c.title) CONTAINS toLower($query) OR toLower(c.description) CONTAINS toLower($query))
        RETURN c ORDER BY c.createdAt DESC
        """)
    List<Change> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (c:Change) WHERE c.workspaceId = $workspaceId AND c.id = $id DETACH DELETE c")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (c:Change) WHERE c.workspaceId = $workspaceId RETURN COUNT(c)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
