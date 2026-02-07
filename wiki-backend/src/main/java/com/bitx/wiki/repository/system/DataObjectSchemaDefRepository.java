package com.bitx.wiki.repository.system;

import com.bitx.wiki.model.system.it4it.DataObjectSchemaDef;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for IT4IT Data Object Schema definitions.
 * System-level (read-only) reference data.
 */
@Repository
public interface DataObjectSchemaDefRepository extends Neo4jRepository<DataObjectSchemaDef, String> {

    @Query("MATCH (d:IT4IT_DataObjectSchema) WHERE d.id = $id RETURN d")
    Optional<DataObjectSchemaDef> findByIdProperty(String id);

    @Query("MATCH (d:IT4IT_DataObjectSchema) WHERE d.name = $name RETURN d")
    Optional<DataObjectSchemaDef> findByName(String name);

    @Query("MATCH (d:IT4IT_DataObjectSchema) RETURN d ORDER BY d.sortOrder")
    List<DataObjectSchemaDef> findAllOrderBySortOrder();

    @Query("MATCH (d:IT4IT_DataObjectSchema) WHERE d.valueStreamId = $valueStreamId RETURN d ORDER BY d.sortOrder")
    List<DataObjectSchemaDef> findByValueStreamId(String valueStreamId);

    @Query("MATCH (d:IT4IT_DataObjectSchema) WHERE d.category = $category RETURN d ORDER BY d.sortOrder")
    List<DataObjectSchemaDef> findByCategory(String category);

    @Query("""
        MATCH (d:IT4IT_DataObjectSchema)
        WHERE toLower(d.name) CONTAINS toLower($query) OR toLower(d.description) CONTAINS toLower($query)
        RETURN d ORDER BY d.name
        """)
    List<DataObjectSchemaDef> searchByQuery(String query);

    @Query("MATCH (d:IT4IT_DataObjectSchema) WHERE d.id = $id RETURN COUNT(d) > 0")
    boolean existsByIdProperty(String id);
}
