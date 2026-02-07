/**
 * Workaround Model - IT4IT D2C Value Stream
 * Temporary fixes
 */

export enum WorkaroundStatus {
  DRAFT = 'DRAFT',
  PUBLISHED = 'PUBLISHED',
  VERIFIED = 'VERIFIED',
  SUPERSEDED = 'SUPERSEDED',
  DEPRECATED = 'DEPRECATED',
  ARCHIVED = 'ARCHIVED'
}

export interface Workaround {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  status: WorkaroundStatus;
  knownErrorId?: string;
  problemId?: string;
  steps?: string;
  prerequisites?: string;
  limitations?: string;
  riskLevel?: string;
  riskMitigation?: string;
  effectiveness?: string;
  estimatedDuration?: number;
  durationUnit?: string;
  author?: string;
  reviewer?: string;
  approver?: string;
  approvalDate?: string;
  expirationDate?: string;
  usageCount?: number;
  lastUsedDate?: string;
  successRate?: number;
  feedback?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface WorkaroundStats {
  total: number;
  byStatus?: Record<string, number>;
  publishedCount?: number;
  avgSuccessRate?: number;
}

export interface CreateWorkaroundRequest {
  name: string;
  description?: string;
  status?: WorkaroundStatus;
  knownErrorId?: string;
  problemId?: string;
  steps?: string;
  prerequisites?: string;
  limitations?: string;
  riskLevel?: string;
  riskMitigation?: string;
  effectiveness?: string;
  estimatedDuration?: number;
  durationUnit?: string;
  author?: string;
  tags?: string[];
}

export interface UpdateWorkaroundRequest {
  name: string;
  description?: string;
  status: WorkaroundStatus;
  knownErrorId?: string;
  problemId?: string;
  steps?: string;
  prerequisites?: string;
  limitations?: string;
  riskLevel?: string;
  riskMitigation?: string;
  effectiveness?: string;
  estimatedDuration?: number;
  durationUnit?: string;
  reviewer?: string;
  approver?: string;
  expirationDate?: string;
  successRate?: number;
  feedback?: string;
  tags?: string[];
}
