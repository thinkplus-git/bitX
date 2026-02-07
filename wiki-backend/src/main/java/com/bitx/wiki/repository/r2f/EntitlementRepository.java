package com.bitx.wiki.repository.r2f;

import com.bitx.wiki.model.business.r2f.Entitlement;
import com.bitx.wiki.model.business.enums.EntitlementStatus;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for IT4IT Entitlement entities.
 * Provides workspace-scoped CRUD operations.
 */
@Repository
public interface EntitlementRepository extends Neo4jRepository<Entitlement, String> {

    @Query("MATCH (n:Entitlement) WHERE n.workspaceId = $workspaceId AND n.id = $id RETURN n")
    Optional<Entitlement> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:Entitlement) WHERE n.workspaceId = $workspaceId RETURN n ORDER BY n.createdAt DESC")
    List<Entitlement> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:Entitlement) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN n ORDER BY n.createdAt DESC")
    List<Entitlement> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") EntitlementStatus status);

    @Query("MATCH (n:Entitlement) WHERE n.workspaceId = $workspaceId AND n.userId = $userId RETURN n ORDER BY n.createdAt DESC")
    List<Entitlement> findByWorkspaceIdAndUserId(@Param("workspaceId") String workspaceId, @Param("userId") String userId);

    @Query("MATCH (n:Entitlement) WHERE n.workspaceId = $workspaceId AND n.subscriptionId = $subscriptionId RETURN n ORDER BY n.createdAt DESC")
    List<Entitlement> findByWorkspaceIdAndSubscriptionId(@Param("workspaceId") String workspaceId, @Param("subscriptionId") String subscriptionId);

    @Query("MATCH (n:Entitlement) WHERE n.workspaceId = $workspaceId AND (toLower(n.name) CONTAINS toLower($query) OR toLower(n.description) CONTAINS toLower($query)) RETURN n ORDER BY n.createdAt DESC")
    List<Entitlement> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (n:Entitlement) WHERE n.workspaceId = $workspaceId AND n.id = $id DELETE n")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:Entitlement) WHERE n.workspaceId = $workspaceId RETURN count(n)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:Entitlement) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN count(n)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") EntitlementStatus status);
}
