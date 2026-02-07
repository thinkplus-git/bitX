/**
 * Runbook Model - IT4IT D2C Value Stream
 * Operational procedures
 */

export enum RunbookStatus {
  DRAFT = 'DRAFT',
  UNDER_REVIEW = 'UNDER_REVIEW',
  APPROVED = 'APPROVED',
  PUBLISHED = 'PUBLISHED',
  DEPRECATED = 'DEPRECATED',
  ARCHIVED = 'ARCHIVED'
}

export interface Runbook {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  status: RunbookStatus;
  runbookType?: string;
  category?: string;
  version?: string;
  owner?: string;
  author?: string;
  reviewer?: string;
  approver?: string;
  approvalDate?: string;
  lastReviewDate?: string;
  nextReviewDate?: string;
  prerequisites?: string;
  steps?: string;
  rollbackProcedure?: string;
  estimatedDuration?: number;
  durationUnit?: string;
  targetAudience?: string;
  relatedServices?: string;
  relatedCIs?: string;
  attachments?: string;
  usageCount?: number;
  lastUsedDate?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface RunbookStats {
  total: number;
  byStatus?: Record<string, number>;
  byType?: Record<string, number>;
  publishedCount?: number;
}

export interface CreateRunbookRequest {
  name: string;
  description?: string;
  status?: RunbookStatus;
  runbookType?: string;
  category?: string;
  version?: string;
  owner?: string;
  author?: string;
  prerequisites?: string;
  steps?: string;
  rollbackProcedure?: string;
  estimatedDuration?: number;
  durationUnit?: string;
  targetAudience?: string;
  relatedServices?: string;
  relatedCIs?: string;
  tags?: string[];
}

export interface UpdateRunbookRequest {
  name: string;
  description?: string;
  status: RunbookStatus;
  runbookType?: string;
  category?: string;
  version?: string;
  owner?: string;
  reviewer?: string;
  approver?: string;
  nextReviewDate?: string;
  prerequisites?: string;
  steps?: string;
  rollbackProcedure?: string;
  estimatedDuration?: number;
  durationUnit?: string;
  targetAudience?: string;
  relatedServices?: string;
  relatedCIs?: string;
  attachments?: string;
  tags?: string[];
}
