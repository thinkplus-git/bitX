package com.bitx.wiki.repository;

import com.bitx.wiki.model.system.navigation.Phase;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PhaseRepository extends Neo4jRepository<Phase, String> {

    Optional<Phase> findById(String id);

    @Query("MATCH (p:Phase) RETURN p ORDER BY p.sortOrder")
    List<Phase> findAllOrderBySortOrder();

    @Query("""
        MATCH (p:Phase)
        OPTIONAL MATCH (p)-[:HAS_CATEGORY]->(c:Category)
        OPTIONAL MATCH (c)-[:HAS_PAGE]->(wp:WikiPage)
        OPTIONAL MATCH (c)-[:HAS_CHILD]->(cc:Category)
        OPTIONAL MATCH (cc)-[:HAS_PAGE]->(cwp:WikiPage)
        OPTIONAL MATCH (p)-[:HAS_PAGE]->(dp:WikiPage)
        RETURN p,
               collect(DISTINCT c) as categories,
               collect(DISTINCT wp) as categoryPages,
               collect(DISTINCT cc) as childCategories,
               collect(DISTINCT cwp) as childPages,
               collect(DISTINCT dp) as directPages
        ORDER BY p.sortOrder
        """)
    List<Phase> findAllWithRelationships();

    @Query("MATCH (p:Phase {id: $id}) DETACH DELETE p")
    void deleteByIdProperty(String id);

    boolean existsById(String id);
}
