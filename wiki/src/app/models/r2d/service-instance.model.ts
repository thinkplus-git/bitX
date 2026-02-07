export type ServiceInstanceStatus = 'STARTING' | 'RUNNING' | 'STOPPING' | 'STOPPED' | 'FAILED';
export type HealthStatus = 'HEALTHY' | 'DEGRADED' | 'UNHEALTHY' | 'UNKNOWN';

export interface ServiceInstance {
  id: string;
  workspaceId: string;
  logicalServiceId: string;
  environmentId: string;
  name: string;
  status: ServiceInstanceStatus;
  healthStatus: HealthStatus;
  version: string;
  host: string;
  port: number;
  url?: string;
  replicas?: number;
  cpu?: string;
  memory?: string;
  startedAt?: string;
  lastHealthCheck?: string;
  uptime?: number;
  requestCount?: number;
  errorRate?: number;
  avgResponseTime?: number;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateServiceInstanceRequest {
  logicalServiceId: string;
  environmentId: string;
  name: string;
  version: string;
  host: string;
  port: number;
  url?: string;
  replicas?: number;
  cpu?: string;
  memory?: string;
  metadata?: Record<string, unknown>;
}

export interface UpdateServiceInstanceRequest {
  status?: ServiceInstanceStatus;
  healthStatus?: HealthStatus;
  version?: string;
  host?: string;
  port?: number;
  url?: string;
  replicas?: number;
  cpu?: string;
  memory?: string;
  uptime?: number;
  requestCount?: number;
  errorRate?: number;
  avgResponseTime?: number;
  metadata?: Record<string, unknown>;
}

export interface ServiceInstanceStats {
  total: number;
  byStatus: Record<ServiceInstanceStatus, number>;
  byHealthStatus: Record<HealthStatus, number>;
  runningCount: number;
  totalReplicas: number;
}
