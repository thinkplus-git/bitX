package com.bitx.wiki.service.s2p;

import com.bitx.wiki.model.business.enums.PolicyStatus;
import com.bitx.wiki.model.business.s2p.Policy;
import com.bitx.wiki.repository.WorkspaceRepository;
import com.bitx.wiki.repository.s2p.PolicyRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service for managing Policy entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class PolicyService {

    private static final Logger log = LoggerFactory.getLogger(PolicyService.class);

    private final PolicyRepository policyRepository;
    private final WorkspaceRepository workspaceRepository;

    public PolicyService(PolicyRepository policyRepository, WorkspaceRepository workspaceRepository) {
        this.policyRepository = policyRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<Policy> getAll(String workspaceId) {
        validateWorkspaceExists(workspaceId);
        return policyRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<Policy> getById(String workspaceId, String id) {
        validateWorkspaceExists(workspaceId);
        return policyRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<Policy> getByStatus(String workspaceId, PolicyStatus status) {
        validateWorkspaceExists(workspaceId);
        return policyRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<Policy> getByPolicyType(String workspaceId, String policyType) {
        validateWorkspaceExists(workspaceId);
        return policyRepository.findByWorkspaceIdAndPolicyType(workspaceId, policyType);
    }

    @Transactional(readOnly = true)
    public List<Policy> search(String workspaceId, String query) {
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return policyRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public Policy create(String workspaceId, Policy policy) {
        log.info("Creating policy in workspace {}: {}", workspaceId, policy.getName());
        validateWorkspaceExists(workspaceId);

        policy.setWorkspaceId(workspaceId);

        if (policy.getId() == null || policy.getId().isEmpty()) {
            policy.setId(generateId(workspaceId));
        } else {
            if (policyRepository.existsByWorkspaceIdAndId(workspaceId, policy.getId())) {
                throw new IllegalArgumentException("Policy with ID already exists: " + policy.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        policy.setCreatedAt(now);
        policy.setUpdatedAt(now);

        if (policy.getStatus() == null) {
            policy.setStatus(PolicyStatus.DRAFT);
        }

        return policyRepository.save(policy);
    }

    @Transactional
    public Policy update(String workspaceId, String id, Policy updated) {
        log.info("Updating policy {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        Policy existing = policyRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Policy not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setPolicyType(updated.getPolicyType());
        existing.setStatus(updated.getStatus());
        existing.setVersion(updated.getVersion());
        existing.setEffectiveDate(updated.getEffectiveDate());
        existing.setExpirationDate(updated.getExpirationDate());
        existing.setReviewDate(updated.getReviewDate());
        existing.setOwner(updated.getOwner());
        existing.setApprover(updated.getApprover());
        existing.setScope(updated.getScope());
        existing.setApplicability(updated.getApplicability());
        existing.setRequirements(updated.getRequirements());
        existing.setExceptions(updated.getExceptions());
        existing.setConsequences(updated.getConsequences());
        existing.setReferences(updated.getReferences());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());
        existing.setUpdatedBy(updated.getUpdatedBy());

        return policyRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting policy {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!policyRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Policy not found: " + id);
        }

        policyRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        validateWorkspaceExists(workspaceId);

        long total = policyRepository.countByWorkspaceId(workspaceId);
        long active = policyRepository.countByWorkspaceIdAndStatus(workspaceId, PolicyStatus.ACTIVE);

        return Map.of(
                "total", total,
                "active", active
        );
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = policyRepository.countByWorkspaceId(workspaceId);
        return String.format("POL-%03d", count + 1);
    }
}
