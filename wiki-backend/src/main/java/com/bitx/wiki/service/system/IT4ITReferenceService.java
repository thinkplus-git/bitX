package com.bitx.wiki.service.system;

import com.bitx.wiki.model.system.it4it.CapabilityDef;
import com.bitx.wiki.model.system.it4it.DataObjectSchemaDef;
import com.bitx.wiki.model.system.it4it.ValueStreamDef;
import com.bitx.wiki.model.system.it4it.ValueStreamStageDef;
import com.bitx.wiki.repository.system.CapabilityDefRepository;
import com.bitx.wiki.repository.system.DataObjectSchemaDefRepository;
import com.bitx.wiki.repository.system.ValueStreamDefRepository;
import com.bitx.wiki.repository.system.ValueStreamStageDefRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service for IT4IT Reference Architecture data.
 * Provides read-only access to IT4IT schema definitions:
 * - Value Streams (S2P, R2D, R2F, D2C)
 * - Capabilities (35 IT4IT capabilities)
 * - Data Object Schemas (46 IT4IT data objects)
 * - Value Stream Stages (workflow stages)
 *
 * This is system-level (global) reference data, immutable and shared across all workspaces.
 */
@Service
public class IT4ITReferenceService {

    private static final Logger log = LoggerFactory.getLogger(IT4ITReferenceService.class);

    private final ValueStreamDefRepository valueStreamDefRepository;
    private final CapabilityDefRepository capabilityDefRepository;
    private final DataObjectSchemaDefRepository dataObjectSchemaDefRepository;
    private final ValueStreamStageDefRepository valueStreamStageDefRepository;

    public IT4ITReferenceService(ValueStreamDefRepository valueStreamDefRepository,
                                  CapabilityDefRepository capabilityDefRepository,
                                  DataObjectSchemaDefRepository dataObjectSchemaDefRepository,
                                  ValueStreamStageDefRepository valueStreamStageDefRepository) {
        this.valueStreamDefRepository = valueStreamDefRepository;
        this.capabilityDefRepository = capabilityDefRepository;
        this.dataObjectSchemaDefRepository = dataObjectSchemaDefRepository;
        this.valueStreamStageDefRepository = valueStreamStageDefRepository;
    }

    // ==================== VALUE STREAMS ====================

    @Transactional(readOnly = true)
    public List<ValueStreamDef> getAllValueStreams() {
        log.debug("Fetching all IT4IT value streams");
        return valueStreamDefRepository.findAllOrderBySortOrder();
    }

    @Transactional(readOnly = true)
    public List<ValueStreamDef> getAllValueStreamsWithRelationships() {
        log.debug("Fetching all IT4IT value streams with relationships");
        return valueStreamDefRepository.findAllWithRelationships();
    }

    @Transactional(readOnly = true)
    public Optional<ValueStreamDef> getValueStreamById(String id) {
        log.debug("Fetching IT4IT value stream by ID: {}", id);
        return valueStreamDefRepository.findByIdProperty(id);
    }

    @Transactional(readOnly = true)
    public Optional<ValueStreamDef> getValueStreamByIdWithRelationships(String id) {
        log.debug("Fetching IT4IT value stream by ID with relationships: {}", id);
        return valueStreamDefRepository.findByIdWithRelationships(id);
    }

    @Transactional(readOnly = true)
    public Optional<ValueStreamDef> getValueStreamByAbbreviation(String abbreviation) {
        log.debug("Fetching IT4IT value stream by abbreviation: {}", abbreviation);
        return valueStreamDefRepository.findByAbbreviation(abbreviation);
    }

    // ==================== CAPABILITIES ====================

    @Transactional(readOnly = true)
    public List<CapabilityDef> getAllCapabilities() {
        log.debug("Fetching all IT4IT capabilities");
        return capabilityDefRepository.findAllOrderBySortOrder();
    }

    @Transactional(readOnly = true)
    public Optional<CapabilityDef> getCapabilityById(String id) {
        log.debug("Fetching IT4IT capability by ID: {}", id);
        return capabilityDefRepository.findByIdProperty(id);
    }

