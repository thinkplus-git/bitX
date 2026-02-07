/**
 * Event Model - IT4IT D2C Value Stream
 * System/monitoring events
 */

export enum EventStatus {
  NEW = 'NEW',
  ACKNOWLEDGED = 'ACKNOWLEDGED',
  PROCESSING = 'PROCESSING',
  ESCALATED = 'ESCALATED',
  RESOLVED = 'RESOLVED',
  CLOSED = 'CLOSED',
  SUPPRESSED = 'SUPPRESSED'
}

export enum EventSeverity {
  CRITICAL = 'CRITICAL',
  MAJOR = 'MAJOR',
  MINOR = 'MINOR',
  WARNING = 'WARNING',
  INFORMATIONAL = 'INFORMATIONAL'
}

export interface Event {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  status: EventStatus;
  severity: EventSeverity;
  source?: string;
  sourceType?: string;
  category?: string;
  eventTime?: string;
  detectedTime?: string;
  acknowledgedTime?: string;
  resolvedTime?: string;
  configurationItemId?: string;
  correlationId?: string;
  rawData?: string;
  assignee?: string;
  notes?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface EventStats {
  total: number;
  byStatus?: Record<string, number>;
  bySeverity?: Record<string, number>;
}

export interface CreateEventRequest {
  name: string;
  description?: string;
  status?: EventStatus;
  severity?: EventSeverity;
  source?: string;
  sourceType?: string;
  category?: string;
  eventTime?: string;
  configurationItemId?: string;
  correlationId?: string;
  rawData?: string;
  tags?: string[];
}

export interface UpdateEventRequest {
  name: string;
  description?: string;
  status: EventStatus;
  severity: EventSeverity;
  source?: string;
  sourceType?: string;
  category?: string;
  acknowledgedTime?: string;
  resolvedTime?: string;
  assignee?: string;
  notes?: string;
  tags?: string[];
}
