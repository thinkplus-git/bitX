package com.bitx.wiki.controller;

import com.bitx.wiki.model.system.navigation.WikiPage;
import com.bitx.wiki.service.PageService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/search")
public class SearchController {

    private static final Logger log = LoggerFactory.getLogger(SearchController.class);

    private final PageService pageService;

    public SearchController(PageService pageService) {
        this.pageService = pageService;
    }

    @GetMapping
    public ResponseEntity<List<WikiPage>> search(@RequestParam("q") String query) {
        log.info("GET /api/search?q={} - searching pages", query);
        List<WikiPage> results = pageService.searchPages(query);
        return ResponseEntity.ok(results);
    }
}
