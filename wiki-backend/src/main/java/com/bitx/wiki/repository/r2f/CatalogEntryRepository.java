package com.bitx.wiki.repository.r2f;

import com.bitx.wiki.model.business.r2f.CatalogEntry;
import com.bitx.wiki.model.business.enums.CatalogEntryStatus;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for IT4IT CatalogEntry entities.
 * Provides workspace-scoped CRUD operations.
 */
@Repository
public interface CatalogEntryRepository extends Neo4jRepository<CatalogEntry, String> {

    @Query("MATCH (n:CatalogEntry) WHERE n.workspaceId = $workspaceId AND n.id = $id RETURN n")
    Optional<CatalogEntry> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:CatalogEntry) WHERE n.workspaceId = $workspaceId RETURN n ORDER BY n.sortOrder ASC, n.createdAt DESC")
    List<CatalogEntry> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:CatalogEntry) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN n ORDER BY n.sortOrder ASC, n.createdAt DESC")
    List<CatalogEntry> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") CatalogEntryStatus status);

    @Query("MATCH (n:CatalogEntry) WHERE n.workspaceId = $workspaceId AND n.catalogId = $catalogId RETURN n ORDER BY n.sortOrder ASC")
    List<CatalogEntry> findByWorkspaceIdAndCatalogId(@Param("workspaceId") String workspaceId, @Param("catalogId") String catalogId);

    @Query("MATCH (n:CatalogEntry) WHERE n.workspaceId = $workspaceId AND n.category = $category RETURN n ORDER BY n.sortOrder ASC")
    List<CatalogEntry> findByWorkspaceIdAndCategory(@Param("workspaceId") String workspaceId, @Param("category") String category);

    @Query("MATCH (n:CatalogEntry) WHERE n.workspaceId = $workspaceId AND n.featured = true RETURN n ORDER BY n.sortOrder ASC")
    List<CatalogEntry> findFeaturedByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:CatalogEntry) WHERE n.workspaceId = $workspaceId AND (toLower(n.name) CONTAINS toLower($query) OR toLower(n.description) CONTAINS toLower($query)) RETURN n ORDER BY n.sortOrder ASC")
    List<CatalogEntry> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (n:CatalogEntry) WHERE n.workspaceId = $workspaceId AND n.id = $id DELETE n")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:CatalogEntry) WHERE n.workspaceId = $workspaceId RETURN count(n)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:CatalogEntry) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN count(n)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") CatalogEntryStatus status);
}
