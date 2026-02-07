package com.bitx.wiki.repository.r2f;

import com.bitx.wiki.model.business.r2f.FulfillmentRequest;
import com.bitx.wiki.model.business.enums.FulfillmentRequestStatus;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for IT4IT FulfillmentRequest entities.
 * Provides workspace-scoped CRUD operations.
 */
@Repository
public interface FulfillmentRequestRepository extends Neo4jRepository<FulfillmentRequest, String> {

    @Query("MATCH (n:FulfillmentRequest) WHERE n.workspaceId = $workspaceId AND n.id = $id RETURN n")
    Optional<FulfillmentRequest> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:FulfillmentRequest) WHERE n.workspaceId = $workspaceId RETURN n ORDER BY n.submittedAt DESC")
    List<FulfillmentRequest> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:FulfillmentRequest) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN n ORDER BY n.submittedAt DESC")
    List<FulfillmentRequest> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") FulfillmentRequestStatus status);

    @Query("MATCH (n:FulfillmentRequest) WHERE n.workspaceId = $workspaceId AND n.requesterId = $requesterId RETURN n ORDER BY n.submittedAt DESC")
    List<FulfillmentRequest> findByWorkspaceIdAndRequesterId(@Param("workspaceId") String workspaceId, @Param("requesterId") String requesterId);

    @Query("MATCH (n:FulfillmentRequest) WHERE n.workspaceId = $workspaceId AND n.catalogEntryId = $catalogEntryId RETURN n ORDER BY n.submittedAt DESC")
    List<FulfillmentRequest> findByWorkspaceIdAndCatalogEntryId(@Param("workspaceId") String workspaceId, @Param("catalogEntryId") String catalogEntryId);

    @Query("MATCH (n:FulfillmentRequest) WHERE n.workspaceId = $workspaceId AND (toLower(n.name) CONTAINS toLower($query) OR toLower(n.description) CONTAINS toLower($query)) RETURN n ORDER BY n.submittedAt DESC")
    List<FulfillmentRequest> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (n:FulfillmentRequest) WHERE n.workspaceId = $workspaceId AND n.id = $id DELETE n")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:FulfillmentRequest) WHERE n.workspaceId = $workspaceId RETURN count(n)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:FulfillmentRequest) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN count(n)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") FulfillmentRequestStatus status);
}
