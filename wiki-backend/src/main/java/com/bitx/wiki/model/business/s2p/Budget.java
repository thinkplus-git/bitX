package com.bitx.wiki.model.business.s2p;

import com.bitx.wiki.model.base.WorkspaceScopedEntity;
import com.bitx.wiki.model.business.enums.BudgetStatus;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Property;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

/**
 * IT4IT Budget - Financial allocation for initiatives and projects.
 * Tracks planned vs actual spend for IT investments.
 */
@Node("Budget")
public class Budget extends WorkspaceScopedEntity {

    @Property("initiativeId")
    private String initiativeId;

    @Property("projectId")
    private String projectId;

    @Property("status")
    private BudgetStatus status;

    @Property("budgetType")
    private String budgetType;

    @Property("fiscalYear")
    private Integer fiscalYear;

    @Property("fiscalQuarter")
    private Integer fiscalQuarter;

    @Property("plannedAmount")
    private BigDecimal plannedAmount;

    @Property("allocatedAmount")
    private BigDecimal allocatedAmount;

    @Property("spentAmount")
    private BigDecimal spentAmount;

    @Property("remainingAmount")
    private BigDecimal remainingAmount;

    @Property("currency")
    private String currency;

    @Property("costCenter")
    private String costCenter;

    @Property("accountCode")
    private String accountCode;

    @Property("owner")
    private String owner;

    @Property("approver")
    private String approver;

    @Property("approvalDate")
    private LocalDate approvalDate;

    @Property("notes")
    private String notes;

    @Property("tags")
    private Set<String> tags = new HashSet<>();

    public Budget() {
        super();
    }

    public Budget(String nodeId, String id, LocalDateTime createdAt, LocalDateTime updatedAt,
                  String workspaceId, String name, String description, String createdBy, String updatedBy,
                  String initiativeId, String projectId, BudgetStatus status, String budgetType,
                  Integer fiscalYear, Integer fiscalQuarter, BigDecimal plannedAmount, BigDecimal allocatedAmount,
                  BigDecimal spentAmount, BigDecimal remainingAmount, String currency, String costCenter,
                  String accountCode, String owner, String approver, LocalDate approvalDate, String notes) {
        super(nodeId, id, createdAt, updatedAt, workspaceId, name, description, createdBy, updatedBy);
        this.initiativeId = initiativeId;
        this.projectId = projectId;
        this.status = status;
        this.budgetType = budgetType;
        this.fiscalYear = fiscalYear;
        this.fiscalQuarter = fiscalQuarter;
        this.plannedAmount = plannedAmount;
        this.allocatedAmount = allocatedAmount;
        this.spentAmount = spentAmount;
        this.remainingAmount = remainingAmount;
        this.currency = currency;
        this.costCenter = costCenter;
        this.accountCode = accountCode;
        this.owner = owner;
        this.approver = approver;
        this.approvalDate = approvalDate;
        this.notes = notes;
    }

    // Getters and Setters
    public String getInitiativeId() { return initiativeId; }
    public void setInitiativeId(String initiativeId) { this.initiativeId = initiativeId; }

    public String getProjectId() { return projectId; }
    public void setProjectId(String projectId) { this.projectId = projectId; }

    public BudgetStatus getStatus() { return status; }
    public void setStatus(BudgetStatus status) { this.status = status; }

    public String getBudgetType() { return budgetType; }
    public void setBudgetType(String budgetType) { this.budgetType = budgetType; }

    public Integer getFiscalYear() { return fiscalYear; }
    public void setFiscalYear(Integer fiscalYear) { this.fiscalYear = fiscalYear; }

    public Integer getFiscalQuarter() { return fiscalQuarter; }
    public void setFiscalQuarter(Integer fiscalQuarter) { this.fiscalQuarter = fiscalQuarter; }

    public BigDecimal getPlannedAmount() { return plannedAmount; }
    public void setPlannedAmount(BigDecimal plannedAmount) { this.plannedAmount = plannedAmount; }

    public BigDecimal getAllocatedAmount() { return allocatedAmount; }
    public void setAllocatedAmount(BigDecimal allocatedAmount) { this.allocatedAmount = allocatedAmount; }

    public BigDecimal getSpentAmount() { return spentAmount; }
    public void setSpentAmount(BigDecimal spentAmount) { this.spentAmount = spentAmount; }

