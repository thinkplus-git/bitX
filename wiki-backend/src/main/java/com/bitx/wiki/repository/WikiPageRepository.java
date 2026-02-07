package com.bitx.wiki.repository;

import com.bitx.wiki.model.system.navigation.WikiPage;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface WikiPageRepository extends Neo4jRepository<WikiPage, String> {

    Optional<WikiPage> findByPath(String path);

    Optional<WikiPage> findById(String id);

    @Query("MATCH (wp:WikiPage) RETURN wp ORDER BY wp.path")
    List<WikiPage> findAllOrderByPath();

    @Query("""
        MATCH (wp:WikiPage)
        WHERE wp.content CONTAINS $searchTerm
           OR wp.title CONTAINS $searchTerm
        RETURN wp
        ORDER BY wp.title
        """)
    List<WikiPage> searchByContentOrTitle(String searchTerm);

    @Query("""
        MATCH (wp:WikiPage)
        WHERE toLower(wp.content) CONTAINS toLower($searchTerm)
           OR toLower(wp.title) CONTAINS toLower($searchTerm)
        RETURN wp
        ORDER BY wp.title
        """)
    List<WikiPage> searchByContentOrTitleIgnoreCase(String searchTerm);

    boolean existsByPath(String path);

    @Query("MATCH (wp:WikiPage {path: $path}) DETACH DELETE wp")
    void deleteByPath(String path);

    @Query("MATCH (wp:WikiPage {id: $id}) DETACH DELETE wp")
    void deleteByIdProperty(String id);
}
