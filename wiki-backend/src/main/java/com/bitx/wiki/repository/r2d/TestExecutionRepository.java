package com.bitx.wiki.repository.r2d;

import com.bitx.wiki.model.business.enums.TestExecutionStatus;
import com.bitx.wiki.model.business.r2d.TestExecution;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for TestExecution entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface TestExecutionRepository extends Neo4jRepository<TestExecution, String> {

    @Query("MATCH (te:TestExecution) WHERE te.workspaceId = $workspaceId AND te.id = $id RETURN te")
    Optional<TestExecution> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (te:TestExecution) WHERE te.workspaceId = $workspaceId AND te.id = $id RETURN COUNT(te) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (te:TestExecution) WHERE te.workspaceId = $workspaceId RETURN te ORDER BY te.executedAt DESC")
    List<TestExecution> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (te:TestExecution) WHERE te.workspaceId = $workspaceId AND te.status = $status RETURN te ORDER BY te.executedAt DESC")
    List<TestExecution> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") TestExecutionStatus status);

    @Query("MATCH (te:TestExecution) WHERE te.workspaceId = $workspaceId AND te.testCaseId = $testCaseId RETURN te ORDER BY te.executedAt DESC")
    List<TestExecution> findByWorkspaceIdAndTestCaseId(@Param("workspaceId") String workspaceId, @Param("testCaseId") String testCaseId);

    @Query("MATCH (te:TestExecution) WHERE te.workspaceId = $workspaceId AND te.buildId = $buildId RETURN te ORDER BY te.executedAt DESC")
    List<TestExecution> findByWorkspaceIdAndBuildId(@Param("workspaceId") String workspaceId, @Param("buildId") String buildId);

    @Query("MATCH (te:TestExecution) WHERE te.workspaceId = $workspaceId AND te.releaseId = $releaseId RETURN te ORDER BY te.executedAt DESC")
    List<TestExecution> findByWorkspaceIdAndReleaseId(@Param("workspaceId") String workspaceId, @Param("releaseId") String releaseId);

    @Query("""
        MATCH (te:TestExecution)
        WHERE te.workspaceId = $workspaceId AND (toLower(te.name) CONTAINS toLower($query) OR toLower(te.actualResult) CONTAINS toLower($query))
        RETURN te ORDER BY te.executedAt DESC
        """)
    List<TestExecution> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (te:TestExecution) WHERE te.workspaceId = $workspaceId AND te.id = $id DETACH DELETE te")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (te:TestExecution) WHERE te.workspaceId = $workspaceId RETURN COUNT(te)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
