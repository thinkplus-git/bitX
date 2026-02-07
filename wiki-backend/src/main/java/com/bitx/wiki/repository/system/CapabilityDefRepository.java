package com.bitx.wiki.repository.system;

import com.bitx.wiki.model.system.it4it.CapabilityDef;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for IT4IT Capability definitions.
 * System-level (read-only) reference data.
 */
@Repository
public interface CapabilityDefRepository extends Neo4jRepository<CapabilityDef, String> {

    @Query("MATCH (c:IT4IT_Capability) WHERE c.id = $id RETURN c")
    Optional<CapabilityDef> findByIdProperty(String id);

    @Query("MATCH (c:IT4IT_Capability) WHERE c.name = $name RETURN c")
    Optional<CapabilityDef> findByName(String name);

    @Query("MATCH (c:IT4IT_Capability) RETURN c ORDER BY c.sortOrder")
    List<CapabilityDef> findAllOrderBySortOrder();

    @Query("MATCH (c:IT4IT_Capability) WHERE c.valueStreamId = $valueStreamId RETURN c ORDER BY c.sortOrder")
    List<CapabilityDef> findByValueStreamId(String valueStreamId);

    @Query("MATCH (c:IT4IT_Capability) WHERE c.category = $category RETURN c ORDER BY c.sortOrder")
    List<CapabilityDef> findByCategory(String category);

    @Query("""
        MATCH (c:IT4IT_Capability)
        WHERE toLower(c.name) CONTAINS toLower($query) OR toLower(c.description) CONTAINS toLower($query)
        RETURN c ORDER BY c.name
        """)
    List<CapabilityDef> searchByQuery(String query);

    @Query("MATCH (c:IT4IT_Capability) WHERE c.id = $id RETURN COUNT(c) > 0")
    boolean existsByIdProperty(String id);
}
