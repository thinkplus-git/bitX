package com.bitx.wiki.repository.d2c;

import com.bitx.wiki.model.business.d2c.KnownError;
import com.bitx.wiki.model.business.enums.KnownErrorStatus;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface KnownErrorRepository extends Neo4jRepository<KnownError, String> {

    @Query("MATCH (n:KnownError) WHERE n.workspaceId = $workspaceId AND n.id = $id RETURN n")
    Optional<KnownError> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:KnownError) WHERE n.workspaceId = $workspaceId RETURN n ORDER BY n.createdAt DESC")
    List<KnownError> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:KnownError) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN n ORDER BY n.createdAt DESC")
    List<KnownError> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") KnownErrorStatus status);

    @Query("MATCH (n:KnownError) WHERE n.workspaceId = $workspaceId AND (toLower(n.name) CONTAINS toLower($query) OR toLower(n.symptoms) CONTAINS toLower($query)) RETURN n ORDER BY n.createdAt DESC")
    List<KnownError> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (n:KnownError) WHERE n.workspaceId = $workspaceId AND n.id = $id DELETE n")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:KnownError) WHERE n.workspaceId = $workspaceId RETURN count(n)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:KnownError) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN count(n)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") KnownErrorStatus status);
}
