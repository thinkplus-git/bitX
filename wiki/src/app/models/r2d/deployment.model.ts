export type DeploymentStatus = 'PENDING' | 'IN_PROGRESS' | 'SUCCESS' | 'FAILED' | 'ROLLED_BACK';
export type DeploymentType = 'BLUE_GREEN' | 'CANARY' | 'ROLLING' | 'RECREATE';

export interface Deployment {
  id: string;
  workspaceId: string;
  releaseId: string;
  environmentId: string;
  name: string;
  type: DeploymentType;
  status: DeploymentStatus;
  version: string;
  description?: string;
  scheduledAt?: string;
  startedAt?: string;
  completedAt?: string;
  duration?: number;
  deployedBy?: string;
  approvedBy?: string;
  rollbackReason?: string;
  logUrl?: string;
  healthCheckUrl?: string;
  healthStatus?: string;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateDeploymentRequest {
  releaseId: string;
  environmentId: string;
  name: string;
  type: DeploymentType;
  version: string;
  description?: string;
  scheduledAt?: string;
  metadata?: Record<string, unknown>;
}

export interface UpdateDeploymentRequest {
  status?: DeploymentStatus;
  startedAt?: string;
  completedAt?: string;
  duration?: number;
  deployedBy?: string;
  approvedBy?: string;
  rollbackReason?: string;
  logUrl?: string;
  healthCheckUrl?: string;
  healthStatus?: string;
  metadata?: Record<string, unknown>;
}

export interface DeploymentStats {
  total: number;
  byStatus: Record<DeploymentStatus, number>;
  byType: Record<DeploymentType, number>;
  successRate: number;
  avgDuration: number;
}
