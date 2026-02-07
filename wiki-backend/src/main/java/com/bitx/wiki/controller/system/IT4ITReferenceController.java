package com.bitx.wiki.controller.system;

import com.bitx.wiki.model.system.it4it.CapabilityDef;
import com.bitx.wiki.model.system.it4it.DataObjectSchemaDef;
import com.bitx.wiki.model.system.it4it.ValueStreamDef;
import com.bitx.wiki.model.system.it4it.ValueStreamStageDef;
import com.bitx.wiki.service.system.IT4ITReferenceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * REST Controller for IT4IT Reference Architecture data.
 * Provides read-only endpoints for IT4IT schema definitions.
 *
 * All endpoints are system-level (global), not workspace-scoped.
 */
@RestController
@RequestMapping("/api/system/it4it")
public class IT4ITReferenceController {

    private static final Logger log = LoggerFactory.getLogger(IT4ITReferenceController.class);

    private final IT4ITReferenceService it4itReferenceService;

    public IT4ITReferenceController(IT4ITReferenceService it4itReferenceService) {
        this.it4itReferenceService = it4itReferenceService;
    }

    // ==================== VALUE STREAMS ====================

    @GetMapping("/value-streams")
    public ResponseEntity<List<ValueStreamDef>> getAllValueStreams(
            @RequestParam(required = false, defaultValue = "false") boolean includeRelationships) {
        log.info("GET /api/system/it4it/value-streams - fetching value streams");
        List<ValueStreamDef> valueStreams = includeRelationships
                ? it4itReferenceService.getAllValueStreamsWithRelationships()
                : it4itReferenceService.getAllValueStreams();
        return ResponseEntity.ok(valueStreams);
    }

    @GetMapping("/value-streams/{id}")
    public ResponseEntity<ValueStreamDef> getValueStreamById(
            @PathVariable String id,
            @RequestParam(required = false, defaultValue = "false") boolean includeRelationships) {
        log.info("GET /api/system/it4it/value-streams/{} - fetching value stream", id);
        return (includeRelationships
                ? it4itReferenceService.getValueStreamByIdWithRelationships(id)
                : it4itReferenceService.getValueStreamById(id))
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/value-streams/abbreviation/{abbreviation}")
    public ResponseEntity<ValueStreamDef> getValueStreamByAbbreviation(@PathVariable String abbreviation) {
        log.info("GET /api/system/it4it/value-streams/abbreviation/{} - fetching value stream", abbreviation);
        return it4itReferenceService.getValueStreamByAbbreviation(abbreviation)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ==================== CAPABILITIES ====================

    @GetMapping("/capabilities")
    public ResponseEntity<List<CapabilityDef>> getAllCapabilities(
            @RequestParam(required = false) String valueStreamId,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String q) {
        log.info("GET /api/system/it4it/capabilities - fetching capabilities");

        List<CapabilityDef> capabilities;
        if (q != null && !q.trim().isEmpty()) {
            capabilities = it4itReferenceService.searchCapabilities(q);
        } else if (valueStreamId != null) {
            capabilities = it4itReferenceService.getCapabilitiesByValueStream(valueStreamId);
        } else if (category != null) {
            capabilities = it4itReferenceService.getCapabilitiesByCategory(category);
        } else {
            capabilities = it4itReferenceService.getAllCapabilities();
        }
        return ResponseEntity.ok(capabilities);
    }

    @GetMapping("/capabilities/{id}")
    public ResponseEntity<CapabilityDef> getCapabilityById(@PathVariable String id) {
        log.info("GET /api/system/it4it/capabilities/{} - fetching capability", id);
        return it4itReferenceService.getCapabilityById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/capabilities/name/{name}")
    public ResponseEntity<CapabilityDef> getCapabilityByName(@PathVariable String name) {
        log.info("GET /api/system/it4it/capabilities/name/{} - fetching capability", name);
        return it4itReferenceService.getCapabilityByName(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ==================== DATA OBJECT SCHEMAS ====================

    @GetMapping("/data-objects")
    public ResponseEntity<List<DataObjectSchemaDef>> getAllDataObjectSchemas(
            @RequestParam(required = false) String valueStreamId,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String q) {
        log.info("GET /api/system/it4it/data-objects - fetching data object schemas");

        List<DataObjectSchemaDef> dataObjects;
        if (q != null && !q.trim().isEmpty()) {
            dataObjects = it4itReferenceService.searchDataObjectSchemas(q);
        } else if (valueStreamId != null) {
            dataObjects = it4itReferenceService.getDataObjectSchemasByValueStream(valueStreamId);
        } else if (category != null) {
            dataObjects = it4itReferenceService.getDataObjectSchemasByCategory(category);
        } else {
            dataObjects = it4itReferenceService.getAllDataObjectSchemas();
        }
        return ResponseEntity.ok(dataObjects);
    }

    @GetMapping("/data-objects/{id}")
    public ResponseEntity<DataObjectSchemaDef> getDataObjectSchemaById(@PathVariable String id) {
        log.info("GET /api/system/it4it/data-objects/{} - fetching data object schema", id);
        return it4itReferenceService.getDataObjectSchemaById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/data-objects/name/{name}")
    public ResponseEntity<DataObjectSchemaDef> getDataObjectSchemaByName(@PathVariable String name) {
        log.info("GET /api/system/it4it/data-objects/name/{} - fetching data object schema", name);
        return it4itReferenceService.getDataObjectSchemaByName(name)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ==================== VALUE STREAM STAGES ====================

    @GetMapping("/stages")
    public ResponseEntity<List<ValueStreamStageDef>> getAllValueStreamStages(
            @RequestParam(required = false) String valueStreamId) {
        log.info("GET /api/system/it4it/stages - fetching value stream stages");

        List<ValueStreamStageDef> stages;
        if (valueStreamId != null) {
            stages = it4itReferenceService.getStagesByValueStream(valueStreamId);
        } else {
            stages = it4itReferenceService.getAllValueStreamStages();
        }
        return ResponseEntity.ok(stages);
    }

    @GetMapping("/stages/{id}")
    public ResponseEntity<ValueStreamStageDef> getValueStreamStageById(@PathVariable String id) {
        log.info("GET /api/system/it4it/stages/{} - fetching value stream stage", id);
        return it4itReferenceService.getValueStreamStageById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // ==================== STATISTICS ====================

    @GetMapping("/stats")
    public ResponseEntity<Map<String, Object>> getStatistics() {
        log.info("GET /api/system/it4it/stats - fetching IT4IT statistics");
        return ResponseEntity.ok(it4itReferenceService.getStatistics());
    }
}
