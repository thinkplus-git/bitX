package com.bitx.wiki.service.s2p;

import com.bitx.wiki.model.business.enums.BusinessCaseStatus;
import com.bitx.wiki.model.business.s2p.BusinessCase;
import com.bitx.wiki.repository.WorkspaceRepository;
import com.bitx.wiki.repository.s2p.BusinessCaseRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Service for managing BusinessCase entities.
 * All operations are workspace-scoped for multi-tenant isolation.
 */
@Service
public class BusinessCaseService {

    private static final Logger log = LoggerFactory.getLogger(BusinessCaseService.class);

    private final BusinessCaseRepository businessCaseRepository;
    private final WorkspaceRepository workspaceRepository;

    public BusinessCaseService(BusinessCaseRepository businessCaseRepository, WorkspaceRepository workspaceRepository) {
        this.businessCaseRepository = businessCaseRepository;
        this.workspaceRepository = workspaceRepository;
    }

    @Transactional(readOnly = true)
    public List<BusinessCase> getAll(String workspaceId) {
        validateWorkspaceExists(workspaceId);
        return businessCaseRepository.findByWorkspaceId(workspaceId);
    }

    @Transactional(readOnly = true)
    public Optional<BusinessCase> getById(String workspaceId, String id) {
        validateWorkspaceExists(workspaceId);
        return businessCaseRepository.findByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public List<BusinessCase> getByStatus(String workspaceId, BusinessCaseStatus status) {
        validateWorkspaceExists(workspaceId);
        return businessCaseRepository.findByWorkspaceIdAndStatus(workspaceId, status);
    }

    @Transactional(readOnly = true)
    public List<BusinessCase> getByProposalId(String workspaceId, String proposalId) {
        validateWorkspaceExists(workspaceId);
        return businessCaseRepository.findByWorkspaceIdAndProposalId(workspaceId, proposalId);
    }

    @Transactional(readOnly = true)
    public List<BusinessCase> search(String workspaceId, String query) {
        validateWorkspaceExists(workspaceId);
        if (query == null || query.trim().isEmpty()) {
            return List.of();
        }
        return businessCaseRepository.searchByQuery(workspaceId, query.trim());
    }

    @Transactional
    public BusinessCase create(String workspaceId, BusinessCase businessCase) {
        log.info("Creating business case in workspace {}: {}", workspaceId, businessCase.getName());
        validateWorkspaceExists(workspaceId);

        businessCase.setWorkspaceId(workspaceId);

        if (businessCase.getId() == null || businessCase.getId().isEmpty()) {
            businessCase.setId(generateId(workspaceId));
        } else {
            if (businessCaseRepository.existsByWorkspaceIdAndId(workspaceId, businessCase.getId())) {
                throw new IllegalArgumentException("Business Case with ID already exists: " + businessCase.getId());
            }
        }

        LocalDateTime now = LocalDateTime.now();
        businessCase.setCreatedAt(now);
        businessCase.setUpdatedAt(now);

        if (businessCase.getStatus() == null) {
            businessCase.setStatus(BusinessCaseStatus.DRAFT);
        }

        return businessCaseRepository.save(businessCase);
    }

    @Transactional
    public BusinessCase update(String workspaceId, String id, BusinessCase updated) {
        log.info("Updating business case {} in workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        BusinessCase existing = businessCaseRepository.findByWorkspaceIdAndId(workspaceId, id)
                .orElseThrow(() -> new IllegalArgumentException("Business Case not found: " + id));

        existing.setName(updated.getName());
        existing.setDescription(updated.getDescription());
        existing.setProposalId(updated.getProposalId());
        existing.setStatus(updated.getStatus());
        existing.setVersion(updated.getVersion());
        existing.setSubmissionDate(updated.getSubmissionDate());
        existing.setApprovalDate(updated.getApprovalDate());
        existing.setApprover(updated.getApprover());
        existing.setExecutiveSummary(updated.getExecutiveSummary());
        existing.setProblemStatement(updated.getProblemStatement());
        existing.setProposedSolution(updated.getProposedSolution());
        existing.setAlternatives(updated.getAlternatives());
        existing.setTotalInvestment(updated.getTotalInvestment());
        existing.setAnnualBenefit(updated.getAnnualBenefit());
        existing.setPaybackPeriodMonths(updated.getPaybackPeriodMonths());
        existing.setRoi(updated.getRoi());
        existing.setNpv(updated.getNpv());
        existing.setIrr(updated.getIrr());
        existing.setCurrency(updated.getCurrency());
        existing.setTangibleBenefits(updated.getTangibleBenefits());
        existing.setIntangibleBenefits(updated.getIntangibleBenefits());
        existing.setRisks(updated.getRisks());
        existing.setAssumptions(updated.getAssumptions());
        existing.setConstraints(updated.getConstraints());
        existing.setImplementation(updated.getImplementation());
        existing.setTimeline(updated.getTimeline());
        existing.setRecommendation(updated.getRecommendation());
        existing.setTags(updated.getTags());
        existing.setUpdatedAt(LocalDateTime.now());
        existing.setUpdatedBy(updated.getUpdatedBy());

        return businessCaseRepository.save(existing);
    }

    @Transactional
    public void delete(String workspaceId, String id) {
        log.info("Deleting business case {} from workspace {}", id, workspaceId);
        validateWorkspaceExists(workspaceId);

        if (!businessCaseRepository.existsByWorkspaceIdAndId(workspaceId, id)) {
            throw new IllegalArgumentException("Business Case not found: " + id);
        }

        businessCaseRepository.deleteByWorkspaceIdAndId(workspaceId, id);
    }

    @Transactional(readOnly = true)
    public Map<String, Object> getStatistics(String workspaceId) {
        validateWorkspaceExists(workspaceId);

        long total = businessCaseRepository.countByWorkspaceId(workspaceId);
        long approved = businessCaseRepository.countByWorkspaceIdAndStatus(workspaceId, BusinessCaseStatus.APPROVED);

        return Map.of(
                "total", total,
                "approved", approved
        );
    }

    private void validateWorkspaceExists(String workspaceId) {
        if (!workspaceRepository.existsByIdProperty(workspaceId)) {
            throw new IllegalArgumentException("Workspace not found: " + workspaceId);
        }
    }

    private String generateId(String workspaceId) {
        long count = businessCaseRepository.countByWorkspaceId(workspaceId);
        return String.format("BC-%03d", count + 1);
    }
}
