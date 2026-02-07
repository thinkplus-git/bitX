package com.bitx.wiki.repository.system;

import com.bitx.wiki.model.system.it4it.ValueStreamDef;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for IT4IT Value Stream definitions.
 * System-level (read-only) reference data.
 */
@Repository
public interface ValueStreamDefRepository extends Neo4jRepository<ValueStreamDef, String> {

    @Query("MATCH (vs:IT4IT_ValueStream) WHERE vs.id = $id RETURN vs")
    Optional<ValueStreamDef> findByIdProperty(String id);

    @Query("MATCH (vs:IT4IT_ValueStream) WHERE vs.abbreviation = $abbreviation RETURN vs")
    Optional<ValueStreamDef> findByAbbreviation(String abbreviation);

    @Query("MATCH (vs:IT4IT_ValueStream) RETURN vs ORDER BY vs.sortOrder")
    List<ValueStreamDef> findAllOrderBySortOrder();

    @Query("""
        MATCH (vs:IT4IT_ValueStream)
        OPTIONAL MATCH (vs)-[:HAS_CAPABILITY]->(c:IT4IT_Capability)
        OPTIONAL MATCH (vs)-[:HAS_STAGE]->(s:IT4IT_ValueStreamStage)
        RETURN vs, collect(DISTINCT c) as capabilities, collect(DISTINCT s) as stages
        ORDER BY vs.sortOrder
        """)
    List<ValueStreamDef> findAllWithRelationships();

    @Query("""
        MATCH (vs:IT4IT_ValueStream {id: $id})
        OPTIONAL MATCH (vs)-[:HAS_CAPABILITY]->(c:IT4IT_Capability)
        OPTIONAL MATCH (vs)-[:HAS_STAGE]->(s:IT4IT_ValueStreamStage)
        RETURN vs, collect(DISTINCT c) as capabilities, collect(DISTINCT s) as stages
        """)
    Optional<ValueStreamDef> findByIdWithRelationships(String id);

    @Query("MATCH (vs:IT4IT_ValueStream) WHERE vs.id = $id RETURN COUNT(vs) > 0")
    boolean existsByIdProperty(String id);
}
