package com.bitx.wiki.repository.d2c;

import com.bitx.wiki.model.business.d2c.Workaround;
import com.bitx.wiki.model.business.enums.WorkaroundStatus;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WorkaroundRepository extends Neo4jRepository<Workaround, String> {

    @Query("MATCH (n:Workaround) WHERE n.workspaceId = $workspaceId AND n.id = $id RETURN n")
    Optional<Workaround> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:Workaround) WHERE n.workspaceId = $workspaceId RETURN n ORDER BY n.createdAt DESC")
    List<Workaround> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:Workaround) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN n ORDER BY n.createdAt DESC")
    List<Workaround> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") WorkaroundStatus status);

    @Query("MATCH (n:Workaround) WHERE n.workspaceId = $workspaceId AND n.knownErrorId = $knownErrorId RETURN n ORDER BY n.createdAt DESC")
    List<Workaround> findByWorkspaceIdAndKnownErrorId(@Param("workspaceId") String workspaceId, @Param("knownErrorId") String knownErrorId);

    @Query("MATCH (n:Workaround) WHERE n.workspaceId = $workspaceId AND (toLower(n.name) CONTAINS toLower($query) OR toLower(n.symptoms) CONTAINS toLower($query)) RETURN n ORDER BY n.createdAt DESC")
    List<Workaround> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (n:Workaround) WHERE n.workspaceId = $workspaceId AND n.id = $id DELETE n")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:Workaround) WHERE n.workspaceId = $workspaceId RETURN count(n)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:Workaround) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN count(n)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") WorkaroundStatus status);
}
