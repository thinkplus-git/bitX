package com.bitx.wiki.repository.d2c;

import com.bitx.wiki.model.business.d2c.ConfigurationItem;
import com.bitx.wiki.model.business.enums.ConfigurationItemStatus;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ConfigurationItemRepository extends Neo4jRepository<ConfigurationItem, String> {

    @Query("MATCH (n:ConfigurationItem) WHERE n.workspaceId = $workspaceId AND n.id = $id RETURN n")
    Optional<ConfigurationItem> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:ConfigurationItem) WHERE n.workspaceId = $workspaceId RETURN n ORDER BY n.name ASC")
    List<ConfigurationItem> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:ConfigurationItem) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN n ORDER BY n.name ASC")
    List<ConfigurationItem> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ConfigurationItemStatus status);

    @Query("MATCH (n:ConfigurationItem) WHERE n.workspaceId = $workspaceId AND n.ciType = $ciType RETURN n ORDER BY n.name ASC")
    List<ConfigurationItem> findByWorkspaceIdAndCiType(@Param("workspaceId") String workspaceId, @Param("ciType") String ciType);

    @Query("MATCH (n:ConfigurationItem) WHERE n.workspaceId = $workspaceId AND (toLower(n.name) CONTAINS toLower($query) OR toLower(n.ciNumber) CONTAINS toLower($query)) RETURN n ORDER BY n.name ASC")
    List<ConfigurationItem> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (n:ConfigurationItem) WHERE n.workspaceId = $workspaceId AND n.id = $id DELETE n")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:ConfigurationItem) WHERE n.workspaceId = $workspaceId RETURN count(n)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:ConfigurationItem) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN count(n)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ConfigurationItemStatus status);
}
