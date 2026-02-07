/**
 * Demand Model - IT4IT S2P Value Stream
 * Business demand for IT capabilities
 */

export enum DemandStatus {
  NEW = 'NEW',
  UNDER_REVIEW = 'UNDER_REVIEW',
  APPROVED = 'APPROVED',
  REJECTED = 'REJECTED',
  IN_PROGRESS = 'IN_PROGRESS',
  FULFILLED = 'FULFILLED',
  CANCELLED = 'CANCELLED',
  DEFERRED = 'DEFERRED'
}

export enum Priority {
  CRITICAL = 'CRITICAL',
  HIGH = 'HIGH',
  MEDIUM = 'MEDIUM',
  LOW = 'LOW'
}

export interface Demand {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  initiativeId?: string;
  status: DemandStatus;
  priority: Priority;
  requestor?: string;
  businessUnit?: string;
  requestDate?: string;
  targetDate?: string;
  businessJustification?: string;
  expectedBenefits?: string;
  impactAssessment?: string;
  demandType?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface DemandStats {
  total: number;
  byStatus?: Record<string, number>;
  byPriority?: Record<string, number>;
}

export interface CreateDemandRequest {
  name: string;
  description?: string;
  initiativeId?: string;
  status?: DemandStatus;
  priority?: Priority;
  requestor?: string;
  businessUnit?: string;
  requestDate?: string;
  targetDate?: string;
  businessJustification?: string;
  expectedBenefits?: string;
  impactAssessment?: string;
  demandType?: string;
  tags?: string[];
}

export interface UpdateDemandRequest {
  name: string;
  description?: string;
  initiativeId?: string;
  status: DemandStatus;
  priority: Priority;
  requestor?: string;
  businessUnit?: string;
  requestDate?: string;
  targetDate?: string;
  businessJustification?: string;
  expectedBenefits?: string;
  impactAssessment?: string;
  demandType?: string;
  tags?: string[];
}
