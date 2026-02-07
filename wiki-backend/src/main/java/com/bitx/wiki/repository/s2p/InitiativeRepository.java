package com.bitx.wiki.repository.s2p;

import com.bitx.wiki.model.business.enums.InitiativeStatus;
import com.bitx.wiki.model.business.s2p.Initiative;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Initiative entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface InitiativeRepository extends Neo4jRepository<Initiative, String> {

    @Query("MATCH (i:Initiative) WHERE i.workspaceId = $workspaceId AND i.id = $id RETURN i")
    Optional<Initiative> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (i:Initiative) WHERE i.workspaceId = $workspaceId AND i.id = $id RETURN COUNT(i) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (i:Initiative) WHERE i.workspaceId = $workspaceId RETURN i ORDER BY i.priority ASC, i.name ASC")
    List<Initiative> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (i:Initiative) WHERE i.workspaceId = $workspaceId AND i.status = $status RETURN i ORDER BY i.priority ASC, i.name ASC")
    List<Initiative> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") InitiativeStatus status);

    @Query("MATCH (i:Initiative) WHERE i.workspaceId = $workspaceId AND i.strategyId = $strategyId RETURN i ORDER BY i.priority ASC")
    List<Initiative> findByWorkspaceIdAndStrategyId(@Param("workspaceId") String workspaceId, @Param("strategyId") String strategyId);

    @Query("""
        MATCH (i:Initiative)
        WHERE i.workspaceId = $workspaceId AND (toLower(i.name) CONTAINS toLower($query) OR toLower(i.description) CONTAINS toLower($query))
        RETURN i ORDER BY i.name
        """)
    List<Initiative> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (i:Initiative) WHERE i.workspaceId = $workspaceId AND i.id = $id DETACH DELETE i")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (i:Initiative) WHERE i.workspaceId = $workspaceId RETURN COUNT(i)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (i:Initiative) WHERE i.workspaceId = $workspaceId AND i.status = $status RETURN COUNT(i)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") InitiativeStatus status);
}
