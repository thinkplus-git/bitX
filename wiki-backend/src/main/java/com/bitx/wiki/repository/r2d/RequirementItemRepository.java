package com.bitx.wiki.repository.r2d;

import com.bitx.wiki.model.business.enums.RequirementStatus;
import com.bitx.wiki.model.business.r2d.RequirementItem;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for RequirementItem entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface RequirementItemRepository extends Neo4jRepository<RequirementItem, String> {

    @Query("MATCH (ri:RequirementItem) WHERE ri.workspaceId = $workspaceId AND ri.id = $id RETURN ri")
    Optional<RequirementItem> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (ri:RequirementItem) WHERE ri.workspaceId = $workspaceId AND ri.id = $id RETURN COUNT(ri) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (ri:RequirementItem) WHERE ri.workspaceId = $workspaceId RETURN ri ORDER BY ri.sequence")
    List<RequirementItem> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (ri:RequirementItem) WHERE ri.workspaceId = $workspaceId AND ri.status = $status RETURN ri ORDER BY ri.sequence")
    List<RequirementItem> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") RequirementStatus status);

    @Query("MATCH (ri:RequirementItem) WHERE ri.workspaceId = $workspaceId AND ri.requirementId = $requirementId RETURN ri ORDER BY ri.sequence")
    List<RequirementItem> findByWorkspaceIdAndRequirementId(@Param("workspaceId") String workspaceId, @Param("requirementId") String requirementId);

    @Query("""
        MATCH (ri:RequirementItem)
        WHERE ri.workspaceId = $workspaceId AND (toLower(ri.name) CONTAINS toLower($query) OR toLower(ri.description) CONTAINS toLower($query))
        RETURN ri ORDER BY ri.sequence
        """)
    List<RequirementItem> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (ri:RequirementItem) WHERE ri.workspaceId = $workspaceId AND ri.id = $id DETACH DELETE ri")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (ri:RequirementItem) WHERE ri.workspaceId = $workspaceId RETURN COUNT(ri)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
