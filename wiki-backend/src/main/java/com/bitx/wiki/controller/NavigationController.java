package com.bitx.wiki.controller;

import com.bitx.wiki.model.TreeNode;
import com.bitx.wiki.service.NavigationService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/navigation")
public class NavigationController {

    private static final Logger log = LoggerFactory.getLogger(NavigationController.class);

    private final NavigationService navigationService;

    public NavigationController(NavigationService navigationService) {
        this.navigationService = navigationService;
    }

    @GetMapping
    public ResponseEntity<List<TreeNode>> getNavigationTree() {
        log.info("GET /api/navigation - fetching navigation tree");
        List<TreeNode> tree = navigationService.getNavigationTree();
        return ResponseEntity.ok(tree);
    }
}
