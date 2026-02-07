/**
 * Incident Model - IT4IT D2C Value Stream
 * Workspace-scoped business data
 */

export enum IncidentSeverity {
  CRITICAL = 'CRITICAL',
  HIGH = 'HIGH',
  MEDIUM = 'MEDIUM',
  LOW = 'LOW'
}

export enum IncidentStatus {
  NEW = 'NEW',
  ASSIGNED = 'ASSIGNED',
  IN_PROGRESS = 'IN_PROGRESS',
  PENDING = 'PENDING',
  RESOLVED = 'RESOLVED',
  CLOSED = 'CLOSED'
}

export interface Incident {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name?: string;
  title: string;
  description?: string;
  severity: IncidentSeverity;
  status: IncidentStatus;
  assignee?: string;
  affectedService?: string;
  digitalProductId?: string;
  reportedAt?: string;
  resolvedAt?: string;
  resolutionNotes?: string;
  category?: string;
  impact?: string;
  urgency?: string;
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface IncidentStats {
  total: number;
  open?: number;
  resolved?: number;
  closed?: number;
  byStatus?: Record<string, number>;
  bySeverity?: Record<string, number>;
}

export interface CreateIncidentRequest {
  id?: string;
  title: string;
  description?: string;
  severity?: IncidentSeverity;
  status?: IncidentStatus;
  assignee?: string;
  affectedService?: string;
  digitalProductId?: string;
  category?: string;
  impact?: string;
  urgency?: string;
}

export interface UpdateIncidentRequest {
  title?: string;
  description?: string;
  severity?: IncidentSeverity;
  status?: IncidentStatus;
  assignee?: string;
  affectedService?: string;
  digitalProductId?: string;
  resolutionNotes?: string;
  category?: string;
  impact?: string;
  urgency?: string;
}
