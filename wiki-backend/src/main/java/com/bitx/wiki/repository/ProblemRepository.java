package com.bitx.wiki.repository;

import com.bitx.wiki.model.business.d2c.Problem;
import com.bitx.wiki.model.business.enums.ProblemStatus;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Problem entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface ProblemRepository extends Neo4jRepository<Problem, String> {

    @Query("MATCH (p:Problem) WHERE p.workspaceId = $workspaceId AND p.id = $id RETURN p")
    Optional<Problem> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (p:Problem) WHERE p.workspaceId = $workspaceId AND p.id = $id RETURN COUNT(p) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (p:Problem) WHERE p.workspaceId = $workspaceId RETURN p ORDER BY p.createdAt DESC")
    List<Problem> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (p:Problem) WHERE p.workspaceId = $workspaceId AND p.status = $status RETURN p ORDER BY p.createdAt DESC")
    List<Problem> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ProblemStatus status);

    @Query("""
        MATCH (p:Problem)
        WHERE p.workspaceId = $workspaceId AND (toLower(p.title) CONTAINS toLower($query) OR toLower(p.description) CONTAINS toLower($query))
        RETURN p ORDER BY p.createdAt DESC
        """)
    List<Problem> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (p:Problem) WHERE p.workspaceId = $workspaceId AND p.id = $id DETACH DELETE p")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (p:Problem) WHERE p.workspaceId = $workspaceId RETURN COUNT(p)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
