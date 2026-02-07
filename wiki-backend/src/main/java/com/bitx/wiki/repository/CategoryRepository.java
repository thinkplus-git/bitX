package com.bitx.wiki.repository;

import com.bitx.wiki.model.system.navigation.Category;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends Neo4jRepository<Category, String> {

    Optional<Category> findById(String id);

    @Query("MATCH (c:Category) RETURN c ORDER BY c.sortOrder")
    List<Category> findAllOrderBySortOrder();

    @Query("""
        MATCH (c:Category {id: $id})
        OPTIONAL MATCH (c)-[:HAS_PAGE]->(wp:WikiPage)
        OPTIONAL MATCH (c)-[:HAS_CHILD]->(cc:Category)
        OPTIONAL MATCH (cc)-[:HAS_PAGE]->(cwp:WikiPage)
        RETURN c, collect(DISTINCT wp) as pages, collect(DISTINCT cc) as children, collect(DISTINCT cwp) as childPages
        """)
    Optional<Category> findByIdWithRelationships(String id);

    @Query("MATCH (c:Category {id: $id}) DETACH DELETE c")
    void deleteByIdProperty(String id);

    boolean existsById(String id);
}
