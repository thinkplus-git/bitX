package com.bitx.wiki.repository.r2d;

import com.bitx.wiki.model.business.enums.TestCaseStatus;
import com.bitx.wiki.model.business.r2d.TestCase;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for TestCase entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface TestCaseRepository extends Neo4jRepository<TestCase, String> {

    @Query("MATCH (tc:TestCase) WHERE tc.workspaceId = $workspaceId AND tc.id = $id RETURN tc")
    Optional<TestCase> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (tc:TestCase) WHERE tc.workspaceId = $workspaceId AND tc.id = $id RETURN COUNT(tc) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (tc:TestCase) WHERE tc.workspaceId = $workspaceId RETURN tc ORDER BY tc.name")
    List<TestCase> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (tc:TestCase) WHERE tc.workspaceId = $workspaceId AND tc.status = $status RETURN tc ORDER BY tc.name")
    List<TestCase> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") TestCaseStatus status);

    @Query("MATCH (tc:TestCase) WHERE tc.workspaceId = $workspaceId AND tc.requirementId = $requirementId RETURN tc ORDER BY tc.name")
    List<TestCase> findByWorkspaceIdAndRequirementId(@Param("workspaceId") String workspaceId, @Param("requirementId") String requirementId);

    @Query("MATCH (tc:TestCase) WHERE tc.workspaceId = $workspaceId AND tc.digitalProductId = $digitalProductId RETURN tc ORDER BY tc.name")
    List<TestCase> findByWorkspaceIdAndDigitalProductId(@Param("workspaceId") String workspaceId, @Param("digitalProductId") String digitalProductId);

    @Query("""
        MATCH (tc:TestCase)
        WHERE tc.workspaceId = $workspaceId AND (toLower(tc.name) CONTAINS toLower($query) OR toLower(tc.description) CONTAINS toLower($query))
        RETURN tc ORDER BY tc.name
        """)
    List<TestCase> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (tc:TestCase) WHERE tc.workspaceId = $workspaceId AND tc.id = $id DETACH DELETE tc")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (tc:TestCase) WHERE tc.workspaceId = $workspaceId RETURN COUNT(tc)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
