package com.bitx.wiki.repository.r2f;

import com.bitx.wiki.model.business.r2f.Order;
import com.bitx.wiki.model.business.enums.OrderStatus;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for IT4IT Order entities.
 * Provides workspace-scoped CRUD operations.
 */
@Repository
public interface OrderRepository extends Neo4jRepository<Order, String> {

    @Query("MATCH (n:Order) WHERE n.workspaceId = $workspaceId AND n.id = $id RETURN n")
    Optional<Order> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:Order) WHERE n.workspaceId = $workspaceId RETURN n ORDER BY n.orderDate DESC")
    List<Order> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:Order) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN n ORDER BY n.orderDate DESC")
    List<Order> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") OrderStatus status);

    @Query("MATCH (n:Order) WHERE n.workspaceId = $workspaceId AND n.customerId = $customerId RETURN n ORDER BY n.orderDate DESC")
    List<Order> findByWorkspaceIdAndCustomerId(@Param("workspaceId") String workspaceId, @Param("customerId") String customerId);

    @Query("MATCH (n:Order) WHERE n.workspaceId = $workspaceId AND n.orderNumber = $orderNumber RETURN n")
    Optional<Order> findByWorkspaceIdAndOrderNumber(@Param("workspaceId") String workspaceId, @Param("orderNumber") String orderNumber);

    @Query("MATCH (n:Order) WHERE n.workspaceId = $workspaceId AND (toLower(n.name) CONTAINS toLower($query) OR toLower(n.orderNumber) CONTAINS toLower($query)) RETURN n ORDER BY n.orderDate DESC")
    List<Order> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (n:Order) WHERE n.workspaceId = $workspaceId AND n.id = $id DELETE n")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:Order) WHERE n.workspaceId = $workspaceId RETURN count(n)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:Order) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN count(n)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") OrderStatus status);
}
