/**
 * Strategy Model - IT4IT S2P Value Stream
 * Enterprise IT strategy definition
 */

export enum StrategyStatus {
  DRAFT = 'DRAFT',
  PROPOSED = 'PROPOSED',
  APPROVED = 'APPROVED',
  ACTIVE = 'ACTIVE',
  ON_HOLD = 'ON_HOLD',
  COMPLETED = 'COMPLETED',
  CANCELLED = 'CANCELLED',
  ARCHIVED = 'ARCHIVED'
}

export interface Strategy {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  vision?: string;
  objectives?: string;
  status: StrategyStatus;
  startDate?: string;
  endDate?: string;
  priority?: number;
  owner?: string;
  sponsor?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface StrategyStats {
  total: number;
  byStatus?: Record<string, number>;
}

export interface CreateStrategyRequest {
  name: string;
  description?: string;
  vision?: string;
  objectives?: string;
  status?: StrategyStatus;
  startDate?: string;
  endDate?: string;
  priority?: number;
  owner?: string;
  sponsor?: string;
  tags?: string[];
}

export interface UpdateStrategyRequest {
  name: string;
  description?: string;
  vision?: string;
  objectives?: string;
  status: StrategyStatus;
  startDate?: string;
  endDate?: string;
  priority?: number;
  owner?: string;
  sponsor?: string;
  tags?: string[];
}
