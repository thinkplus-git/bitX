package com.bitx.wiki.seed;

import com.bitx.wiki.model.Definition;
import com.bitx.wiki.model.business.Workspace;
import com.bitx.wiki.model.business.enums.WorkspaceStatus;
import com.bitx.wiki.model.system.it4it.CapabilityDef;
import com.bitx.wiki.model.system.it4it.DataObjectSchemaDef;
import com.bitx.wiki.model.system.it4it.ValueStreamDef;
import com.bitx.wiki.model.system.it4it.ValueStreamStageDef;
import com.bitx.wiki.model.system.navigation.Category;
import com.bitx.wiki.model.system.navigation.Phase;
import com.bitx.wiki.model.system.navigation.WikiPage;
import com.bitx.wiki.repository.DefinitionRepository;
import com.bitx.wiki.repository.PhaseRepository;
import com.bitx.wiki.repository.WikiPageRepository;
import com.bitx.wiki.repository.WorkspaceRepository;
import com.bitx.wiki.repository.system.CapabilityDefRepository;
import com.bitx.wiki.repository.system.DataObjectSchemaDefRepository;
import com.bitx.wiki.repository.system.ValueStreamDefRepository;
import com.bitx.wiki.repository.system.ValueStreamStageDefRepository;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.io.InputStream;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Component
public class DataSeeder implements CommandLineRunner {

    private static final Logger log = LoggerFactory.getLogger(DataSeeder.class);

    private final PhaseRepository phaseRepository;
    private final WikiPageRepository wikiPageRepository;
    private final DefinitionRepository definitionRepository;
    private final WorkspaceRepository workspaceRepository;
    private final ValueStreamDefRepository valueStreamDefRepository;
    private final CapabilityDefRepository capabilityDefRepository;
    private final DataObjectSchemaDefRepository dataObjectSchemaDefRepository;
    private final ValueStreamStageDefRepository valueStreamStageDefRepository;
    private final ObjectMapper objectMapper;

    private Map<String, WikiPage> pageCache = new HashMap<>();

