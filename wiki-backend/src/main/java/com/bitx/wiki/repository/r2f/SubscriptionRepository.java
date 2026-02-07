package com.bitx.wiki.repository.r2f;

import com.bitx.wiki.model.business.r2f.Subscription;
import com.bitx.wiki.model.business.enums.SubscriptionStatus;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for IT4IT Subscription entities.
 * Provides workspace-scoped CRUD operations.
 */
@Repository
public interface SubscriptionRepository extends Neo4jRepository<Subscription, String> {

    @Query("MATCH (n:Subscription) WHERE n.workspaceId = $workspaceId AND n.id = $id RETURN n")
    Optional<Subscription> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:Subscription) WHERE n.workspaceId = $workspaceId RETURN n ORDER BY n.createdAt DESC")
    List<Subscription> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:Subscription) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN n ORDER BY n.createdAt DESC")
    List<Subscription> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") SubscriptionStatus status);

    @Query("MATCH (n:Subscription) WHERE n.workspaceId = $workspaceId AND n.customerId = $customerId RETURN n ORDER BY n.createdAt DESC")
    List<Subscription> findByWorkspaceIdAndCustomerId(@Param("workspaceId") String workspaceId, @Param("customerId") String customerId);

    @Query("MATCH (n:Subscription) WHERE n.workspaceId = $workspaceId AND n.offerId = $offerId RETURN n ORDER BY n.createdAt DESC")
    List<Subscription> findByWorkspaceIdAndOfferId(@Param("workspaceId") String workspaceId, @Param("offerId") String offerId);

    @Query("MATCH (n:Subscription) WHERE n.workspaceId = $workspaceId AND (toLower(n.name) CONTAINS toLower($query) OR toLower(n.description) CONTAINS toLower($query)) RETURN n ORDER BY n.createdAt DESC")
    List<Subscription> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (n:Subscription) WHERE n.workspaceId = $workspaceId AND n.id = $id DELETE n")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:Subscription) WHERE n.workspaceId = $workspaceId RETURN count(n)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:Subscription) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN count(n)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") SubscriptionStatus status);
}
