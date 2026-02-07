package com.bitx.wiki.repository.r2f;

import com.bitx.wiki.model.business.r2f.UsageRecord;
import com.bitx.wiki.model.business.enums.UsageRecordStatus;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

/**
 * Repository for IT4IT UsageRecord entities.
 * Provides workspace-scoped CRUD operations.
 */
@Repository
public interface UsageRecordRepository extends Neo4jRepository<UsageRecord, String> {

    @Query("MATCH (n:UsageRecord) WHERE n.workspaceId = $workspaceId AND n.id = $id RETURN n")
    Optional<UsageRecord> findByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:UsageRecord) WHERE n.workspaceId = $workspaceId RETURN n ORDER BY n.recordedAt DESC")
    List<UsageRecord> findByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:UsageRecord) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN n ORDER BY n.recordedAt DESC")
    List<UsageRecord> findByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") UsageRecordStatus status);

    @Query("MATCH (n:UsageRecord) WHERE n.workspaceId = $workspaceId AND n.subscriptionId = $subscriptionId RETURN n ORDER BY n.recordedAt DESC")
    List<UsageRecord> findByWorkspaceIdAndSubscriptionId(@Param("workspaceId") String workspaceId, @Param("subscriptionId") String subscriptionId);

    @Query("MATCH (n:UsageRecord) WHERE n.workspaceId = $workspaceId AND n.userId = $userId RETURN n ORDER BY n.recordedAt DESC")
    List<UsageRecord> findByWorkspaceIdAndUserId(@Param("workspaceId") String workspaceId, @Param("userId") String userId);

    @Query("MATCH (n:UsageRecord) WHERE n.workspaceId = $workspaceId AND n.periodStart >= $startDate AND n.periodEnd <= $endDate RETURN n ORDER BY n.recordedAt DESC")
    List<UsageRecord> findByWorkspaceIdAndPeriod(@Param("workspaceId") String workspaceId, @Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);

    @Query("MATCH (n:UsageRecord) WHERE n.workspaceId = $workspaceId AND n.id = $id DELETE n")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);

    @Query("MATCH (n:UsageRecord) WHERE n.workspaceId = $workspaceId RETURN count(n)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    @Query("MATCH (n:UsageRecord) WHERE n.workspaceId = $workspaceId AND n.status = $status RETURN count(n)")
    long countByWorkspaceIdAndStatus(@Param("workspaceId") String workspaceId, @Param("status") UsageRecordStatus status);
}