    public DataSeeder(PhaseRepository phaseRepository, WikiPageRepository wikiPageRepository,
                      DefinitionRepository definitionRepository, WorkspaceRepository workspaceRepository,
                      ValueStreamDefRepository valueStreamDefRepository,
                      CapabilityDefRepository capabilityDefRepository,
                      DataObjectSchemaDefRepository dataObjectSchemaDefRepository,
                      ValueStreamStageDefRepository valueStreamStageDefRepository,
                      ObjectMapper objectMapper) {
        this.phaseRepository = phaseRepository;
        this.wikiPageRepository = wikiPageRepository;
        this.definitionRepository = definitionRepository;
        this.workspaceRepository = workspaceRepository;
        this.valueStreamDefRepository = valueStreamDefRepository;
        this.capabilityDefRepository = capabilityDefRepository;
        this.dataObjectSchemaDefRepository = dataObjectSchemaDefRepository;
        this.valueStreamStageDefRepository = valueStreamStageDefRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    @Transactional
    public void run(String... args) throws Exception {
        // Always check and seed IT4IT reference data if missing
        if (valueStreamDefRepository.count() == 0) {
            log.info("Seeding IT4IT reference data...");
            seedIT4ITReference();
        } else {
            log.info("IT4IT reference data already exists, skipping IT4IT seeding...");
        }

        // Check if other data already exists
        if (phaseRepository.count() > 0) {
            log.info("Navigation data already seeded, skipping...");
            return;
        }

        log.info("Starting data seeding...");

        // Seed workspaces
        seedWorkspaces();

        // Load and seed pages
        seedPages();

        // Then seed navigation structure
        seedNavigation();

        // Seed definitions/glossary
        seedDefinitions();

        log.info("Data seeding completed successfully!");
    }

    private void seedPages() throws Exception {
        log.info("Seeding wiki pages...");
        ClassPathResource resource = new ClassPathResource("seed-data/pages.json");
        try (InputStream is = resource.getInputStream()) {
            List<WikiPage> pages = objectMapper.readValue(is, new TypeReference<List<WikiPage>>() {});
            for (WikiPage page : pages) {
                page.setLastModified(LocalDateTime.now());
                WikiPage saved = wikiPageRepository.save(page);
                pageCache.put(page.getId(), saved);
                log.debug("Seeded page: {}", page.getPath());
            }
            log.info("Seeded {} wiki pages", pages.size());
        }
    }

    private void seedNavigation() throws Exception {
        log.info("Seeding navigation structure...");
        ClassPathResource resource = new ClassPathResource("seed-data/navigation.json");
        try (InputStream is = resource.getInputStream()) {
            JsonNode root = objectMapper.readTree(is);
            JsonNode phasesNode = root.get("phases");

            if (phasesNode != null && phasesNode.isArray()) {
                for (JsonNode phaseNode : phasesNode) {
                    Phase phase = createPhase(phaseNode);
                    phaseRepository.save(phase);
                    log.debug("Seeded phase: {}", phase.getText());
                }
            }
            log.info("Navigation structure seeded");
        }
    }

    private void seedDefinitions() throws Exception {
        log.info("Seeding definitions...");
        ClassPathResource resource = new ClassPathResource("seed-data/definitions.json");
        try (InputStream is = resource.getInputStream()) {
            List<Definition> definitions = objectMapper.readValue(is, new TypeReference<List<Definition>>() {});
            LocalDateTime now = LocalDateTime.now();
            for (Definition definition : definitions) {
                definition.setCreatedAt(now);
                definition.setUpdatedAt(now);
                definitionRepository.save(definition);
                log.debug("Seeded definition: {}", definition.getTerm());
            }
            log.info("Seeded {} definitions", definitions.size());
        }
    }

    private Phase createPhase(JsonNode node) {
        Phase phase = Phase.builder()
                .id(node.get("id").asText())
                .text(node.get("text").asText())
                .icon(node.has("icon") ? node.get("icon").asText() : null)
                .sortOrder(node.has("sortOrder") ? node.get("sortOrder").asInt() : 0)
                .expanded(node.has("expanded") && node.get("expanded").asBoolean())
                .path(node.has("path") ? node.get("path").asText() : null)
                .badge(node.has("badge") ? node.get("badge").asText() : null)
                .badgeColor(node.has("badgeColor") ? node.get("badgeColor").asText() : null)
                .section(node.has("section") ? node.get("section").asText() : null)
                .categories(new ArrayList<>())
                .directPages(new ArrayList<>())
                .build();

        // Add direct pages
        if (node.has("directPages")) {
            for (JsonNode pageId : node.get("directPages")) {
                WikiPage page = findOrCreatePageRef(pageId.asText());
                if (page != null) {
                    phase.getDirectPages().add(page);
                }
            }
        }

        // Add standalone pages (similar to directPages)
        if (node.has("standalonePages")) {
            for (JsonNode pageId : node.get("standalonePages")) {
                WikiPage page = findOrCreatePageRef(pageId.asText());
                if (page != null) {
                    phase.getDirectPages().add(page);
                }
            }
        }

        // Add categories
        if (node.has("categories")) {
            for (JsonNode catNode : node.get("categories")) {
                Category category = createCategory(catNode);
                phase.getCategories().add(category);
            }
        }

        return phase;
    }

    private Category createCategory(JsonNode node) {
        Category category = Category.builder()
                .id(node.get("id").asText())
                .text(node.get("text").asText())
                .icon(node.has("icon") ? node.get("icon").asText() : null)
                .sortOrder(node.has("sortOrder") ? node.get("sortOrder").asInt() : 0)
                .expanded(node.has("expanded") && node.get("expanded").asBoolean())
                .pages(new ArrayList<>())
                .children(new ArrayList<>())
                .build();

        // Add pages to category
        if (node.has("pages")) {
            for (JsonNode pageId : node.get("pages")) {
                WikiPage page = findOrCreatePageRef(pageId.asText());
                if (page != null) {
                    category.getPages().add(page);
                }
            }
        }

        // Add child categories
        if (node.has("children")) {
            for (JsonNode childNode : node.get("children")) {
                Category child = createCategory(childNode);
                category.getChildren().add(child);
            }
        }

        return category;
    }

    private WikiPage findOrCreatePageRef(String pageId) {
        // First check our cache
        if (pageCache.containsKey(pageId)) {
            return pageCache.get(pageId);
        }

        // Try to find by ID in repository
        return wikiPageRepository.findById(pageId).orElse(null);
    }

    private void seedWorkspaces() throws Exception {
        log.info("Seeding workspaces...");
        ClassPathResource resource = new ClassPathResource("seed-data/workspaces.json");
        try (InputStream is = resource.getInputStream()) {
            List<JsonNode> workspaces = objectMapper.readValue(is, new TypeReference<List<JsonNode>>() {});
            LocalDateTime now = LocalDateTime.now();
            for (JsonNode node : workspaces) {
                Workspace workspace = Workspace.builder()
                        .id(node.get("id").asText())
                        .name(node.get("name").asText())
                        .description(node.has("description") ? node.get("description").asText() : null)
                        .status(node.has("status") ? WorkspaceStatus.valueOf(node.get("status").asText()) : WorkspaceStatus.ACTIVE)
                        .createdBy(node.has("createdBy") ? node.get("createdBy").asText() : "system")
                        .createdAt(now)
                        .updatedAt(now)
                        .build();
                workspaceRepository.save(workspace);
                log.debug("Seeded workspace: {}", workspace.getName());
            }
            log.info("Seeded {} workspaces", workspaces.size());
        }
    }

    private void seedIT4ITReference() throws Exception {
        log.info("Seeding IT4IT reference data...");
        ClassPathResource resource = new ClassPathResource("seed-data/it4it-reference.json");
        try (InputStream is = resource.getInputStream()) {
            JsonNode root = objectMapper.readTree(is);
            LocalDateTime now = LocalDateTime.now();

            // Seed Value Streams
            JsonNode valueStreamsNode = root.get("valueStreams");
            if (valueStreamsNode != null && valueStreamsNode.isArray()) {
                for (JsonNode node : valueStreamsNode) {
                    ValueStreamDef vs = ValueStreamDef.builder()
                            .id(node.get("id").asText())
                            .name(node.get("name").asText())
                            .abbreviation(node.get("abbreviation").asText())
                            .description(node.has("description") ? node.get("description").asText() : null)
                            .sortOrder(node.has("sortOrder") ? node.get("sortOrder").asInt() : 0)
                            .color(node.has("color") ? node.get("color").asText() : null)
                            .icon(node.has("icon") ? node.get("icon").asText() : null)
                            .version("3.0")
                            .createdAt(now)
                            .updatedAt(now)
                            .build();
                    valueStreamDefRepository.save(vs);
                    log.debug("Seeded value stream: {}", vs.getName());
                }
                log.info("Seeded {} IT4IT value streams", valueStreamsNode.size());
            }

            // Seed Capabilities
            JsonNode capabilitiesNode = root.get("capabilities");
            if (capabilitiesNode != null && capabilitiesNode.isArray()) {
                for (JsonNode node : capabilitiesNode) {
                    CapabilityDef cap = CapabilityDef.builder()
                            .id(node.get("id").asText())
                            .name(node.get("name").asText())
                            .description(node.has("description") ? node.get("description").asText() : null)
                            .valueStreamId(node.get("valueStreamId").asText())
                            .category(node.has("category") ? node.get("category").asText() : null)
                            .sortOrder(node.has("sortOrder") ? node.get("sortOrder").asInt() : 0)
                            .version("3.0")
                            .createdAt(now)
                            .updatedAt(now)
                            .build();
                    capabilityDefRepository.save(cap);
                    log.debug("Seeded capability: {}", cap.getName());
                }
                log.info("Seeded {} IT4IT capabilities", capabilitiesNode.size());
            }

            // Seed Data Object Schemas
            JsonNode dataObjectsNode = root.get("dataObjectSchemas");
            if (dataObjectsNode != null && dataObjectsNode.isArray()) {
                for (JsonNode node : dataObjectsNode) {
                    DataObjectSchemaDef dos = DataObjectSchemaDef.builder()
                            .id(node.get("id").asText())
                            .name(node.get("name").asText())
                            .description(node.has("description") ? node.get("description").asText() : null)
                            .category(node.has("category") ? node.get("category").asText() : null)
                            .valueStreamId(node.get("valueStreamId").asText())
                            .sortOrder(node.has("sortOrder") ? node.get("sortOrder").asInt() : 0)
                            .version("3.0")
                            .createdAt(now)
                            .updatedAt(now)
                            .build();
                    dataObjectSchemaDefRepository.save(dos);
                    log.debug("Seeded data object schema: {}", dos.getName());
                }
                log.info("Seeded {} IT4IT data object schemas", dataObjectsNode.size());
            }

            // Seed Value Stream Stages
            JsonNode stagesNode = root.get("valueStreamStages");
            if (stagesNode != null && stagesNode.isArray()) {
                for (JsonNode node : stagesNode) {
                    ValueStreamStageDef stage = ValueStreamStageDef.builder()
                            .id(node.get("id").asText())
                            .name(node.get("name").asText())
                            .description(node.has("description") ? node.get("description").asText() : null)
                            .valueStreamId(node.get("valueStreamId").asText())
                            .sortOrder(node.has("sortOrder") ? node.get("sortOrder").asInt() : 0)
                            .version("3.0")
                            .createdAt(now)
                            .updatedAt(now)
                            .build();
                    valueStreamStageDefRepository.save(stage);
                    log.debug("Seeded value stream stage: {}", stage.getName());
                }
                log.info("Seeded {} IT4IT value stream stages", stagesNode.size());
            }

            log.info("IT4IT reference data seeding completed");
        }
    }
}
