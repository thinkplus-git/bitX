/**
 * Problem Model - IT4IT D2C Value Stream
 * Root cause analysis
 */

export enum ProblemStatus {
  NEW = 'NEW',
  ASSIGNED = 'ASSIGNED',
  IN_PROGRESS = 'IN_PROGRESS',
  ROOT_CAUSE_IDENTIFIED = 'ROOT_CAUSE_IDENTIFIED',
  KNOWN_ERROR = 'KNOWN_ERROR',
  RESOLVED = 'RESOLVED',
  CLOSED = 'CLOSED'
}

export interface Problem {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  status: ProblemStatus;
  priority?: string;
  impact?: string;
  category?: string;
  subcategory?: string;
  assignee?: string;
  assignedGroup?: string;
  rootCause?: string;
  workaround?: string;
  permanentSolution?: string;
  identifiedTime?: string;
  resolvedTime?: string;
  closedTime?: string;
  relatedIncidentCount?: number;
  knownErrorId?: string;
  configurationItemId?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface ProblemStats {
  total: number;
  byStatus?: Record<string, number>;
  avgResolutionTime?: number;
}

export interface CreateProblemRequest {
  name: string;
  description?: string;
  status?: ProblemStatus;
  priority?: string;
  impact?: string;
  category?: string;
  subcategory?: string;
  configurationItemId?: string;
  tags?: string[];
}

export interface UpdateProblemRequest {
  name: string;
  description?: string;
  status: ProblemStatus;
  priority?: string;
  impact?: string;
  category?: string;
  subcategory?: string;
  assignee?: string;
  assignedGroup?: string;
  rootCause?: string;
  workaround?: string;
  permanentSolution?: string;
  knownErrorId?: string;
  tags?: string[];
}
