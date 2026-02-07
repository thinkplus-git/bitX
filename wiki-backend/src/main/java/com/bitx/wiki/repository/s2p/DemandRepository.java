package com.bitx.wiki.repository.s2p;

import com.bitx.wiki.model.business.enums.DemandStatus;
import com.bitx.wiki.model.business.s2p.Demand;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Demand entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface DemandRepository extends Neo4jRepository<Demand, String> {

    @Query("MATCH (d:Demand) WHERE d.workspaceId = $workspaceId AND d.id = $id RETURN d")
    Optional<Demand> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (d:Demand) WHERE d.workspaceId = $workspaceId AND d.id = $id RETURN COUNT(d) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (d:Demand) WHERE d.workspaceId = $workspaceId RETURN d ORDER BY d.createdAt DESC")
    List<Demand> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (d:Demand) WHERE d.workspaceId = $workspaceId AND d.status = $status RETURN d ORDER BY d.priority ASC, d.createdAt DESC")
    List<Demand> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") DemandStatus status);

    @Query("MATCH (d:Demand) WHERE d.workspaceId = $workspaceId AND d.initiativeId = $initiativeId RETURN d ORDER BY d.createdAt DESC")
    List<Demand> findByWorkspaceIdAndInitiativeId(@Param("workspaceId") String workspaceId, @Param("initiativeId") String initiativeId);

    @Query("""
        MATCH (d:Demand)
        WHERE d.workspaceId = $workspaceId AND (toLower(d.name) CONTAINS toLower($query) OR toLower(d.description) CONTAINS toLower($query))
        RETURN d ORDER BY d.name
        """)
    List<Demand> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (d:Demand) WHERE d.workspaceId = $workspaceId AND d.id = $id DETACH DELETE d")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (d:Demand) WHERE d.workspaceId = $workspaceId RETURN COUNT(d)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (d:Demand) WHERE d.workspaceId = $workspaceId AND d.status = $status RETURN COUNT(d)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") DemandStatus status);
}
