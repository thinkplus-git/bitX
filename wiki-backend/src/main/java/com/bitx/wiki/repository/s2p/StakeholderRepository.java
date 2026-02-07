package com.bitx.wiki.repository.s2p;

import com.bitx.wiki.model.business.enums.StakeholderType;
import com.bitx.wiki.model.business.s2p.Stakeholder;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Stakeholder entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface StakeholderRepository extends Neo4jRepository<Stakeholder, String> {

    @Query("MATCH (s:Stakeholder) WHERE s.workspaceId = $workspaceId AND s.id = $id RETURN s")
    Optional<Stakeholder> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (s:Stakeholder) WHERE s.workspaceId = $workspaceId AND s.id = $id RETURN COUNT(s) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (s:Stakeholder) WHERE s.workspaceId = $workspaceId RETURN s ORDER BY s.name ASC")
    List<Stakeholder> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (s:Stakeholder) WHERE s.workspaceId = $workspaceId AND s.stakeholderType = $stakeholderType RETURN s ORDER BY s.name ASC")
    List<Stakeholder> findByWorkspaceIdAndStakeholderType(@Param("workspaceId") String workspaceId, @Param("stakeholderType") StakeholderType stakeholderType);

    @Query("MATCH (s:Stakeholder) WHERE s.workspaceId = $workspaceId AND s.isActive = true RETURN s ORDER BY s.name ASC")
    List<Stakeholder> findActiveByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (s:Stakeholder) WHERE s.workspaceId = $workspaceId AND s.organization = $organization RETURN s ORDER BY s.name ASC")
    List<Stakeholder> findByWorkspaceIdAndOrganization(@Param("workspaceId") String workspaceId, @Param("organization") String organization);

    @Query("""
        MATCH (s:Stakeholder)
        WHERE s.workspaceId = $workspaceId AND (toLower(s.name) CONTAINS toLower($query) OR toLower(s.email) CONTAINS toLower($query) OR toLower(s.organization) CONTAINS toLower($query))
        RETURN s ORDER BY s.name
        """)
    List<Stakeholder> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (s:Stakeholder) WHERE s.workspaceId = $workspaceId AND s.id = $id DETACH DELETE s")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (s:Stakeholder) WHERE s.workspaceId = $workspaceId RETURN COUNT(s)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
