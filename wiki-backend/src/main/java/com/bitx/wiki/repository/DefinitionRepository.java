package com.bitx.wiki.repository;

import com.bitx.wiki.model.Definition;
import org.springframework.data.neo4j.repository.Neo4jRepository;
import org.springframework.data.neo4j.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repository for Definition entities.
 * Provides CRUD operations and custom queries for the glossary system.
 */
@Repository
public interface DefinitionRepository extends Neo4jRepository<Definition, String> {

    /**
     * Find a definition by its business ID.
     */
    Optional<Definition> findById(String id);

    /**
     * Find a definition by term (case-insensitive).
     */
    @Query("MATCH (d:Definition) WHERE toLower(d.term) = toLower($term) RETURN d")
    Optional<Definition> findByTermIgnoreCase(@Param("term") String term);

    /**
     * Check if a term exists (case-insensitive).
     */
    @Query("MATCH (d:Definition) WHERE toLower(d.term) = toLower($term) RETURN COUNT(d) > 0")
    boolean existsByTermIgnoreCase(@Param("term") String term);

    /**
     * Check if a term exists excluding a specific ID (for updates).
     */
    @Query("MATCH (d:Definition) WHERE toLower(d.term) = toLower($term) AND d.id <> $excludeId RETURN COUNT(d) > 0")
    boolean existsByTermIgnoreCaseExcludingId(@Param("term") String term, @Param("excludeId") String excludeId);

    /**
     * Find all definitions ordered by term.
     */
    @Query("MATCH (d:Definition) RETURN d ORDER BY d.term")
    List<Definition> findAllOrderByTerm();

    /**
     * Find all definitions ordered by term length descending (for longest-match-first).
     */
    @Query("MATCH (d:Definition) RETURN d ORDER BY size(d.term) DESC")
    List<Definition> findAllOrderByTermLengthDesc();

    /**
     * Search definitions by term or fullForm (case-insensitive).
     */
    @Query("MATCH (d:Definition) WHERE toLower(d.term) CONTAINS toLower($query) OR toLower(d.fullForm) CONTAINS toLower($query) OR toLower(d.description) CONTAINS toLower($query) RETURN d ORDER BY d.term")
    List<Definition> searchByQueryIgnoreCase(@Param("query") String query);

    /**
     * Find definitions by category.
     */
    @Query("MATCH (d:Definition) WHERE d.category = $category RETURN d ORDER BY d.term")
    List<Definition> findByCategory(@Param("category") String category);

    /**
     * Find only abbreviations.
     */
    @Query("MATCH (d:Definition) WHERE d.isAbbreviation = true RETURN d ORDER BY d.term")
    List<Definition> findAbbreviations();

    /**
     * Get all unique categories.
     */
    @Query("MATCH (d:Definition) WHERE d.category IS NOT NULL RETURN DISTINCT d.category ORDER BY d.category")
    List<String> findAllCategories();

    /**
     * Delete by business ID.
     */
    @Query("MATCH (d:Definition) WHERE d.id = $id DELETE d")
    void deleteByIdProperty(@Param("id") String id);

    /**
     * Count all definitions.
     */
    @Query("MATCH (d:Definition) RETURN COUNT(d)")
    long countDefinitions();

    // Workspace-scoped queries

    /**
     * Find all definitions in a workspace ordered by term.
     */
    @Query("MATCH (d:Definition) WHERE d.workspaceId = $workspaceId RETURN d ORDER BY d.term")
    List<Definition> findByWorkspaceIdOrderByTerm(@Param("workspaceId") String workspaceId);

    /**
     * Find all definitions in a workspace ordered by term length (for scanning).
     */
    @Query("MATCH (d:Definition) WHERE d.workspaceId = $workspaceId RETURN d ORDER BY size(d.term) DESC")
    List<Definition> findByWorkspaceIdOrderByTermLengthDesc(@Param("workspaceId") String workspaceId);

    /**
     * Find a definition by term in a workspace (case-insensitive).
     */
    @Query("MATCH (d:Definition) WHERE d.workspaceId = $workspaceId AND toLower(d.term) = toLower($term) RETURN d")
    Optional<Definition> findByWorkspaceIdAndTermIgnoreCase(@Param("workspaceId") String workspaceId, @Param("term") String term);

    /**
     * Check if a term exists in a workspace (case-insensitive).
     */
    @Query("MATCH (d:Definition) WHERE d.workspaceId = $workspaceId AND toLower(d.term) = toLower($term) RETURN COUNT(d) > 0")
    boolean existsByWorkspaceIdAndTermIgnoreCase(@Param("workspaceId") String workspaceId, @Param("term") String term);

    /**
     * Check if a term exists in a workspace excluding a specific ID (for updates).
     */
    @Query("MATCH (d:Definition) WHERE d.workspaceId = $workspaceId AND toLower(d.term) = toLower($term) AND d.id <> $excludeId RETURN COUNT(d) > 0")
    boolean existsByWorkspaceIdAndTermIgnoreCaseExcludingId(@Param("workspaceId") String workspaceId, @Param("term") String term, @Param("excludeId") String excludeId);

    /**
     * Search definitions in a workspace.
     */
    @Query("MATCH (d:Definition) WHERE d.workspaceId = $workspaceId AND (toLower(d.term) CONTAINS toLower($query) OR toLower(d.fullForm) CONTAINS toLower($query) OR toLower(d.description) CONTAINS toLower($query)) RETURN d ORDER BY d.term")
    List<Definition> searchByWorkspaceIdAndQuery(@Param("workspaceId") String workspaceId, @Param("query") String query);

    /**
     * Find definitions by category in a workspace.
     */
    @Query("MATCH (d:Definition) WHERE d.workspaceId = $workspaceId AND d.category = $category RETURN d ORDER BY d.term")
    List<Definition> findByWorkspaceIdAndCategory(@Param("workspaceId") String workspaceId, @Param("category") String category);

    /**
     * Find abbreviations in a workspace.
     */
    @Query("MATCH (d:Definition) WHERE d.workspaceId = $workspaceId AND d.isAbbreviation = true RETURN d ORDER BY d.term")
    List<Definition> findAbbreviationsByWorkspaceId(@Param("workspaceId") String workspaceId);

    /**
     * Get all unique categories in a workspace.
     */
    @Query("MATCH (d:Definition) WHERE d.workspaceId = $workspaceId AND d.category IS NOT NULL RETURN DISTINCT d.category ORDER BY d.category")
    List<String> findCategoriesByWorkspaceId(@Param("workspaceId") String workspaceId);

    /**
     * Count definitions in a workspace.
     */
    @Query("MATCH (d:Definition) WHERE d.workspaceId = $workspaceId RETURN COUNT(d)")
    long countByWorkspaceId(@Param("workspaceId") String workspaceId);

    /**
     * Delete by workspace and business ID.
     */
    @Query("MATCH (d:Definition) WHERE d.workspaceId = $workspaceId AND d.id = $id DELETE d")
    void deleteByWorkspaceIdAndId(@Param("workspaceId") String workspaceId, @Param("id") String id);
}
