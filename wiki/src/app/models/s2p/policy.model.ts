/**
 * Policy Model - IT4IT S2P Value Stream
 * Governance policy for IT services
 */

export enum PolicyStatus {
  DRAFT = 'DRAFT',
  UNDER_REVIEW = 'UNDER_REVIEW',
  APPROVED = 'APPROVED',
  ACTIVE = 'ACTIVE',
  SUSPENDED = 'SUSPENDED',
  RETIRED = 'RETIRED',
  ARCHIVED = 'ARCHIVED'
}

export interface Policy {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  policyType?: string;
  status: PolicyStatus;
  version?: string;
  effectiveDate?: string;
  expirationDate?: string;
  reviewDate?: string;
  owner?: string;
  approver?: string;
  scope?: string;
  applicability?: string;
  requirements?: string;
  exceptions?: string;
  consequences?: string;
  references?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface PolicyStats {
  total: number;
  byStatus?: Record<string, number>;
  byType?: Record<string, number>;
}

export interface CreatePolicyRequest {
  name: string;
  description?: string;
  policyType?: string;
  status?: PolicyStatus;
  version?: string;
  effectiveDate?: string;
  expirationDate?: string;
  reviewDate?: string;
  owner?: string;
  approver?: string;
  scope?: string;
  applicability?: string;
  requirements?: string;
  exceptions?: string;
  consequences?: string;
  references?: string;
  tags?: string[];
}

export interface UpdatePolicyRequest {
  name: string;
  description?: string;
  policyType?: string;
  status: PolicyStatus;
  version?: string;
  effectiveDate?: string;
  expirationDate?: string;
  reviewDate?: string;
  owner?: string;
  approver?: string;
  scope?: string;
  applicability?: string;
  requirements?: string;
  exceptions?: string;
  consequences?: string;
  references?: string;
  tags?: string[];
}
