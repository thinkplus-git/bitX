package com.bitx.wiki.service;

import com.bitx.wiki.model.Definition;
import com.bitx.wiki.repository.DefinitionRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * Service for managing Definition entities.
 * Handles CRUD operations, search, and validation for the glossary system.
 */
@Service
public class DefinitionService {

    private static final Logger log = LoggerFactory.getLogger(DefinitionService.class);

    private final DefinitionRepository definitionRepository;

    public DefinitionService(DefinitionRepository definitionRepository) {
        this.definitionRepository = definitionRepository;
    }

    /**
     * Get all definitions ordered by term.
     */
    @Transactional(readOnly = true)
    public List<Definition> getAllDefinitions() {
        log.debug("Fetching all definitions");
        return definitionRepository.findAllOrderByTerm();
    }

    /**
     * Get all definitions ordered by term length (longest first).
     * Used for longest-match-first text scanning.
     */
    @Transactional(readOnly = true)
    public List<Definition> getAllDefinitionsForScanning() {
        log.debug("Fetching all definitions for scanning (longest-match-first)");
        return definitionRepository.findAllOrderByTermLengthDesc();
    }

    /**
     * Get a definition by its ID.
     */
    @Transactional(readOnly = true)
    public Optional<Definition> getDefinitionById(String id) {
        log.debug("Fetching definition by id: {}", id);
        return definitionRepository.findById(id);
    }

    /**
     * Get a definition by its term (case-insensitive).
     */
    @Transactional(readOnly = true)
    public Optional<Definition> getDefinitionByTerm(String term) {
        log.debug("Fetching definition by term: {}", term);
        return definitionRepository.findByTermIgnoreCase(term);
    }

    /**
     * Search definitions by query (searches term, fullForm, and description).
     */
    @Transactional(readOnly = true)
    public List<Definition> searchDefinitions(String query) {
        log.debug("Searching definitions with query: {}", query);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return definitionRepository.searchByQueryIgnoreCase(query.trim());
    }

    /**
     * Get definitions by category.
     */
    @Transactional(readOnly = true)
    public List<Definition> getDefinitionsByCategory(String category) {
        log.debug("Fetching definitions by category: {}", category);
        return definitionRepository.findByCategory(category);
    }

    /**
     * Get only abbreviations.
     */
    @Transactional(readOnly = true)
    public List<Definition> getAbbreviations() {
        log.debug("Fetching all abbreviations");
        return definitionRepository.findAbbreviations();
    }

    /**
     * Get all unique categories.
     */
    @Transactional(readOnly = true)
    public List<String> getAllCategories() {
        log.debug("Fetching all categories");
        return definitionRepository.findAllCategories();
    }

    /**
     * Create a new definition.
     * Validates that the term doesn't already exist (case-insensitive).
     */
    @Transactional
    public Definition createDefinition(Definition definition) {
        log.info("Creating new definition: {}", definition.getTerm());

        // Validate term uniqueness
        if (definitionRepository.existsByTermIgnoreCase(definition.getTerm())) {
            throw new IllegalArgumentException("Definition with term already exists: " + definition.getTerm());
        }

        // Generate business ID if not provided
        if (definition.getId() == null || definition.getId().isEmpty()) {
            definition.setId(UUID.randomUUID().toString());
        }

        // Set timestamps
        LocalDateTime now = LocalDateTime.now();
        definition.setCreatedAt(now);
        definition.setUpdatedAt(now);

        // Set defaults
        if (definition.getIsAbbreviation() == null) {
            definition.setIsAbbreviation(true);
        }
        if (definition.getCaseSensitive() == null) {
            definition.setCaseSensitive(false);
        }

        return definitionRepository.save(definition);
    }

    /**
     * Update an existing definition.
     * Validates that the new term doesn't conflict with another definition.
     */
    @Transactional
    public Definition updateDefinition(String id, Definition updatedDefinition) {
        log.info("Updating definition: {}", id);

        Definition existing = definitionRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Definition not found: " + id));

        // Check for term conflict with other definitions
        if (!existing.getTerm().equalsIgnoreCase(updatedDefinition.getTerm()) &&
                definitionRepository.existsByTermIgnoreCaseExcludingId(updatedDefinition.getTerm(), id)) {
            throw new IllegalArgumentException("Definition with term already exists: " + updatedDefinition.getTerm());
        }

        // Update fields
        existing.setTerm(updatedDefinition.getTerm());
        existing.setFullForm(updatedDefinition.getFullForm());
        existing.setDescription(updatedDefinition.getDescription());
        existing.setCategory(updatedDefinition.getCategory());
        existing.setIsAbbreviation(updatedDefinition.getIsAbbreviation());
        existing.setCaseSensitive(updatedDefinition.getCaseSensitive());
        existing.setUpdatedAt(LocalDateTime.now());

        return definitionRepository.save(existing);
    }

    /**
     * Delete a definition by its ID.
     */
    @Transactional
    public void deleteDefinition(String id) {
        log.info("Deleting definition: {}", id);

        if (!definitionRepository.existsById(id)) {
            throw new IllegalArgumentException("Definition not found: " + id);
        }

        definitionRepository.deleteByIdProperty(id);
    }

    /**
     * Get total count of definitions.
     */
    @Transactional(readOnly = true)
    public long countDefinitions() {
        return definitionRepository.countDefinitions();
    }
}
