package com.bitx.wiki.repository.r2f;

import com.bitx.wiki.model.business.r2f.ServiceCatalog;
import com.bitx.wiki.model.business.enums.ServiceCatalogStatus;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for IT4IT ServiceCatalog entities.
 * Provides workspace-scoped CRUD operations.
 */
@Repository
public interface ServiceCatalogRepository extends Neo4jRepository<ServiceCatalog, String> {

    @Query("MATCH (n:ServiceCatalog) WHERE n.workspaceId = $workspaceId AND n.id = $id RETURN n")
    Optional<ServiceCatalog> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:ServiceCatalog) WHERE n.workspaceId = $workspaceId RETURN n ORDER BY n.createdAt DESC")
    List<ServiceCatalog> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:ServiceCatalog) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN n ORDER BY n.createdAt DESC")
    List<ServiceCatalog> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ServiceCatalogStatus status);

    @Query("MATCH (n:ServiceCatalog) WHERE n.workspaceId = $workspaceId AND (toLower(n.name) CONTAINS toLower($query) OR toLower(n.description) CONTAINS toLower($query)) RETURN n ORDER BY n.createdAt DESC")
    List<ServiceCatalog> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (n:ServiceCatalog) WHERE n.workspaceId = $workspaceId AND n.id = $id DELETE n")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:ServiceCatalog) WHERE n.workspaceId = $workspaceId RETURN count(n)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:ServiceCatalog) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN count(n)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ServiceCatalogStatus status);
}
