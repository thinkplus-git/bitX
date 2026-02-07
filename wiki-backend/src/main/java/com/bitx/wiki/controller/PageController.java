package com.bitx.wiki.controller;

import com.bitx.wiki.model.system.navigation.WikiPage;
import com.bitx.wiki.service.PageService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pages")
public class PageController {

    private static final Logger log = LoggerFactory.getLogger(PageController.class);

    private final PageService pageService;

    public PageController(PageService pageService) {
        this.pageService = pageService;
    }

    @GetMapping
    public ResponseEntity<List<WikiPage>> getAllPages() {
        log.info("GET /api/pages - fetching all pages");
        List<WikiPage> pages = pageService.getAllPages();
        return ResponseEntity.ok(pages);
    }

    @GetMapping("/{*path}")
    public ResponseEntity<WikiPage> getPageByPath(@PathVariable String path) {
        // Strip leading slash from path variable (Spring captures the full path with leading /)
        String normalizedPath = path.startsWith("/") ? path.substring(1) : path;
        log.info("GET /api/pages/{} - fetching page by path", normalizedPath);
        return pageService.getPageByPath(normalizedPath)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<WikiPage> createPage(@RequestBody WikiPage page) {
        log.info("POST /api/pages - creating page: {}", page.getPath());
        try {
            WikiPage created = pageService.createPage(page);
            return ResponseEntity.status(HttpStatus.CREATED).body(created);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to create page: {}", e.getMessage());
            return ResponseEntity.badRequest().build();
        }
    }

    @PutMapping("/{*path}")
    public ResponseEntity<WikiPage> updatePage(@PathVariable String path, @RequestBody WikiPage page) {
        String normalizedPath = path.startsWith("/") ? path.substring(1) : path;
        log.info("PUT /api/pages/{} - updating page", normalizedPath);
        try {
            WikiPage updated = pageService.updatePage(normalizedPath, page);
            return ResponseEntity.ok(updated);
        } catch (IllegalArgumentException e) {
            log.warn("Failed to update page: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{*path}")
    public ResponseEntity<Void> deletePage(@PathVariable String path) {
        String normalizedPath = path.startsWith("/") ? path.substring(1) : path;
        log.info("DELETE /api/pages/{} - deleting page", normalizedPath);
        try {
            pageService.deletePage(normalizedPath);
            return ResponseEntity.noContent().build();
        } catch (IllegalArgumentException e) {
            log.warn("Failed to delete page: {}", e.getMessage());
            return ResponseEntity.notFound().build();
        }
    }
}
