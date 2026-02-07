/**
 * Change Model - IT4IT D2C Value Stream
 * Change requests
 */

export enum ChangeStatus {
  DRAFT = 'DRAFT',
  SUBMITTED = 'SUBMITTED',
  UNDER_REVIEW = 'UNDER_REVIEW',
  APPROVED = 'APPROVED',
  REJECTED = 'REJECTED',
  SCHEDULED = 'SCHEDULED',
  IN_PROGRESS = 'IN_PROGRESS',
  COMPLETED = 'COMPLETED',
  FAILED = 'FAILED',
  CANCELLED = 'CANCELLED',
  ROLLED_BACK = 'ROLLED_BACK'
}

export enum ChangeType {
  STANDARD = 'STANDARD',
  NORMAL = 'NORMAL',
  EMERGENCY = 'EMERGENCY'
}

export interface Change {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  status: ChangeStatus;
  changeType: ChangeType;
  priority?: string;
  risk?: string;
  impact?: string;
  category?: string;
  requestedBy?: string;
  requestedDate?: string;
  assignee?: string;
  assignedGroup?: string;
  plannedStartDate?: string;
  plannedEndDate?: string;
  actualStartDate?: string;
  actualEndDate?: string;
  implementationPlan?: string;
  rollbackPlan?: string;
  testPlan?: string;
  approvedBy?: string;
  approvalDate?: string;
  closureNotes?: string;
  releaseId?: string;
  configurationItemId?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface ChangeStats {
  total: number;
  byStatus?: Record<string, number>;
  byType?: Record<string, number>;
  successRate?: number;
}

export interface CreateChangeRequest {
  name: string;
  description?: string;
  status?: ChangeStatus;
  changeType?: ChangeType;
  priority?: string;
  risk?: string;
  impact?: string;
  category?: string;
  requestedBy?: string;
  plannedStartDate?: string;
  plannedEndDate?: string;
  implementationPlan?: string;
  rollbackPlan?: string;
  testPlan?: string;
  releaseId?: string;
  configurationItemId?: string;
  tags?: string[];
}

export interface UpdateChangeRequest {
  name: string;
  description?: string;
  status: ChangeStatus;
  changeType: ChangeType;
  priority?: string;
  risk?: string;
  impact?: string;
  category?: string;
  assignee?: string;
  assignedGroup?: string;
  plannedStartDate?: string;
  plannedEndDate?: string;
  actualStartDate?: string;
  actualEndDate?: string;
  implementationPlan?: string;
  rollbackPlan?: string;
  testPlan?: string;
  approvedBy?: string;
  closureNotes?: string;
  tags?: string[];
}
