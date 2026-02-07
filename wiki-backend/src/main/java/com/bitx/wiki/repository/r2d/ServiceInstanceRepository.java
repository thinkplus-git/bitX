package com.bitx.wiki.repository.r2d;

import com.bitx.wiki.model.business.enums.ServiceInstanceStatus;
import com.bitx.wiki.model.business.r2d.ServiceInstance;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for ServiceInstance entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface ServiceInstanceRepository extends Neo4jRepository<ServiceInstance, String> {

    @Query("MATCH (si:ServiceInstance) WHERE si.workspaceId = $workspaceId AND si.id = $id RETURN si")
    Optional<ServiceInstance> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (si:ServiceInstance) WHERE si.workspaceId = $workspaceId AND si.id = $id RETURN COUNT(si) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (si:ServiceInstance) WHERE si.workspaceId = $workspaceId RETURN si ORDER BY si.name")
    List<ServiceInstance> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (si:ServiceInstance) WHERE si.workspaceId = $workspaceId AND si.status = $status RETURN si ORDER BY si.name")
    List<ServiceInstance> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ServiceInstanceStatus status);

    @Query("MATCH (si:ServiceInstance) WHERE si.workspaceId = $workspaceId AND si.logicalServiceId = $logicalServiceId RETURN si ORDER BY si.name")
    List<ServiceInstance> findByWorkspaceIdAndLogicalServiceId(@Param("workspaceId") String workspaceId, @Param("logicalServiceId") String logicalServiceId);

    @Query("MATCH (si:ServiceInstance) WHERE si.workspaceId = $workspaceId AND si.environmentId = $environmentId RETURN si ORDER BY si.name")
    List<ServiceInstance> findByWorkspaceIdAndEnvironmentId(@Param("workspaceId") String workspaceId, @Param("environmentId") String environmentId);

    @Query("""
        MATCH (si:ServiceInstance)
        WHERE si.workspaceId = $workspaceId AND (toLower(si.name) CONTAINS toLower($query) OR toLower(si.hostname) CONTAINS toLower($query))
        RETURN si ORDER BY si.name
        """)
    List<ServiceInstance> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (si:ServiceInstance) WHERE si.workspaceId = $workspaceId AND si.id = $id DETACH DELETE si")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (si:ServiceInstance) WHERE si.workspaceId = $workspaceId RETURN COUNT(si)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
