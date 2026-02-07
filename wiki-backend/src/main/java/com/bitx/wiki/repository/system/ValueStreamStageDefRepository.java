package com.bitx.wiki.repository.system;

import com.bitx.wiki.model.system.it4it.ValueStreamStageDef;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for IT4IT Value Stream Stage definitions.
 * System-level (read-only) reference data.
 */
@Repository
public interface ValueStreamStageDefRepository extends Neo4jRepository<ValueStreamStageDef, String> {

    @Query("MATCH (s:IT4IT_ValueStreamStage) WHERE s.id = $id RETURN s")
    Optional<ValueStreamStageDef> findByIdProperty(String id);

    @Query("MATCH (s:IT4IT_ValueStreamStage) RETURN s ORDER BY s.valueStreamId, s.sortOrder")
    List<ValueStreamStageDef> findAllOrderBySortOrder();

    @Query("MATCH (s:IT4IT_ValueStreamStage) WHERE s.valueStreamId = $valueStreamId RETURN s ORDER BY s.sortOrder")
    List<ValueStreamStageDef> findByValueStreamId(String valueStreamId);

    @Query("MATCH (s:IT4IT_ValueStreamStage) WHERE s.id = $id RETURN COUNT(s) > 0")
    boolean existsByIdProperty(String id);
}
