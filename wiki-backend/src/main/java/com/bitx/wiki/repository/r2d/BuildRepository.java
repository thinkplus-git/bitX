package com.bitx.wiki.repository.r2d;

import com.bitx.wiki.model.business.enums.BuildStatus;
import com.bitx.wiki.model.business.r2d.Build;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Build entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface BuildRepository extends Neo4jRepository<Build, String> {

    @Query("MATCH (b:Build) WHERE b.workspaceId = $workspaceId AND b.id = $id RETURN b")
    Optional<Build> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (b:Build) WHERE b.workspaceId = $workspaceId AND b.id = $id RETURN COUNT(b) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (b:Build) WHERE b.workspaceId = $workspaceId RETURN b ORDER BY b.createdAt DESC")
    List<Build> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (b:Build) WHERE b.workspaceId = $workspaceId AND b.status = $status RETURN b ORDER BY b.createdAt DESC")
    List<Build> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") BuildStatus status);

    @Query("MATCH (b:Build) WHERE b.workspaceId = $workspaceId AND b.sourceCodeId = $sourceCodeId RETURN b ORDER BY b.createdAt DESC")
    List<Build> findByWorkspaceIdAndSourceCodeId(@Param("workspaceId") String workspaceId, @Param("sourceCodeId") String sourceCodeId);

    @Query("MATCH (b:Build) WHERE b.workspaceId = $workspaceId AND b.digitalProductId = $digitalProductId RETURN b ORDER BY b.createdAt DESC")
    List<Build> findByWorkspaceIdAndDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);

    @Query("""
        MATCH (b:Build)
        WHERE b.workspaceId = $workspaceId AND (toLower(b.name) CONTAINS toLower($query) OR toLower(b.buildNumber) CONTAINS toLower($query))
        RETURN b ORDER BY b.createdAt DESC
        """)
    List<Build> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (b:Build) WHERE b.workspaceId = $workspaceId AND b.id = $id DETACH DELETE b")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (b:Build) WHERE b.workspaceId = $workspaceId RETURN COUNT(b)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
