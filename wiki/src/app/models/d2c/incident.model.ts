/**
 * Incident Model - IT4IT D2C Value Stream
 * Service incidents
 */

export enum IncidentStatus {
  NEW = 'NEW',
  ASSIGNED = 'ASSIGNED',
  IN_PROGRESS = 'IN_PROGRESS',
  PENDING = 'PENDING',
  RESOLVED = 'RESOLVED',
  CLOSED = 'CLOSED',
  CANCELLED = 'CANCELLED'
}

export enum IncidentPriority {
  CRITICAL = 'CRITICAL',
  HIGH = 'HIGH',
  MEDIUM = 'MEDIUM',
  LOW = 'LOW'
}

export interface Incident {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  status: IncidentStatus;
  priority: IncidentPriority;
  impact?: string;
  urgency?: string;
  category?: string;
  subcategory?: string;
  reportedBy?: string;
  reportedTime?: string;
  assignee?: string;
  assignedGroup?: string;
  resolvedTime?: string;
  closedTime?: string;
  resolution?: string;
  rootCause?: string;
  configurationItemId?: string;
  problemId?: string;
  changeId?: string;
  slaBreached?: boolean;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface IncidentStats {
  total: number;
  byStatus?: Record<string, number>;
  byPriority?: Record<string, number>;
  slaBreachedCount?: number;
}

export interface CreateIncidentRequest {
  name: string;
  description?: string;
  status?: IncidentStatus;
  priority?: IncidentPriority;
  impact?: string;
  urgency?: string;
  category?: string;
  subcategory?: string;
  reportedBy?: string;
  configurationItemId?: string;
  tags?: string[];
}

export interface UpdateIncidentRequest {
  name: string;
  description?: string;
  status: IncidentStatus;
  priority: IncidentPriority;
  impact?: string;
  urgency?: string;
  category?: string;
  subcategory?: string;
  assignee?: string;
  assignedGroup?: string;
  resolution?: string;
  rootCause?: string;
  problemId?: string;
  changeId?: string;
  tags?: string[];
}
