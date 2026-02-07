package com.bitx.wiki.repository.r2d;

import com.bitx.wiki.model.business.enums.LogicalServiceStatus;
import com.bitx.wiki.model.business.r2d.LogicalService;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for LogicalService entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface LogicalServiceRepository extends Neo4jRepository<LogicalService, String> {

    @Query("MATCH (ls:LogicalService) WHERE ls.workspaceId = $workspaceId AND ls.id = $id RETURN ls")
    Optional<LogicalService> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (ls:LogicalService) WHERE ls.workspaceId = $workspaceId AND ls.id = $id RETURN COUNT(ls) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (ls:LogicalService) WHERE ls.workspaceId = $workspaceId RETURN ls ORDER BY ls.name")
    List<LogicalService> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (ls:LogicalService) WHERE ls.workspaceId = $workspaceId AND ls.status = $status RETURN ls ORDER BY ls.name")
    List<LogicalService> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") LogicalServiceStatus status);

    @Query("MATCH (ls:LogicalService) WHERE ls.workspaceId = $workspaceId AND ls.digitalProductId = $digitalProductId RETURN ls ORDER BY ls.name")
    List<LogicalService> findByWorkspaceIdAndDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);

    @Query("""
        MATCH (ls:LogicalService)
        WHERE ls.workspaceId = $workspaceId AND (toLower(ls.name) CONTAINS toLower($query) OR toLower(ls.description) CONTAINS toLower($query))
        RETURN ls ORDER BY ls.name
        """)
    List<LogicalService> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (ls:LogicalService) WHERE ls.workspaceId = $workspaceId AND ls.id = $id DETACH DELETE ls")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (ls:LogicalService) WHERE ls.workspaceId = $workspaceId RETURN COUNT(ls)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
