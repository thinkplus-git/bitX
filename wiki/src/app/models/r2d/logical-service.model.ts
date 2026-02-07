export type LogicalServiceStatus = 'DESIGN' | 'DEVELOPMENT' | 'TESTING' | 'PRODUCTION' | 'DEPRECATED';
export type LogicalServiceType = 'API' | 'WEB' | 'BATCH' | 'INTEGRATION' | 'DATA';

export interface LogicalService {
  id: string;
  workspaceId: string;
  conceptualServiceId?: string;
  name: string;
  description?: string;
  type: LogicalServiceType;
  status: LogicalServiceStatus;
  version: string;
  owner?: string;
  team?: string;
  technology?: string;
  apiSpecUrl?: string;
  documentationUrl?: string;
  repositoryUrl?: string;
  sla?: string;
  instanceCount?: number;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateLogicalServiceRequest {
  conceptualServiceId?: string;
  name: string;
  description?: string;
  type: LogicalServiceType;
  status?: LogicalServiceStatus;
  version?: string;
  owner?: string;
  team?: string;
  technology?: string;
  apiSpecUrl?: string;
  documentationUrl?: string;
  repositoryUrl?: string;
  sla?: string;
  metadata?: Record<string, unknown>;
}

export interface UpdateLogicalServiceRequest {
  name?: string;
  description?: string;
  type?: LogicalServiceType;
  status?: LogicalServiceStatus;
  version?: string;
  owner?: string;
  team?: string;
  technology?: string;
  apiSpecUrl?: string;
  documentationUrl?: string;
  repositoryUrl?: string;
  sla?: string;
  metadata?: Record<string, unknown>;
}

export interface LogicalServiceStats {
  total: number;
  byStatus: Record<LogicalServiceStatus, number>;
  byType: Record<LogicalServiceType, number>;
  productionCount: number;
}
