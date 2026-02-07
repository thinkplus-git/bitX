package com.bitx.wiki.repository.s2p;

import com.bitx.wiki.model.business.enums.ContractStatus;
import com.bitx.wiki.model.business.s2p.ServiceContract;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for ServiceContract entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface ServiceContractRepository extends Neo4jRepository<ServiceContract, String> {

    @Query("MATCH (sc:ServiceContract) WHERE sc.workspaceId = $workspaceId AND sc.id = $id RETURN sc")
    Optional<ServiceContract> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (sc:ServiceContract) WHERE sc.workspaceId = $workspaceId AND sc.id = $id RETURN COUNT(sc) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (sc:ServiceContract) WHERE sc.workspaceId = $workspaceId RETURN sc ORDER BY sc.name ASC")
    List<ServiceContract> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (sc:ServiceContract) WHERE sc.workspaceId = $workspaceId AND sc.status = $status RETURN sc ORDER BY sc.name ASC")
    List<ServiceContract> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ContractStatus status);

    @Query("MATCH (sc:ServiceContract) WHERE sc.workspaceId = $workspaceId AND sc.conceptualServiceId = $conceptualServiceId RETURN sc ORDER BY sc.name ASC")
    List<ServiceContract> findByWorkspaceIdAndConceptualServiceId(@Param("workspaceId") String workspaceId, @Param("conceptualServiceId") String conceptualServiceId);

    @Query("""
        MATCH (sc:ServiceContract)
        WHERE sc.workspaceId = $workspaceId AND (toLower(sc.name) CONTAINS toLower($query) OR toLower(sc.description) CONTAINS toLower($query))
        RETURN sc ORDER BY sc.name
        """)
    List<ServiceContract> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (sc:ServiceContract) WHERE sc.workspaceId = $workspaceId AND sc.id = $id DETACH DELETE sc")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (sc:ServiceContract) WHERE sc.workspaceId = $workspaceId RETURN COUNT(sc)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
