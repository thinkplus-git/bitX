package com.bitx.wiki.service;

import com.bitx.wiki.model.system.navigation.WikiPage;
import com.bitx.wiki.repository.WikiPageRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class PageService {

    private static final Logger log = LoggerFactory.getLogger(PageService.class);

    private final WikiPageRepository wikiPageRepository;

    public PageService(WikiPageRepository wikiPageRepository) {
        this.wikiPageRepository = wikiPageRepository;
    }

    @Transactional(readOnly = true)
    public List<WikiPage> getAllPages() {
        log.debug("Fetching all wiki pages");
        return wikiPageRepository.findAllOrderByPath();
    }

    @Transactional(readOnly = true)
    public Optional<WikiPage> getPageByPath(String path) {
        log.debug("Fetching page by path: {}", path);
        return wikiPageRepository.findByPath(path);
    }

    @Transactional(readOnly = true)
    public Optional<WikiPage> getPageById(String id) {
        log.debug("Fetching page by id: {}", id);
        return wikiPageRepository.findById(id);
    }

    @Transactional
    public WikiPage createPage(WikiPage page) {
        log.info("Creating new page: {}", page.getPath());
        if (wikiPageRepository.existsByPath(page.getPath())) {
            throw new IllegalArgumentException("Page with path already exists: " + page.getPath());
        }
        page.setLastModified(LocalDateTime.now());
        return wikiPageRepository.save(page);
    }

    @Transactional
    public WikiPage updatePage(String path, WikiPage updatedPage) {
        log.info("Updating page: {}", path);
        WikiPage existingPage = wikiPageRepository.findByPath(path)
                .orElseThrow(() -> new IllegalArgumentException("Page not found: " + path));

        existingPage.setTitle(updatedPage.getTitle());
        existingPage.setContent(updatedPage.getContent());
        existingPage.setLastModified(LocalDateTime.now());

        return wikiPageRepository.save(existingPage);
    }

    @Transactional
    public void deletePage(String path) {
        log.info("Deleting page: {}", path);
        if (!wikiPageRepository.existsByPath(path)) {
            throw new IllegalArgumentException("Page not found: " + path);
        }
        wikiPageRepository.deleteByPath(path);
    }

    @Transactional(readOnly = true)
    public List<WikiPage> searchPages(String query) {
        log.debug("Searching pages with query: {}", query);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return wikiPageRepository.searchByContentOrTitleIgnoreCase(query.trim());
    }
}
