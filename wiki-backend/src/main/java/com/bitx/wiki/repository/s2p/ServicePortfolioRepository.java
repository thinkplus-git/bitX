package com.bitx.wiki.repository.s2p;

import com.bitx.wiki.model.business.enums.ServicePortfolioStatus;
import com.bitx.wiki.model.business.s2p.ServicePortfolio;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for ServicePortfolio entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface ServicePortfolioRepository extends Neo4jRepository<ServicePortfolio, String> {

    @Query("MATCH (sp:ServicePortfolio) WHERE sp.workspaceId = $workspaceId AND sp.id = $id RETURN sp")
    Optional<ServicePortfolio> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (sp:ServicePortfolio) WHERE sp.workspaceId = $workspaceId AND sp.id = $id RETURN COUNT(sp) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (sp:ServicePortfolio) WHERE sp.workspaceId = $workspaceId RETURN sp ORDER BY sp.name ASC")
    List<ServicePortfolio> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (sp:ServicePortfolio) WHERE sp.workspaceId = $workspaceId AND sp.status = $status RETURN sp ORDER BY sp.name ASC")
    List<ServicePortfolio> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ServicePortfolioStatus status);

    @Query("""
        MATCH (sp:ServicePortfolio)
        WHERE sp.workspaceId = $workspaceId AND (toLower(sp.name) CONTAINS toLower($query) OR toLower(sp.description) CONTAINS toLower($query))
        RETURN sp ORDER BY sp.name
        """)
    List<ServicePortfolio> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (sp:ServicePortfolio) WHERE sp.workspaceId = $workspaceId AND sp.id = $id DETACH DELETE sp")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (sp:ServicePortfolio) WHERE sp.workspaceId = $workspaceId RETURN COUNT(sp)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
