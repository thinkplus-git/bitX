/**
 * ChangeTask Model - IT4IT D2C Value Stream
 * Individual tasks within a change
 */

export enum ChangeTaskStatus {
  PENDING = 'PENDING',
  ASSIGNED = 'ASSIGNED',
  IN_PROGRESS = 'IN_PROGRESS',
  COMPLETED = 'COMPLETED',
  FAILED = 'FAILED',
  SKIPPED = 'SKIPPED',
  CANCELLED = 'CANCELLED'
}

export interface ChangeTask {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  status: ChangeTaskStatus;
  changeId: string;
  taskType?: string;
  sequence?: number;
  assignee?: string;
  assignedGroup?: string;
  plannedStartDate?: string;
  plannedEndDate?: string;
  actualStartDate?: string;
  actualEndDate?: string;
  estimatedDuration?: number;
  actualDuration?: number;
  durationUnit?: string;
  instructions?: string;
  verificationSteps?: string;
  rollbackInstructions?: string;
  result?: string;
  notes?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface ChangeTaskStats {
  total: number;
  byStatus?: Record<string, number>;
  completionRate?: number;
}

export interface CreateChangeTaskRequest {
  name: string;
  description?: string;
  status?: ChangeTaskStatus;
  changeId: string;
  taskType?: string;
  sequence?: number;
  assignee?: string;
  assignedGroup?: string;
  plannedStartDate?: string;
  plannedEndDate?: string;
  estimatedDuration?: number;
  durationUnit?: string;
  instructions?: string;
  verificationSteps?: string;
  rollbackInstructions?: string;
  tags?: string[];
}

export interface UpdateChangeTaskRequest {
  name: string;
  description?: string;
  status: ChangeTaskStatus;
  taskType?: string;
  sequence?: number;
  assignee?: string;
  assignedGroup?: string;
  plannedStartDate?: string;
  plannedEndDate?: string;
  actualStartDate?: string;
  actualEndDate?: string;
  actualDuration?: number;
  instructions?: string;
  verificationSteps?: string;
  rollbackInstructions?: string;
  result?: string;
  notes?: string;
  tags?: string[];
}
