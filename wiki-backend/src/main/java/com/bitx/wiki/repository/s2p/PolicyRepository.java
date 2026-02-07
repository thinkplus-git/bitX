package com.bitx.wiki.repository.s2p;

import com.bitx.wiki.model.business.enums.PolicyStatus;
import com.bitx.wiki.model.business.s2p.Policy;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Policy entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface PolicyRepository extends Neo4jRepository<Policy, String> {

    @Query("MATCH (p:Policy) WHERE p.workspaceId = $workspaceId AND p.id = $id RETURN p")
    Optional<Policy> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (p:Policy) WHERE p.workspaceId = $workspaceId AND p.id = $id RETURN COUNT(p) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (p:Policy) WHERE p.workspaceId = $workspaceId RETURN p ORDER BY p.name ASC")
    List<Policy> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (p:Policy) WHERE p.workspaceId = $workspaceId AND p.status = $status RETURN p ORDER BY p.name ASC")
    List<Policy> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") PolicyStatus status);

    @Query("MATCH (p:Policy) WHERE p.workspaceId = $workspaceId AND p.policyType = $policyType RETURN p ORDER BY p.name ASC")
    List<Policy> findByWorkspaceIdAndPolicyType(@Param("workspaceId") String workspaceId, @Param("policyType") String policyType);

    @Query("""
        MATCH (p:Policy)
        WHERE p.workspaceId = $workspaceId AND (toLower(p.name) CONTAINS toLower($query) OR toLower(p.description) CONTAINS toLower($query))
        RETURN p ORDER BY p.name
        """)
    List<Policy> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (p:Policy) WHERE p.workspaceId = $workspaceId AND p.id = $id DETACH DELETE p")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (p:Policy) WHERE p.workspaceId = $workspaceId RETURN COUNT(p)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (p:Policy) WHERE p.workspaceId = $workspaceId AND p.status = $status RETURN COUNT(p)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") PolicyStatus status);
}
