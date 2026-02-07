/**
 * Budget Model - IT4IT S2P Value Stream
 * Financial allocation for initiatives and projects
 */

export enum BudgetStatus {
  DRAFT = 'DRAFT',
  PROPOSED = 'PROPOSED',
  UNDER_REVIEW = 'UNDER_REVIEW',
  APPROVED = 'APPROVED',
  ALLOCATED = 'ALLOCATED',
  ACTIVE = 'ACTIVE',
  FROZEN = 'FROZEN',
  CLOSED = 'CLOSED',
  CANCELLED = 'CANCELLED'
}

export interface Budget {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  initiativeId?: string;
  projectId?: string;
  status: BudgetStatus;
  budgetType?: string;
  fiscalYear?: number;
  fiscalQuarter?: number;
  plannedAmount?: number;
  allocatedAmount?: number;
  spentAmount?: number;
  remainingAmount?: number;
  currency?: string;
  costCenter?: string;
  accountCode?: string;
  owner?: string;
  approver?: string;
  approvalDate?: string;
  notes?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface BudgetStats {
  total: number;
  byStatus?: Record<string, number>;
  totalPlanned?: number;
  totalAllocated?: number;
  totalSpent?: number;
}

export interface CreateBudgetRequest {
  name: string;
  description?: string;
  initiativeId?: string;
  projectId?: string;
  status?: BudgetStatus;
  budgetType?: string;
  fiscalYear?: number;
  fiscalQuarter?: number;
  plannedAmount?: number;
  allocatedAmount?: number;
  currency?: string;
  costCenter?: string;
  accountCode?: string;
  owner?: string;
  approver?: string;
  notes?: string;
  tags?: string[];
}

export interface UpdateBudgetRequest {
  name: string;
  description?: string;
  initiativeId?: string;
  projectId?: string;
  status: BudgetStatus;
  budgetType?: string;
  fiscalYear?: number;
  fiscalQuarter?: number;
  plannedAmount?: number;
  allocatedAmount?: number;
  spentAmount?: number;
  remainingAmount?: number;
  currency?: string;
  costCenter?: string;
  accountCode?: string;
  owner?: string;
  approver?: string;
  approvalDate?: string;
  notes?: string;
  tags?: string[];
}
