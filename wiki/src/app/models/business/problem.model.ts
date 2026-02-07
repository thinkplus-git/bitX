/**
 * Problem Model - IT4IT D2C Value Stream
 * Workspace-scoped business data
 */

import { Priority } from '../requirement.model';

export enum ProblemStatus {
  NEW = 'NEW',
  INVESTIGATING = 'INVESTIGATING',
  ROOT_CAUSE_IDENTIFIED = 'ROOT_CAUSE_IDENTIFIED',
  KNOWN_ERROR = 'KNOWN_ERROR',
  RESOLVED = 'RESOLVED',
  CLOSED = 'CLOSED'
}

export interface Problem {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name?: string;
  title: string;
  description?: string;
  status: ProblemStatus;
  priority?: Priority;
  assignee?: string;
  rootCause?: string;
  workaround?: string;
  affectedService?: string;
  digitalProductId?: string;
  category?: string;
  knownErrorId?: string;
  relatedIncidentIds?: string[];
  resolvedAt?: string;
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface ProblemStats {
  total: number;
  byStatus?: Record<string, number>;
}

export interface CreateProblemRequest {
  id?: string;
  title: string;
  description?: string;
  status?: ProblemStatus;
  priority?: Priority;
  assignee?: string;
  rootCause?: string;
  workaround?: string;
  affectedService?: string;
  digitalProductId?: string;
  category?: string;
  relatedIncidentIds?: string[];
}

export interface UpdateProblemRequest {
  title?: string;
  description?: string;
  status?: ProblemStatus;
  priority?: Priority;
  assignee?: string;
  rootCause?: string;
  workaround?: string;
  affectedService?: string;
  digitalProductId?: string;
  category?: string;
  knownErrorId?: string;
}
