package com.bitx.wiki.service.s2p;

import com.bitx.wiki.model.business.enums.ProposalStatus;
import com.bitx.wiki.model.business.s2p.Proposal;
import com.bitx.wiki.repository.WorkspaceRepository;
import com.bitx.wiki.repository.s2p.ProposalRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service for managing Proposal entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class ProposalService {

    private static final Logger log = LoggerFactory.getLogger(ProposalService.class);

    private final ProposalRepository proposalRepository;
    private final WorkspaceRepository workspaceRepository;

    public ProposalService(ProposalRepository proposalRepository, WorkspaceRepository workspaceRepository) {
        this.proposalRepository = proposalRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<Proposal> getAll(String workspaceId) {
        validateWorkspaceExists(workspaceId);
        return proposalRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<Proposal> getById(String workspaceId, String id) {
        validateWorkspaceExists(workspaceId);
        return proposalRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<Proposal> getByStatus(String workspaceId, ProposalStatus status) {
        validateWorkspaceExists(workspaceId);
        return proposalRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<Proposal> getByDemandId(String workspaceId, String demandId) {
        validateWorkspaceExists(workspaceId);
        return proposalRepository.findByWorkspaceIdAndDemandId(workspaceId, demandId);
    }

    @Transactional(readOnly = true)
    public List<Proposal> getByInitiativeId(String workspaceId, String initiativeId) {
        validateWorkspaceExists(workspaceId);
        return proposalRepository.findByWorkspaceIdAndInitiativeId(workspaceId, initiativeId);
    }

    @Transactional(readOnly = true)
    public List<Proposal> search(String workspaceId, String query) {
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return proposalRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public Proposal create(String workspaceId, Proposal proposal) {
        log.info("Creating proposal in workspace {}: {}", workspaceId, proposal.getName());
        validateWorkspaceExists(workspaceId);

        proposal.setWorkspaceId(workspaceId);

        if (proposal.getId() == null || proposal.getId().isEmpty()) {
            proposal.setId(generateId(workspaceId));
        } else {
            if (proposalRepository.existsByWorkspaceIdAndId(workspaceId, proposal.getId())) {
                throw new IllegalArgumentException("Proposal with ID already exists: " + proposal.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        proposal.setCreatedAt(now);
        proposal.setUpdatedAt(now);

        if (proposal.getStatus() == null) {
            proposal.setStatus(ProposalStatus.DRAFT);
        }

        return proposalRepository.save(proposal);
    }

    @Transactional
    public Proposal update(String workspaceId, String id, Proposal updated) {
        log.info("Updating proposal {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        Proposal existing = proposalRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Proposal not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setDemandId(updated.getDemandId());
        existing.setInitiativeId(updated.getInitiativeId());
        existing.setStatus(updated.getStatus());
        existing.setProposedBy(updated.getProposedBy());
        existing.setSubmissionDate(updated.getSubmissionDate());
        existing.setDecisionDate(updated.getDecisionDate());
        existing.setEstimatedCost(updated.getEstimatedCost());
        existing.setEstimatedDuration(updated.getEstimatedDuration());
        existing.setDurationUnit(updated.getDurationUnit());
        existing.setSolutionApproach(updated.getSolutionApproach());
        existing.setAlternatives(updated.getAlternatives());
        existing.setRisks(updated.getRisks());
        existing.setAssumptions(updated.getAssumptions());
        existing.setConstraints(updated.getConstraints());
        existing.setApprover(updated.getApprover());
        existing.setApprovalNotes(updated.getApprovalNotes());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());
        existing.setUpdatedBy(updated.getUpdatedBy());

        return proposalRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting proposal {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!proposalRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Proposal not found: " + id);
        }

        proposalRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        validateWorkspaceExists(workspaceId);

        long total = proposalRepository.countByWorkspaceId(workspaceId);
        long approved = proposalRepository.countByWorkspaceIdAndStatus(workspaceId, ProposalStatus.APPROVED);
        long pending = proposalRepository.countByWorkspaceIdAndStatus(workspaceId, ProposalStatus.UNDER_REVIEW);

        return Map.of(
                "total", total,
                "approved", approved,
                "pending", pending
        );
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = proposalRepository.countByWorkspaceId(workspaceId);
        return String.format("PROP-%03d", count + 1);
    }
}
