package com.bitx.wiki.repository.s2p;

import com.bitx.wiki.model.business.enums.BudgetStatus;
import com.bitx.wiki.model.business.s2p.Budget;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Budget entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface BudgetRepository extends Neo4jRepository<Budget, String> {

    @Query("MATCH (b:Budget) WHERE b.workspaceId = $workspaceId AND b.id = $id RETURN b")
    Optional<Budget> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (b:Budget) WHERE b.workspaceId = $workspaceId AND b.id = $id RETURN COUNT(b) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (b:Budget) WHERE b.workspaceId = $workspaceId RETURN b ORDER BY b.fiscalYear DESC, b.name ASC")
    List<Budget> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (b:Budget) WHERE b.workspaceId = $workspaceId AND b.status = $status RETURN b ORDER BY b.fiscalYear DESC, b.name ASC")
    List<Budget> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") BudgetStatus status);

    @Query("MATCH (b:Budget) WHERE b.workspaceId = $workspaceId AND b.fiscalYear = $fiscalYear RETURN b ORDER BY b.name ASC")
    List<Budget> findByWorkspaceIdAndFiscalYear(@Param("workspaceId") String workspaceId, @Param("fiscalYear") Integer fiscalYear);

    @Query("MATCH (b:Budget) WHERE b.workspaceId = $workspaceId AND b.initiativeId = $initiativeId RETURN b ORDER BY b.fiscalYear DESC")
    List<Budget> findByWorkspaceIdAndInitiativeId(@Param("workspaceId") String workspaceId, @Param("initiativeId") String initiativeId);

    @Query("MATCH (b:Budget) WHERE b.workspaceId = $workspaceId AND b.projectId = $projectId RETURN b ORDER BY b.fiscalYear DESC")
    List<Budget> findByWorkspaceIdAndProjectId(@Param("workspaceId") String workspaceId, @Param("projectId") String projectId);

    @Query("""
        MATCH (b:Budget)
        WHERE b.workspaceId = $workspaceId AND (toLower(b.name) CONTAINS toLower($query) OR toLower(b.description) CONTAINS toLower($query))
        RETURN b ORDER BY b.name
        """)
    List<Budget> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (b:Budget) WHERE b.workspaceId = $workspaceId AND b.id = $id DETACH DELETE b")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (b:Budget) WHERE b.workspaceId = $workspaceId RETURN COUNT(b)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
