/**
 * Change Model - IT4IT D2C Value Stream
 * Workspace-scoped business data
 */

import { Priority } from '../requirement.model';

export enum ChangeType {
  STANDARD = 'STANDARD',
  NORMAL = 'NORMAL',
  EMERGENCY = 'EMERGENCY',
  EXPEDITED = 'EXPEDITED'
}

export enum ChangeStatus {
  DRAFT = 'DRAFT',
  SUBMITTED = 'SUBMITTED',
  APPROVED = 'APPROVED',
  REJECTED = 'REJECTED',
  SCHEDULED = 'SCHEDULED',
  IN_PROGRESS = 'IN_PROGRESS',
  IMPLEMENTED = 'IMPLEMENTED',
  COMPLETED = 'COMPLETED',
  FAILED = 'FAILED',
  ROLLED_BACK = 'ROLLED_BACK',
  CANCELLED = 'CANCELLED',
  CLOSED = 'CLOSED'
}

export interface Change {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name?: string;
  title: string;
  description?: string;
  type: ChangeType;
  status: ChangeStatus;
  priority: Priority;
  assignee?: string;
  approver?: string;
  affectedService?: string;
  digitalProductId?: string;
  justification?: string;
  riskAssessment?: string;
  backoutPlan?: string;
  implementationPlan?: string;
  scheduledStart?: string;
  scheduledEnd?: string;
  actualStart?: string;
  actualEnd?: string;
  category?: string;
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface ChangeStats {
  total: number;
  byStatus?: Record<string, number>;
  byType?: Record<string, number>;
}

export interface CreateChangeRequest {
  id?: string;
  title: string;
  description?: string;
  type?: ChangeType;
  status?: ChangeStatus;
  priority?: Priority;
  assignee?: string;
  approver?: string;
  affectedService?: string;
  digitalProductId?: string;
  justification?: string;
  riskAssessment?: string;
  backoutPlan?: string;
  rollbackPlan?: string;
  implementationPlan?: string;
  scheduledStart?: string;
  scheduledEnd?: string;
  category?: string;
}

export interface UpdateChangeRequest {
  title?: string;
  description?: string;
  type?: ChangeType;
  status?: ChangeStatus;
  priority?: Priority;
  assignee?: string;
  approver?: string;
  affectedService?: string;
  digitalProductId?: string;
  justification?: string;
  riskAssessment?: string;
  backoutPlan?: string;
  rollbackPlan?: string;
  implementationPlan?: string;
  scheduledStart?: string;
  scheduledEnd?: string;
  actualStart?: string;
  actualEnd?: string;
  category?: string;
}
