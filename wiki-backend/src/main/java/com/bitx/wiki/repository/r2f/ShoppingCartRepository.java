package com.bitx.wiki.repository.r2f;

import com.bitx.wiki.model.business.r2f.ShoppingCart;
import com.bitx.wiki.model.business.enums.ShoppingCartStatus;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for IT4IT ShoppingCart entities.
 * Provides workspace-scoped CRUD operations.
 */
@Repository
public interface ShoppingCartRepository extends Neo4jRepository<ShoppingCart, String> {

    @Query("MATCH (n:ShoppingCart) WHERE n.workspaceId = $workspaceId AND n.id = $id RETURN n")
    Optional<ShoppingCart> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:ShoppingCart) WHERE n.workspaceId = $workspaceId RETURN n ORDER BY n.lastActivityAt DESC")
    List<ShoppingCart> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:ShoppingCart) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN n ORDER BY n.lastActivityAt DESC")
    List<ShoppingCart> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ShoppingCartStatus status);

    @Query("MATCH (n:ShoppingCart) WHERE n.workspaceId = $workspaceId AND n.userId = $userId AND n.status = 'ACTIVE' RETURN n LIMIT 1")
    Optional<ShoppingCart> findActiveCartByWorkspaceIdAndUserId(@Param("workspaceId") String workspaceId, @Param("userId") String userId);

    @Query("MATCH (n:ShoppingCart) WHERE n.workspaceId = $workspaceId AND n.userId = $userId RETURN n ORDER BY n.lastActivityAt DESC")
    List<ShoppingCart> findByWorkspaceIdAndUserId(@Param("workspaceId") String workspaceId, @Param("userId") String userId);

    @Query("MATCH (n:ShoppingCart) WHERE n.workspaceId = $workspaceId AND n.id = $id DELETE n")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:ShoppingCart) WHERE n.workspaceId = $workspaceId RETURN count(n)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:ShoppingCart) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN count(n)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ShoppingCartStatus status);
}
