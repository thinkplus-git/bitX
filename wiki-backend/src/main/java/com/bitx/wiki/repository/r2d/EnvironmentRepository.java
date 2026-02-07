package com.bitx.wiki.repository.r2d;

import com.bitx.wiki.model.business.enums.EnvironmentStatus;
import com.bitx.wiki.model.business.enums.EnvironmentType;
import com.bitx.wiki.model.business.r2d.Environment;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Environment entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface EnvironmentRepository extends Neo4jRepository<Environment, String> {

    @Query("MATCH (e:Environment) WHERE e.workspaceId = $workspaceId AND e.id = $id RETURN e")
    Optional<Environment> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (e:Environment) WHERE e.workspaceId = $workspaceId AND e.id = $id RETURN COUNT(e) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (e:Environment) WHERE e.workspaceId = $workspaceId RETURN e ORDER BY e.name")
    List<Environment> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (e:Environment) WHERE e.workspaceId = $workspaceId AND e.status = $status RETURN e ORDER BY e.name")
    List<Environment> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") EnvironmentStatus status);

    @Query("MATCH (e:Environment) WHERE e.workspaceId = $workspaceId AND e.type = $type RETURN e ORDER BY e.name")
    List<Environment> findByWorkspaceIdAndType(@Param("workspaceId") String workspaceId, @Param("type") EnvironmentType type);

    @Query("""
        MATCH (e:Environment)
        WHERE e.workspaceId = $workspaceId AND (toLower(e.name) CONTAINS toLower($query) OR toLower(e.description) CONTAINS toLower($query))
        RETURN e ORDER BY e.name
        """)
    List<Environment> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (e:Environment) WHERE e.workspaceId = $workspaceId AND e.id = $id DETACH DELETE e")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (e:Environment) WHERE e.workspaceId = $workspaceId RETURN COUNT(e)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
