package com.bitx.wiki.repository.s2p;

import com.bitx.wiki.model.business.enums.BusinessCaseStatus;
import com.bitx.wiki.model.business.s2p.BusinessCase;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for BusinessCase entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface BusinessCaseRepository extends Neo4jRepository<BusinessCase, String> {

    @Query("MATCH (bc:BusinessCase) WHERE bc.workspaceId = $workspaceId AND bc.id = $id RETURN bc")
    Optional<BusinessCase> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (bc:BusinessCase) WHERE bc.workspaceId = $workspaceId AND bc.id = $id RETURN COUNT(bc) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (bc:BusinessCase) WHERE bc.workspaceId = $workspaceId RETURN bc ORDER BY bc.submissionDate DESC, bc.name ASC")
    List<BusinessCase> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (bc:BusinessCase) WHERE bc.workspaceId = $workspaceId AND bc.status = $status RETURN bc ORDER BY bc.submissionDate DESC, bc.name ASC")
    List<BusinessCase> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") BusinessCaseStatus status);

    @Query("MATCH (bc:BusinessCase) WHERE bc.workspaceId = $workspaceId AND bc.proposalId = $proposalId RETURN bc ORDER BY bc.version DESC")
    List<BusinessCase> findByWorkspaceIdAndProposalId(@Param("workspaceId") String workspaceId, @Param("proposalId") String proposalId);

    @Query("""
        MATCH (bc:BusinessCase)
        WHERE bc.workspaceId = $workspaceId AND (toLower(bc.name) CONTAINS toLower($query) OR toLower(bc.description) CONTAINS toLower($query) OR toLower(bc.executiveSummary) CONTAINS toLower($query))
        RETURN bc ORDER BY bc.name
        """)
    List<BusinessCase> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (bc:BusinessCase) WHERE bc.workspaceId = $workspaceId AND bc.id = $id DETACH DELETE bc")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (bc:BusinessCase) WHERE bc.workspaceId = $workspaceId RETURN COUNT(bc)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (bc:BusinessCase) WHERE bc.workspaceId = $workspaceId AND bc.status = $status RETURN COUNT(bc)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") BusinessCaseStatus status);
}
