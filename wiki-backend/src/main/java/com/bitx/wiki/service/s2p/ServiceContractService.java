package com.bitx.wiki.service.s2p;

import com.bitx.wiki.model.business.enums.ContractStatus;
import com.bitx.wiki.model.business.s2p.ServiceContract;
import com.bitx.wiki.repository.WorkspaceRepository;
import com.bitx.wiki.repository.s2p.ServiceContractRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service for managing ServiceContract entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class ServiceContractService {

    private static final Logger log = LoggerFactory.getLogger(ServiceContractService.class);

    private final ServiceContractRepository contractRepository;
    private final WorkspaceRepository workspaceRepository;

    public ServiceContractService(ServiceContractRepository contractRepository, WorkspaceRepository workspaceRepository) {
        this.contractRepository = contractRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<ServiceContract> getAll(String workspaceId) {
        validateWorkspaceExists(workspaceId);
        return contractRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<ServiceContract> getById(String workspaceId, String id) {
        validateWorkspaceExists(workspaceId);
        return contractRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<ServiceContract> getByStatus(String workspaceId, ContractStatus status) {
        validateWorkspaceExists(workspaceId);
        return contractRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<ServiceContract> getByConceptualServiceId(String workspaceId, String conceptualServiceId) {
        validateWorkspaceExists(workspaceId);
        return contractRepository.findByWorkspaceIdAndConceptualServiceId(workspaceId, conceptualServiceId);
    }

    @Transactional(readOnly = true)
    public List<ServiceContract> search(String workspaceId, String query) {
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return contractRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public ServiceContract create(String workspaceId, ServiceContract contract) {
        log.info("Creating service contract in workspace {}: {}", workspaceId, contract.getName());
        validateWorkspaceExists(workspaceId);

        contract.setWorkspaceId(workspaceId);

        if (contract.getId() == null || contract.getId().isEmpty()) {
            contract.setId(generateId(workspaceId));
        } else {
            if (contractRepository.existsByWorkspaceIdAndId(workspaceId, contract.getId())) {
                throw new IllegalArgumentException("Service Contract with ID already exists: " + contract.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        contract.setCreatedAt(now);
        contract.setUpdatedAt(now);

        if (contract.getStatus() == null) {
            contract.setStatus(ContractStatus.DRAFT);
        }

        return contractRepository.save(contract);
    }

    @Transactional
    public ServiceContract update(String workspaceId, String id, ServiceContract updated) {
        log.info("Updating service contract {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        ServiceContract existing = contractRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Service Contract not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setConceptualServiceId(updated.getConceptualServiceId());
        existing.setStatus(updated.getStatus());
        existing.setContractType(updated.getContractType());
        existing.setVersion(updated.getVersion());
        existing.setStartDate(updated.getStartDate());
        existing.setEndDate(updated.getEndDate());
        existing.setRenewalDate(updated.getRenewalDate());
        existing.setProvider(updated.getProvider());
        existing.setConsumer(updated.getConsumer());
        existing.setValue(updated.getValue());
        existing.setCurrency(updated.getCurrency());
        existing.setSlaDefinition(updated.getSlaDefinition());
        existing.setAvailabilityTarget(updated.getAvailabilityTarget());
        existing.setResponseTimeTarget(updated.getResponseTimeTarget());
        existing.setSupportHours(updated.getSupportHours());
        existing.setEscalationPath(updated.getEscalationPath());
        existing.setPenalties(updated.getPenalties());
        existing.setTermsAndConditions(updated.getTermsAndConditions());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());
        existing.setUpdatedBy(updated.getUpdatedBy());

        return contractRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting service contract {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!contractRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Service Contract not found: " + id);
        }

        contractRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        validateWorkspaceExists(workspaceId);
        long total = contractRepository.countByWorkspaceId(workspaceId);
        return Map.of("total", total);
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = contractRepository.countByWorkspaceId(workspaceId);
        return String.format("SCTR-%03d", count + 1);
    }
}
