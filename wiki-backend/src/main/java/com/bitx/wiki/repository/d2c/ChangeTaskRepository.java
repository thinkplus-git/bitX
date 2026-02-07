package com.bitx.wiki.repository.d2c;

import com.bitx.wiki.model.business.d2c.ChangeTask;
import com.bitx.wiki.model.business.enums.ChangeTaskStatus;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ChangeTaskRepository extends Neo4jRepository<ChangeTask, String> {

    @Query("MATCH (n:ChangeTask) WHERE n.workspaceId = $workspaceId AND n.id = $id RETURN n")
    Optional<ChangeTask> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:ChangeTask) WHERE n.workspaceId = $workspaceId RETURN n ORDER BY n.sequence ASC")
    List<ChangeTask> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:ChangeTask) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN n ORDER BY n.sequence ASC")
    List<ChangeTask> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ChangeTaskStatus status);

    @Query("MATCH (n:ChangeTask) WHERE n.workspaceId = $workspaceId AND n.changeId = $changeId RETURN n ORDER BY n.sequence ASC")
    List<ChangeTask> findByWorkspaceIdAndChangeId(@Param("workspaceId") String workspaceId, @Param("changeId") String changeId);

    @Query("MATCH (n:ChangeTask) WHERE n.workspaceId = $workspaceId AND (toLower(n.name) CONTAINS toLower($query) OR toLower(n.description) CONTAINS toLower($query)) RETURN n ORDER BY n.sequence ASC")
    List<ChangeTask> searchByQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    @Query("MATCH (n:ChangeTask) WHERE n.workspaceId = $workspaceId AND n.id = $id DELETE n")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:ChangeTask) WHERE n.workspaceId = $workspaceId RETURN count(n)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:ChangeTask) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN count(n)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") ChangeTaskStatus status);
}
