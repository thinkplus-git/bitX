export type EnvironmentStatus = 'PROVISIONING' | 'ACTIVE' | 'MAINTENANCE' | 'DECOMMISSIONED';
export type EnvironmentType = 'DEV' | 'TEST' | 'STAGING' | 'UAT' | 'PRODUCTION' | 'DR';

export interface Environment {
  id: string;
  workspaceId: string;
  name: string;
  description?: string;
  type: EnvironmentType;
  status: EnvironmentStatus;
  url?: string;
  region?: string;
  cloudProvider?: string;
  cluster?: string;
  namespace?: string;
  resourceGroup?: string;
  vpnRequired: boolean;
  accessRestricted: boolean;
  approvalRequired: boolean;
  owner?: string;
  team?: string;
  instanceCount?: number;
  lastDeployment?: string;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateEnvironmentRequest {
  name: string;
  description?: string;
  type: EnvironmentType;
  status?: EnvironmentStatus;
  url?: string;
  region?: string;
  cloudProvider?: string;
  cluster?: string;
  namespace?: string;
  resourceGroup?: string;
  vpnRequired?: boolean;
  accessRestricted?: boolean;
  approvalRequired?: boolean;
  owner?: string;
  team?: string;
  metadata?: Record<string, unknown>;
}

export interface UpdateEnvironmentRequest {
  name?: string;
  description?: string;
  type?: EnvironmentType;
  status?: EnvironmentStatus;
  url?: string;
  region?: string;
  cloudProvider?: string;
  cluster?: string;
  namespace?: string;
  resourceGroup?: string;
  vpnRequired?: boolean;
  accessRestricted?: boolean;
  approvalRequired?: boolean;
  owner?: string;
  team?: string;
  metadata?: Record<string, unknown>;
}

export interface EnvironmentStats {
  total: number;
  byStatus: Record<EnvironmentStatus, number>;
  byType: Record<EnvironmentType, number>;
  activeCount: number;
}
