/**
 * Proposal Model - IT4IT S2P Value Stream
 * Project proposal for fulfilling demands
 */

export enum ProposalStatus {
  DRAFT = 'DRAFT',
  SUBMITTED = 'SUBMITTED',
  UNDER_REVIEW = 'UNDER_REVIEW',
  APPROVED = 'APPROVED',
  REJECTED = 'REJECTED',
  DEFERRED = 'DEFERRED',
  WITHDRAWN = 'WITHDRAWN'
}

export interface Proposal {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  demandId?: string;
  initiativeId?: string;
  status: ProposalStatus;
  proposedBy?: string;
  submissionDate?: string;
  decisionDate?: string;
  estimatedCost?: number;
  estimatedDuration?: number;
  durationUnit?: string;
  solutionApproach?: string;
  alternatives?: string;
  risks?: string;
  assumptions?: string;
  constraints?: string;
  approver?: string;
  approvalNotes?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface ProposalStats {
  total: number;
  byStatus?: Record<string, number>;
}

export interface CreateProposalRequest {
  name: string;
  description?: string;
  demandId?: string;
  initiativeId?: string;
  status?: ProposalStatus;
  proposedBy?: string;
  submissionDate?: string;
  estimatedCost?: number;
  estimatedDuration?: number;
  durationUnit?: string;
  solutionApproach?: string;
  alternatives?: string;
  risks?: string;
  assumptions?: string;
  constraints?: string;
  tags?: string[];
}

export interface UpdateProposalRequest {
  name: string;
  description?: string;
  demandId?: string;
  initiativeId?: string;
  status: ProposalStatus;
  proposedBy?: string;
  submissionDate?: string;
  decisionDate?: string;
  estimatedCost?: number;
  estimatedDuration?: number;
  durationUnit?: string;
  solutionApproach?: string;
  alternatives?: string;
  risks?: string;
  assumptions?: string;
  constraints?: string;
  approver?: string;
  approvalNotes?: string;
  tags?: string[];
}
