package com.bitx.wiki.repository;

import com.bitx.wiki.model.business.enums.DigitalProductStatus;
import com.bitx.wiki.model.business.r2d.DigitalProduct;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Digital Product entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface DigitalProductRepository extends Neo4jRepository<DigitalProduct, String> {

    @Query("MATCH (dp:DigitalProduct) WHERE dp.workspaceId = $workspaceId AND dp.id = $id RETURN dp")
    Optional<DigitalProduct> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (dp:DigitalProduct) WHERE dp.workspaceId = $workspaceId AND dp.id = $id RETURN COUNT(dp) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (dp:DigitalProduct) WHERE dp.workspaceId = $workspaceId RETURN dp ORDER BY dp.name")
    List<DigitalProduct> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (dp:DigitalProduct) WHERE dp.workspaceId = $workspaceId AND dp.status = $status RETURN dp ORDER BY dp.name")
    List<DigitalProduct> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") DigitalProductStatus status);

    @Query("""
        MATCH (dp:DigitalProduct)
        WHERE dp.workspaceId = $workspaceId AND (toLower(dp.name) CONTAINS toLower($query) OR toLower(dp.description) CONTAINS toLower($query))
        RETURN dp ORDER BY dp.name
        """)
    List<DigitalProduct> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (dp:DigitalProduct) WHERE dp.workspaceId = $workspaceId AND dp.id = $id DETACH DELETE dp")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (dp:DigitalProduct) WHERE dp.workspaceId = $workspaceId RETURN COUNT(dp)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
