package com.bitx.wiki.service;

import com.bitx.wiki.model.TreeNode;
import com.bitx.wiki.model.system.navigation.Category;
import com.bitx.wiki.model.system.navigation.Phase;
import com.bitx.wiki.model.system.navigation.WikiPage;
import com.bitx.wiki.repository.PhaseRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class NavigationService {

    private static final Logger log = LoggerFactory.getLogger(NavigationService.class);

    private final PhaseRepository phaseRepository;

    public NavigationService(PhaseRepository phaseRepository) {
        this.phaseRepository = phaseRepository;
    }

    @Transactional(readOnly = true)
    public List<TreeNode> getNavigationTree() {
        log.debug("Building navigation tree from Neo4j");
        // Use findAll() which properly fetches relationships, then sort manually
        List<Phase> phases = phaseRepository.findAll();
        return phases.stream()
                .sorted(Comparator.comparingInt(p -> p.getSortOrder() != null ? p.getSortOrder() : 0))
                .map(this::convertPhaseToTreeNode)
                .collect(Collectors.toList());
    }

    private TreeNode convertPhaseToTreeNode(Phase phase) {
        List<TreeNode> children = new ArrayList<>();

        // Add direct pages first (like Overview)
        if (phase.getDirectPages() != null) {
            phase.getDirectPages().stream()
                    .map(this::convertPageToTreeNode)
                    .forEach(children::add);
        }

        // Add categories with their children
        if (phase.getCategories() != null) {
            phase.getCategories().stream()
                    .sorted(Comparator.comparingInt(c -> c.getSortOrder() != null ? c.getSortOrder() : 0))
                    .map(this::convertCategoryToTreeNode)
                    .forEach(children::add);
        }

        return TreeNode.builder()
                .id(phase.getId())
                .text(phase.getText())
                .icon(phase.getIcon())
                .expanded(phase.getExpanded())
                .path(phase.getPath())
                .badge(phase.getBadge())
                .badgeColor(phase.getBadgeColor())
                .section(phase.getSection())
                .children(children.isEmpty() ? null : children)
                .build();
    }

    private TreeNode convertCategoryToTreeNode(Category category) {
        List<TreeNode> children = new ArrayList<>();

        // Add child categories
        if (category.getChildren() != null) {
            category.getChildren().stream()
                    .sorted(Comparator.comparingInt(c -> c.getSortOrder() != null ? c.getSortOrder() : 0))
                    .map(this::convertCategoryToTreeNode)
                    .forEach(children::add);
        }

        // Add pages in this category
        if (category.getPages() != null) {
            category.getPages().stream()
                    .map(this::convertPageToTreeNode)
                    .forEach(children::add);
        }

        return TreeNode.builder()
                .id(category.getId())
                .text(category.getText())
                .icon(category.getIcon())
                .expanded(category.getExpanded())
                .path(category.getPath())
                .children(children.isEmpty() ? null : children)
                .build();
    }

    private TreeNode convertPageToTreeNode(WikiPage page) {
        return TreeNode.builder()
                .id(page.getId())
                .text(page.getTitle())
                .path(page.getPath())
                .build();
    }
}
