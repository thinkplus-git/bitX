package com.bitx.wiki.repository.r2d;

import com.bitx.wiki.model.business.enums.DesignSpecStatus;
import com.bitx.wiki.model.business.r2d.DesignSpecification;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for DesignSpecification entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface DesignSpecificationRepository extends Neo4jRepository<DesignSpecification, String> {

    @Query("MATCH (ds:DesignSpecification) WHERE ds.workspaceId = $workspaceId AND ds.id = $id RETURN ds")
    Optional<DesignSpecification> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (ds:DesignSpecification) WHERE ds.workspaceId = $workspaceId AND ds.id = $id RETURN COUNT(ds) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (ds:DesignSpecification) WHERE ds.workspaceId = $workspaceId RETURN ds ORDER BY ds.name")
    List<DesignSpecification> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (ds:DesignSpecification) WHERE ds.workspaceId = $workspaceId AND ds.status = $status RETURN ds ORDER BY ds.name")
    List<DesignSpecification> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") DesignSpecStatus status);

    @Query("MATCH (ds:DesignSpecification) WHERE ds.workspaceId = $workspaceId AND ds.requirementId = $requirementId RETURN ds ORDER BY ds.name")
    List<DesignSpecification> findByWorkspaceIdAndRequirementId(@Param("workspaceId") String workspaceId, @Param("requirementId") String requirementId);

    @Query("""
        MATCH (ds:DesignSpecification)
        WHERE ds.workspaceId = $workspaceId AND (toLower(ds.name) CONTAINS toLower($query) OR toLower(ds.description) CONTAINS toLower($query))
        RETURN ds ORDER BY ds.name
        """)
    List<DesignSpecification> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (ds:DesignSpecification) WHERE ds.workspaceId = $workspaceId AND ds.id = $id DETACH DELETE ds")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (ds:DesignSpecification) WHERE ds.workspaceId = $workspaceId RETURN COUNT(ds)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
