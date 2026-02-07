package com.bitx.wiki.controller;

import com.bitx.wiki.model.Definition;
import com.bitx.wiki.service.DefinitionService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for Definition entities.
 * Provides CRUD operations and search endpoints for the glossary system.
 */
@RestController
@RequestMapping("/api/definitions")
public class DefinitionController {

    private static final Logger log = LoggerFactory.getLogger(DefinitionController.class);

    private final DefinitionService definitionService;

    public DefinitionController(DefinitionService definitionService) {
        this.definitionService = definitionService;
    }

    /**
     * Get all definitions ordered by term.
     */
    @GetMapping
    public ResponseEntity<List<Definition>> getAllDefinitions() {
        log.info("GET /api/definitions - fetching all definitions");
        List<Definition> definitions = definitionService.getAllDefinitions();
        return ResponseEntity.ok(definitions);
    }

    /**
     * Get all definitions ordered by term length (for text scanning).
     * Returns definitions with longest terms first for proper matching.
     */
    @GetMapping("/scanning")
    public ResponseEntity<List<Definition>> getDefinitionsForScanning() {
        log.info("GET /api/definitions/scanning - fetching definitions for scanning");
        List<Definition> definitions = definitionService.getAllDefinitionsForScanning();
        return ResponseEntity.ok(definitions);
    }

    /**
     * Get a specific definition by ID.
     */
    @GetMapping("/{id}")
    public ResponseEntity<Definition> getDefinitionById(@PathVariable String id) {
        log.info("GET /api/definitions/{} - fetching definition by id", id);
        return definitionService.getDefinitionById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Get a definition by term (case-insensitive).
     */
    @GetMapping("/term/{term}")
    public ResponseEntity<Definition> getDefinitionByTerm(@PathVariable String term) {
        log.info("GET /api/definitions/term/{} - fetching definition by term", term);
        return definitionService.getDefinitionByTerm(term)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    /**
     * Search definitions by query.
     */
    @GetMapping("/search")
    public ResponseEntity<List<Definition>> searchDefinitions(@RequestParam String q) {
        log.info("GET /api/definitions/search?q={} - searching definitions", q);
        List<Definition> results = definitionService.searchDefinitions(q);
        return ResponseEntity.ok(results);
    }

    /**
     * Get definitions by category.
     */
    @GetMapping("/category/{category}")
    public ResponseEntity<List<Definition>> getDefinitionsByCategory(@PathVariable String category) {
        log.info("GET /api/definitions/category/{} - fetching definitions by category", category);
        List<Definition> definitions = definitionService.getDefinitionsByCategory(category);
        return ResponseEntity.ok(definitions);
    }

    /**
     * Get only abbreviations.
     */
    @GetMapping("/abbreviations")
    public ResponseEntity<List<Definition>> getAbbreviations() {
        log.info("GET /api/definitions/abbreviations - fetching abbreviations");
        List<Definition> abbreviations = definitionService.getAbbreviations();
        return ResponseEntity.ok(abbreviations);
    }

    /**
     * Get all unique categories.
     */
    @GetMapping("/categories")
    public ResponseEntity<List<String>> getAllCategories() {
        log.info("GET /api/definitions/categories - fetching all categories");
        List<String> categories = definitionService.getAllCategories();
        return ResponseEntity.ok(categories);
    }

    /**
     * Get statistics (count of definitions).
     */
    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics() {
        log.info("GET /api/definitions/stats - fetching statistics");
        long count = definitionService.countDefinitions();
        return ResponseEntity.ok(Map.of(
                "total", count
        ));
    }

    /**
     * Create a new definition.
     */
    @PostMapping
    public ResponseEntity<?> createDefinition(@RequestBody Definition definition) {
        log.info("POST /api/definitions - creating definition: {}", definition.getTerm());
        try {
            Definition created = definitionService.createDefinition(definition);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create definition: {}", e.getMessage());
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Update an existing definition.
     */
    @PutMapping("/{id}")
    public ResponseEntity<?> updateDefinition(@PathVariable String id, @RequestBody Definition definition) {
        log.info("PUT /api/definitions/{} - updating definition", id);
        try {
            Definition updated = definitionService.updateDefinition(id, definition);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update definition: {}", e.getMessage());
            if (e.getMessage().contains("not found")) {
                return ResponseEntity.notFound().build();
            }
            return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
        }
    }

    /**
     * Delete a definition.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteDefinition(@PathVariable String id) {
        log.info("DELETE /api/definitions/{} - deleting definition", id);
        try {
            definitionService.deleteDefinition(id);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete definition: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