    public BigDecimal getRemainingAmount() { return remainingAmount; }
    public void setRemainingAmount(BigDecimal remainingAmount) { this.remainingAmount = remainingAmount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getCostCenter() { return costCenter; }
    public void setCostCenter(String costCenter) { this.costCenter = costCenter; }

    public String getAccountCode() { return accountCode; }
    public void setAccountCode(String accountCode) { this.accountCode = accountCode; }

    public String getOwner() { return owner; }
    public void setOwner(String owner) { this.owner = owner; }

    public String getApprover() { return approver; }
    public void setApprover(String approver) { this.approver = approver; }

    public LocalDate getApprovalDate() { return approvalDate; }
    public void setApprovalDate(LocalDate approvalDate) { this.approvalDate = approvalDate; }

    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }

    public Set<String> getTags() { return tags; }
    public void setTags(Set<String> tags) { this.tags = tags; }

    // Builder
    public static BudgetBuilder builder() { return new BudgetBuilder(); }

    public static class BudgetBuilder {
        private String nodeId;
        private String id;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private String workspaceId;
        private String name;
        private String description;
        private String createdBy;
        private String updatedBy;
        private String initiativeId;
        private String projectId;
        private BudgetStatus status = BudgetStatus.DRAFT;
        private String budgetType;
        private Integer fiscalYear;
        private Integer fiscalQuarter;
        private BigDecimal plannedAmount;
        private BigDecimal allocatedAmount;
        private BigDecimal spentAmount;
        private BigDecimal remainingAmount;
        private String currency = "USD";
        private String costCenter;
        private String accountCode;
        private String owner;
        private String approver;
        private LocalDate approvalDate;
        private String notes;

        public BudgetBuilder nodeId(String nodeId) { this.nodeId = nodeId; return this; }
        public BudgetBuilder id(String id) { this.id = id; return this; }
        public BudgetBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public BudgetBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public BudgetBuilder workspaceId(String workspaceId) { this.workspaceId = workspaceId; return this; }
        public BudgetBuilder name(String name) { this.name = name; return this; }
        public BudgetBuilder description(String description) { this.description = description; return this; }
        public BudgetBuilder createdBy(String createdBy) { this.createdBy = createdBy; return this; }
        public BudgetBuilder updatedBy(String updatedBy) { this.updatedBy = updatedBy; return this; }
        public BudgetBuilder initiativeId(String initiativeId) { this.initiativeId = initiativeId; return this; }
        public BudgetBuilder projectId(String projectId) { this.projectId = projectId; return this; }
        public BudgetBuilder status(BudgetStatus status) { this.status = status; return this; }
        public BudgetBuilder budgetType(String budgetType) { this.budgetType = budgetType; return this; }
        public BudgetBuilder fiscalYear(Integer fiscalYear) { this.fiscalYear = fiscalYear; return this; }
        public BudgetBuilder fiscalQuarter(Integer fiscalQuarter) { this.fiscalQuarter = fiscalQuarter; return this; }
        public BudgetBuilder plannedAmount(BigDecimal plannedAmount) { this.plannedAmount = plannedAmount; return this; }
        public BudgetBuilder allocatedAmount(BigDecimal allocatedAmount) { this.allocatedAmount = allocatedAmount; return this; }
        public BudgetBuilder spentAmount(BigDecimal spentAmount) { this.spentAmount = spentAmount; return this; }
        public BudgetBuilder remainingAmount(BigDecimal remainingAmount) { this.remainingAmount = remainingAmount; return this; }
        public BudgetBuilder currency(String currency) { this.currency = currency; return this; }
        public BudgetBuilder costCenter(String costCenter) { this.costCenter = costCenter; return this; }
        public BudgetBuilder accountCode(String accountCode) { this.accountCode = accountCode; return this; }
        public BudgetBuilder owner(String owner) { this.owner = owner; return this; }
        public BudgetBuilder approver(String approver) { this.approver = approver; return this; }
        public BudgetBuilder approvalDate(LocalDate approvalDate) { this.approvalDate = approvalDate; return this; }
        public BudgetBuilder notes(String notes) { this.notes = notes; return this; }

        public Budget build() {
            return new Budget(nodeId, id, createdAt, updatedAt, workspaceId, name, description,
                    createdBy, updatedBy, initiativeId, projectId, status, budgetType, fiscalYear,
                    fiscalQuarter, plannedAmount, allocatedAmount, spentAmount, remainingAmount,
                    currency, costCenter, accountCode, owner, approver, approvalDate, notes);
        }
    }
}
