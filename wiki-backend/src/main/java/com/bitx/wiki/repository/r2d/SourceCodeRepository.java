package com.bitx.wiki.repository.r2d;

import com.bitx.wiki.model.business.enums.SourceCodeStatus;
import com.bitx.wiki.model.business.r2d.SourceCode;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for SourceCode entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface SourceCodeRepository extends Neo4jRepository<SourceCode, String> {

    @Query("MATCH (sc:SourceCode) WHERE sc.workspaceId = $workspaceId AND sc.id = $id RETURN sc")
    Optional<SourceCode> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (sc:SourceCode) WHERE sc.workspaceId = $workspaceId AND sc.id = $id RETURN COUNT(sc) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (sc:SourceCode) WHERE sc.workspaceId = $workspaceId RETURN sc ORDER BY sc.name")
    List<SourceCode> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (sc:SourceCode) WHERE sc.workspaceId = $workspaceId AND sc.status = $status RETURN sc ORDER BY sc.name")
    List<SourceCode> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") SourceCodeStatus status);

    @Query("MATCH (sc:SourceCode) WHERE sc.workspaceId = $workspaceId AND sc.digitalProductId = $digitalProductId RETURN sc ORDER BY sc.name")
    List<SourceCode> findByWorkspaceIdAndDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);

    @Query("""
        MATCH (sc:SourceCode)
        WHERE sc.workspaceId = $workspaceId AND (toLower(sc.name) CONTAINS toLower($query) OR toLower(sc.description) CONTAINS toLower($query))
        RETURN sc ORDER BY sc.name
        """)
    List<SourceCode> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (sc:SourceCode) WHERE sc.workspaceId = $workspaceId AND sc.id = $id DETACH DELETE sc")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (sc:SourceCode) WHERE sc.workspaceId = $workspaceId RETURN COUNT(sc)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
