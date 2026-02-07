export type ServiceReleaseStatus = 'PLANNED' | 'STAGING' | 'PRODUCTION' | 'DEPRECATED' | 'RETIRED';

export interface ServiceRelease {
  id: string;
  workspaceId: string;
  releaseId: string;
  logicalServiceId: string;
  name: string;
  version: string;
  status: ServiceReleaseStatus;
  description?: string;
  releaseDate?: string;
  endOfLifeDate?: string;
  supportedVersions?: string[];
  dependencies?: string[];
  apiVersion?: string;
  changelog?: string;
  documentationUrl?: string;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateServiceReleaseRequest {
  releaseId: string;
  logicalServiceId: string;
  name: string;
  version: string;
  status?: ServiceReleaseStatus;
  description?: string;
  releaseDate?: string;
  supportedVersions?: string[];
  dependencies?: string[];
  apiVersion?: string;
  changelog?: string;
  documentationUrl?: string;
  metadata?: Record<string, unknown>;
}

export interface UpdateServiceReleaseRequest {
  name?: string;
  version?: string;
  status?: ServiceReleaseStatus;
  description?: string;
  endOfLifeDate?: string;
  supportedVersions?: string[];
  dependencies?: string[];
  apiVersion?: string;
  changelog?: string;
  documentationUrl?: string;
  metadata?: Record<string, unknown>;
}

export interface ServiceReleaseStats {
  total: number;
  byStatus: Record<ServiceReleaseStatus, number>;
  productionCount: number;
  deprecatedCount: number;
}
