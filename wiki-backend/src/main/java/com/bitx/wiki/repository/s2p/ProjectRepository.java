package com.bitx.wiki.repository.s2p;

import com.bitx.wiki.model.business.enums.ProjectStatus;
import com.bitx.wiki.model.business.s2p.Project;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Project entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface ProjectRepository extends Neo4jRepository<Project, String> {

    @Query("MATCH (p:Project) WHERE p.workspaceId = $workspaceId AND p.id = $id RETURN p")
    Optional<Project> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (p:Project) WHERE p.workspaceId = $workspaceId AND p.id = $id RETURN COUNT(p) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (p:Project) WHERE p.workspaceId = $workspaceId RETURN p ORDER BY p.startDate DESC, p.name ASC")
    List<Project> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (p:Project) WHERE p.workspaceId = $workspaceId AND p.status = $status RETURN p ORDER BY p.startDate DESC, p.name ASC")
    List<Project> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ProjectStatus status);

    @Query("MATCH (p:Project) WHERE p.workspaceId = $workspaceId AND p.initiativeId = $initiativeId RETURN p ORDER BY p.startDate DESC")
    List<Project> findByWorkspaceIdAndInitiativeId(@Param("workspaceId") String workspaceId, @Param("initiativeId") String initiativeId);

    @Query("MATCH (p:Project) WHERE p.workspaceId = $workspaceId AND p.proposalId = $proposalId RETURN p ORDER BY p.startDate DESC")
    List<Project> findByWorkspaceIdAndProposalId(@Param("workspaceId") String workspaceId, @Param("proposalId") String proposalId);

    @Query("""
        MATCH (p:Project)
        WHERE p.workspaceId = $workspaceId AND (toLower(p.name) CONTAINS toLower($query) OR toLower(p.description) CONTAINS toLower($query))
        RETURN p ORDER BY p.name
        """)
    List<Project> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (p:Project) WHERE p.workspaceId = $workspaceId AND p.id = $id DETACH DELETE p")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (p:Project) WHERE p.workspaceId = $workspaceId RETURN COUNT(p)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (p:Project) WHERE p.workspaceId = $workspaceId AND p.status = $status RETURN COUNT(p)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ProjectStatus status);
}
