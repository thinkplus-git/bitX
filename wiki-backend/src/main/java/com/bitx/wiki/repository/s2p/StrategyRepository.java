package com.bitx.wiki.repository.s2p;

import com.bitx.wiki.model.business.enums.StrategyStatus;
import com.bitx.wiki.model.business.s2p.Strategy;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Strategy entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface StrategyRepository extends Neo4jRepository<Strategy, String> {

    @Query("MATCH (s:Strategy) WHERE s.workspaceId = $workspaceId AND s.id = $id RETURN s")
    Optional<Strategy> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (s:Strategy) WHERE s.workspaceId = $workspaceId AND s.id = $id RETURN COUNT(s) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (s:Strategy) WHERE s.workspaceId = $workspaceId RETURN s ORDER BY s.priority ASC, s.name ASC")
    List<Strategy> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (s:Strategy) WHERE s.workspaceId = $workspaceId AND s.status = $status RETURN s ORDER BY s.priority ASC, s.name ASC")
    List<Strategy> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") StrategyStatus status);

    @Query("""
        MATCH (s:Strategy)
        WHERE s.workspaceId = $workspaceId AND (toLower(s.name) CONTAINS toLower($query) OR toLower(s.description) CONTAINS toLower($query) OR toLower(s.vision) CONTAINS toLower($query))
        RETURN s ORDER BY s.name
        """)
    List<Strategy> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (s:Strategy) WHERE s.workspaceId = $workspaceId AND s.id = $id DETACH DELETE s")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (s:Strategy) WHERE s.workspaceId = $workspaceId RETURN COUNT(s)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (s:Strategy) WHERE s.workspaceId = $workspaceId AND s.status = $status RETURN COUNT(s)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") StrategyStatus status);
}
