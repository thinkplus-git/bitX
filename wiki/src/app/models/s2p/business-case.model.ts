/**
 * BusinessCase Model - IT4IT S2P Value Stream
 * Value justification for a proposal
 */

export enum BusinessCaseStatus {
  DRAFT = 'DRAFT',
  SUBMITTED = 'SUBMITTED',
  UNDER_REVIEW = 'UNDER_REVIEW',
  APPROVED = 'APPROVED',
  REJECTED = 'REJECTED',
  DEFERRED = 'DEFERRED',
  WITHDRAWN = 'WITHDRAWN',
  ARCHIVED = 'ARCHIVED'
}

export interface BusinessCase {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  proposalId?: string;
  status: BusinessCaseStatus;
  version?: string;
  submissionDate?: string;
  approvalDate?: string;
  approver?: string;
  executiveSummary?: string;
  problemStatement?: string;
  proposedSolution?: string;
  alternatives?: string;
  totalInvestment?: number;
  annualBenefit?: number;
  paybackPeriodMonths?: number;
  roi?: number;
  npv?: number;
  irr?: number;
  currency?: string;
  tangibleBenefits?: string;
  intangibleBenefits?: string;
  risks?: string;
  assumptions?: string;
  constraints?: string;
  implementation?: string;
  timeline?: string;
  recommendation?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface BusinessCaseStats {
  total: number;
  byStatus?: Record<string, number>;
  totalInvestment?: number;
  totalBenefit?: number;
}

export interface CreateBusinessCaseRequest {
  name: string;
  description?: string;
  proposalId?: string;
  status?: BusinessCaseStatus;
  version?: string;
  submissionDate?: string;
  executiveSummary?: string;
  problemStatement?: string;
  proposedSolution?: string;
  alternatives?: string;
  totalInvestment?: number;
  annualBenefit?: number;
  paybackPeriodMonths?: number;
  roi?: number;
  npv?: number;
  irr?: number;
  currency?: string;
  tangibleBenefits?: string;
  intangibleBenefits?: string;
  risks?: string;
  assumptions?: string;
  constraints?: string;
  implementation?: string;
  timeline?: string;
  recommendation?: string;
  tags?: string[];
}

export interface UpdateBusinessCaseRequest {
  name: string;
  description?: string;
  proposalId?: string;
  status: BusinessCaseStatus;
  version?: string;
  submissionDate?: string;
  approvalDate?: string;
  approver?: string;
  executiveSummary?: string;
  problemStatement?: string;
  proposedSolution?: string;
  alternatives?: string;
  totalInvestment?: number;
  annualBenefit?: number;
  paybackPeriodMonths?: number;
  roi?: number;
  npv?: number;
  irr?: number;
  currency?: string;
  tangibleBenefits?: string;
  intangibleBenefits?: string;
  risks?: string;
  assumptions?: string;
  constraints?: string;
  implementation?: string;
  timeline?: string;
  recommendation?: string;
  tags?: string[];
}
