/**
 * Initiative Model - IT4IT S2P Value Stream
 * Strategic initiative linked to strategy
 */

export enum InitiativeStatus {
  PROPOSED = 'PROPOSED',
  UNDER_REVIEW = 'UNDER_REVIEW',
  APPROVED = 'APPROVED',
  PLANNING = 'PLANNING',
  IN_PROGRESS = 'IN_PROGRESS',
  ON_HOLD = 'ON_HOLD',
  COMPLETED = 'COMPLETED',
  CANCELLED = 'CANCELLED',
  ARCHIVED = 'ARCHIVED'
}

export interface Initiative {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  strategyId?: string;
  status: InitiativeStatus;
  startDate?: string;
  targetDate?: string;
  actualEndDate?: string;
  priority?: number;
  owner?: string;
  sponsor?: string;
  estimatedBudget?: number;
  actualBudget?: number;
  benefits?: string;
  risks?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface InitiativeStats {
  total: number;
  byStatus?: Record<string, number>;
}

export interface CreateInitiativeRequest {
  name: string;
  description?: string;
  strategyId?: string;
  status?: InitiativeStatus;
  startDate?: string;
  targetDate?: string;
  priority?: number;
  owner?: string;
  sponsor?: string;
  estimatedBudget?: number;
  benefits?: string;
  risks?: string;
  tags?: string[];
}

export interface UpdateInitiativeRequest {
  name: string;
  description?: string;
  strategyId?: string;
  status: InitiativeStatus;
  startDate?: string;
  targetDate?: string;
  actualEndDate?: string;
  priority?: number;
  owner?: string;
  sponsor?: string;
  estimatedBudget?: number;
  actualBudget?: number;
  benefits?: string;
  risks?: string;
  tags?: string[];
}
