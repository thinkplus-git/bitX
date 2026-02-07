/**
 * Project Model - IT4IT S2P Value Stream
 * Delivery project for implementing proposals
 */

export enum ProjectStatus {
  PROPOSED = 'PROPOSED',
  APPROVED = 'APPROVED',
  PLANNING = 'PLANNING',
  IN_PROGRESS = 'IN_PROGRESS',
  ON_HOLD = 'ON_HOLD',
  COMPLETED = 'COMPLETED',
  CANCELLED = 'CANCELLED',
  ARCHIVED = 'ARCHIVED'
}

export interface Project {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  proposalId?: string;
  initiativeId?: string;
  status: ProjectStatus;
  projectType?: string;
  methodology?: string;
  startDate?: string;
  plannedEndDate?: string;
  actualEndDate?: string;
  projectManager?: string;
  sponsor?: string;
  teamSize?: number;
  estimatedEffort?: number;
  actualEffort?: number;
  effortUnit?: string;
  budgetId?: string;
  scope?: string;
  objectives?: string;
  deliverables?: string;
  risks?: string;
  milestones?: string;
  phase?: string;
  healthStatus?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface ProjectStats {
  total: number;
  byStatus?: Record<string, number>;
  byHealth?: Record<string, number>;
}

export interface CreateProjectRequest {
  name: string;
  description?: string;
  proposalId?: string;
  initiativeId?: string;
  status?: ProjectStatus;
  projectType?: string;
  methodology?: string;
  startDate?: string;
  plannedEndDate?: string;
  projectManager?: string;
  sponsor?: string;
  teamSize?: number;
  estimatedEffort?: number;
  effortUnit?: string;
  budgetId?: string;
  scope?: string;
  objectives?: string;
  deliverables?: string;
  risks?: string;
  milestones?: string;
  phase?: string;
  tags?: string[];
}

export interface UpdateProjectRequest {
  name: string;
  description?: string;
  proposalId?: string;
  initiativeId?: string;
  status: ProjectStatus;
  projectType?: string;
  methodology?: string;
  startDate?: string;
  plannedEndDate?: string;
  actualEndDate?: string;
  projectManager?: string;
  sponsor?: string;
  teamSize?: number;
  estimatedEffort?: number;
  actualEffort?: number;
  effortUnit?: string;
  budgetId?: string;
  scope?: string;
  objectives?: string;
  deliverables?: string;
  risks?: string;
  milestones?: string;
  phase?: string;
  healthStatus?: string;
  tags?: string[];
}
