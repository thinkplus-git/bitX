/**
 * KnownError Model - IT4IT D2C Value Stream
 * Documented errors with workarounds
 */

export enum KnownErrorStatus {
  DRAFT = 'DRAFT',
  PUBLISHED = 'PUBLISHED',
  UNDER_REVIEW = 'UNDER_REVIEW',
  OBSOLETE = 'OBSOLETE',
  ARCHIVED = 'ARCHIVED'
}

export interface KnownError {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  status: KnownErrorStatus;
  problemId?: string;
  rootCause?: string;
  symptoms?: string;
  workaround?: string;
  workaroundEffectiveness?: string;
  permanentSolution?: string;
  solutionEta?: string;
  affectedServices?: string;
  affectedCIs?: string;
  documentedBy?: string;
  documentedDate?: string;
  reviewedBy?: string;
  reviewDate?: string;
  usageCount?: number;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface KnownErrorStats {
  total: number;
  byStatus?: Record<string, number>;
  publishedCount?: number;
}

export interface CreateKnownErrorRequest {
  name: string;
  description?: string;
  status?: KnownErrorStatus;
  problemId?: string;
  rootCause?: string;
  symptoms?: string;
  workaround?: string;
  workaroundEffectiveness?: string;
  permanentSolution?: string;
  solutionEta?: string;
  affectedServices?: string;
  affectedCIs?: string;
  tags?: string[];
}

export interface UpdateKnownErrorRequest {
  name: string;
  description?: string;
  status: KnownErrorStatus;
  problemId?: string;
  rootCause?: string;
  symptoms?: string;
  workaround?: string;
  workaroundEffectiveness?: string;
  permanentSolution?: string;
  solutionEta?: string;
  affectedServices?: string;
  affectedCIs?: string;
  reviewedBy?: string;
  tags?: string[];
}