    @Transactional(readOnly = true)
    public Optional<CapabilityDef> getCapabilityByName(String name) {
        log.debug("Fetching IT4IT capability by name: {}", name);
        return capabilityDefRepository.findByName(name);
    }

    @Transactional(readOnly = true)
    public List<CapabilityDef> getCapabilitiesByValueStream(String valueStreamId) {
        log.debug("Fetching IT4IT capabilities by value stream: {}", valueStreamId);
        return capabilityDefRepository.findByValueStreamId(valueStreamId);
    }

    @Transactional(readOnly = true)
    public List<CapabilityDef> getCapabilitiesByCategory(String category) {
        log.debug("Fetching IT4IT capabilities by category: {}", category);
        return capabilityDefRepository.findByCategory(category);
    }

    @Transactional(readOnly = true)
    public List<CapabilityDef> searchCapabilities(String query) {
        log.debug("Searching IT4IT capabilities: {}", query);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return capabilityDefRepository.searchByQuery(query.trim());
    }

    // ==================== DATA OBJECT SCHEMAS ====================

    @Transactional(readOnly = true)
    public List<DataObjectSchemaDef> getAllDataObjectSchemas() {
        log.debug("Fetching all IT4IT data object schemas");
        return dataObjectSchemaDefRepository.findAllOrderBySortOrder();
    }

    @Transactional(readOnly = true)
    public Optional<DataObjectSchemaDef> getDataObjectSchemaById(String id) {
        log.debug("Fetching IT4IT data object schema by ID: {}", id);
        return dataObjectSchemaDefRepository.findByIdProperty(id);
    }

    @Transactional(readOnly = true)
    public Optional<DataObjectSchemaDef> getDataObjectSchemaByName(String name) {
        log.debug("Fetching IT4IT data object schema by name: {}", name);
        return dataObjectSchemaDefRepository.findByName(name);
    }

    @Transactional(readOnly = true)
    public List<DataObjectSchemaDef> getDataObjectSchemasByValueStream(String valueStreamId) {
        log.debug("Fetching IT4IT data object schemas by value stream: {}", valueStreamId);
        return dataObjectSchemaDefRepository.findByValueStreamId(valueStreamId);
    }

    @Transactional(readOnly = true)
    public List<DataObjectSchemaDef> getDataObjectSchemasByCategory(String category) {
        log.debug("Fetching IT4IT data object schemas by category: {}", category);
        return dataObjectSchemaDefRepository.findByCategory(category);
    }

    @Transactional(readOnly = true)
    public List<DataObjectSchemaDef> searchDataObjectSchemas(String query) {
        log.debug("Searching IT4IT data object schemas: {}", query);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return dataObjectSchemaDefRepository.searchByQuery(query.trim());
    }

    // ==================== VALUE STREAM STAGES ====================

    @Transactional(readOnly = true)
    public List<ValueStreamStageDef> getAllValueStreamStages() {
        log.debug("Fetching all IT4IT value stream stages");
        return valueStreamStageDefRepository.findAllOrderBySortOrder();
    }

    @Transactional(readOnly = true)
    public Optional<ValueStreamStageDef> getValueStreamStageById(String id) {
        log.debug("Fetching IT4IT value stream stage by ID: {}", id);
        return valueStreamStageDefRepository.findByIdProperty(id);
    }

    @Transactional(readOnly = true)
    public List<ValueStreamStageDef> getStagesByValueStream(String valueStreamId) {
        log.debug("Fetching IT4IT value stream stages by value stream: {}", valueStreamId);
        return valueStreamStageDefRepository.findByValueStreamId(valueStreamId);
    }

    // ==================== STATISTICS ====================

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics() {
        log.debug("Fetching IT4IT reference statistics");
        return Map.of(
                "valueStreams", valueStreamDefRepository.count(),
                "capabilities", capabilityDefRepository.count(),
                "dataObjectSchemas", dataObjectSchemaDefRepository.count(),
                "valueStreamStages", valueStreamStageDefRepository.count()
        );
    }
}
