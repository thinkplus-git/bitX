package com.bitx.wiki.repository.s2p;

import com.bitx.wiki.model.business.enums.ProposalStatus;
import com.bitx.wiki.model.business.s2p.Proposal;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Proposal entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface ProposalRepository extends Neo4jRepository<Proposal, String> {

    @Query("MATCH (p:Proposal) WHERE p.workspaceId = $workspaceId AND p.id = $id RETURN p")
    Optional<Proposal> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (p:Proposal) WHERE p.workspaceId = $workspaceId AND p.id = $id RETURN COUNT(p) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (p:Proposal) WHERE p.workspaceId = $workspaceId RETURN p ORDER BY p.submissionDate DESC, p.name ASC")
    List<Proposal> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (p:Proposal) WHERE p.workspaceId = $workspaceId AND p.status = $status RETURN p ORDER BY p.submissionDate DESC")
    List<Proposal> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ProposalStatus status);

    @Query("MATCH (p:Proposal) WHERE p.workspaceId = $workspaceId AND p.demandId = $demandId RETURN p ORDER BY p.createdAt DESC")
    List<Proposal> findByWorkspaceIdAndDemandId(@Param("workspaceId") String workspaceId, @Param("demandId") String demandId);

    @Query("MATCH (p:Proposal) WHERE p.workspaceId = $workspaceId AND p.initiativeId = $initiativeId RETURN p ORDER BY p.createdAt DESC")
    List<Proposal> findByWorkspaceIdAndInitiativeId(@Param("workspaceId") String workspaceId, @Param("initiativeId") String initiativeId);

    @Query("""
        MATCH (p:Proposal)
        WHERE p.workspaceId = $workspaceId AND (toLower(p.name) CONTAINS toLower($query) OR toLower(p.description) CONTAINS toLower($query))
        RETURN p ORDER BY p.name
        """)
    List<Proposal> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (p:Proposal) WHERE p.workspaceId = $workspaceId AND p.id = $id DETACH DELETE p")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (p:Proposal) WHERE p.workspaceId = $workspaceId RETURN COUNT(p)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (p:Proposal) WHERE p.workspaceId = $workspaceId AND p.status = $status RETURN COUNT(p)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ProposalStatus status);
}
