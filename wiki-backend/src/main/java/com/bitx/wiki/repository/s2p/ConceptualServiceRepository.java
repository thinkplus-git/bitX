package com.bitx.wiki.repository.s2p;

import com.bitx.wiki.model.business.enums.ConceptualServiceStatus;
import com.bitx.wiki.model.business.s2p.ConceptualService;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for ConceptualService entities.
 * All queries are workspace-scoped for multi-tenant isolation.
 */
@Repository
public interface ConceptualServiceRepository extends Neo4jRepository<ConceptualService, String> {

    @Query("MATCH (cs:ConceptualService) WHERE cs.workspaceId = $workspaceId AND cs.id = $id RETURN cs")
    Optional<ConceptualService> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (cs:ConceptualService) WHERE cs.workspaceId = $workspaceId AND cs.id = $id RETURN COUNT(cs) > 0")
    boolean existsByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (cs:ConceptualService) WHERE cs.workspaceId = $workspaceId RETURN cs ORDER BY cs.name ASC")
    List<ConceptualService> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (cs:ConceptualService) WHERE cs.workspaceId = $workspaceId AND cs.status = $status RETURN cs ORDER BY cs.name ASC")
    List<ConceptualService> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ConceptualServiceStatus status);

    @Query("MATCH (cs:ConceptualService) WHERE cs.workspaceId = $workspaceId AND cs.portfolioId = $portfolioId RETURN cs ORDER BY cs.name ASC")
    List<ConceptualService> findByWorkspaceIdAndPortfolioId(@Param("workspaceId") String workspaceId, @Param("portfolioId") String portfolioId);

    @Query("""
        MATCH (cs:ConceptualService)
        WHERE cs.workspaceId = $workspaceId AND (toLower(cs.name) CONTAINS toLower($query) OR toLower(cs.description) CONTAINS toLower($query))
        RETURN cs ORDER BY cs.name
        """)
    List<ConceptualService> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (cs:ConceptualService) WHERE cs.workspaceId = $workspaceId AND cs.id = $id DETACH DELETE cs")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (cs:ConceptualService) WHERE cs.workspaceId = $workspaceId RETURN COUNT(cs)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);
}
