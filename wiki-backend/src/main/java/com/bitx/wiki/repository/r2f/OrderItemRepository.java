package com.bitx.wiki.repository.r2f;

import com.bitx.wiki.model.business.r2f.OrderItem;
import com.bitx.wiki.model.business.enums.OrderItemStatus;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for IT4IT OrderItem entities.
 * Provides workspace-scoped CRUD operations.
 */
@Repository
public interface OrderItemRepository extends Neo4jRepository<OrderItem, String> {

    @Query("MATCH (n:OrderItem) WHERE n.workspaceId = $workspaceId AND n.id = $id RETURN n")
    Optional<OrderItem> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:OrderItem) WHERE n.workspaceId = $workspaceId RETURN n ORDER BY n.createdAt DESC")
    List<OrderItem> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:OrderItem) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN n ORDER BY n.createdAt DESC")
    List<OrderItem> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") OrderItemStatus status);

    @Query("MATCH (n:OrderItem) WHERE n.workspaceId = $workspaceId AND n.orderId = $orderId RETURN n ORDER BY n.lineNumber ASC")
    List<OrderItem> findByWorkspaceIdAndOrderId(@Param("workspaceId") String workspaceId, @Param("orderId") String orderId);

    @Query("MATCH (n:OrderItem) WHERE n.workspaceId = $workspaceId AND n.catalogEntryId = $catalogEntryId RETURN n ORDER BY n.createdAt DESC")
    List<OrderItem> findByWorkspaceIdAndCatalogEntryId(@Param("workspaceId") String workspaceId, @Param("catalogEntryId") String catalogEntryId);

    @Query("MATCH (n:OrderItem) WHERE n.workspaceId = $workspaceId AND (toLower(n.name) CONTAINS toLower($query) OR toLower(n.description) CONTAINS toLower($query)) RETURN n ORDER BY n.createdAt DESC")
    List<OrderItem> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (n:OrderItem) WHERE n.workspaceId = $workspaceId AND n.id = $id DELETE n")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:OrderItem) WHERE n.workspaceId = $workspaceId RETURN count(n)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:OrderItem) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN count(n)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") OrderItemStatus status);
}
