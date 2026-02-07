export type DigitalProductStatus = 'CONCEPT' | 'PLANNING' | 'DEVELOPMENT' | 'TESTING' | 'PRODUCTION' | 'RETIRED';
export type DigitalProductType = 'APPLICATION' | 'PLATFORM' | 'SERVICE' | 'API' | 'DATA_PRODUCT';

export interface DigitalProduct {
  id: string;
  workspaceId: string;
  servicePortfolioId?: string;
  name: string;
  description?: string;
  type: DigitalProductType;
  status: DigitalProductStatus;
  version: string;
  owner?: string;
  team?: string;
  roadmapUrl?: string;
  documentationUrl?: string;
  repositoryUrl?: string;
  releaseCount?: number;
  activeIncidents?: number;
  customerSatisfaction?: number;
  tags?: string[];
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateDigitalProductRequest {
  servicePortfolioId?: string;
  name: string;
  description?: string;
  type: DigitalProductType;
  status?: DigitalProductStatus;
  version?: string;
  owner?: string;
  team?: string;
  roadmapUrl?: string;
  documentationUrl?: string;
  repositoryUrl?: string;
  tags?: string[];
  metadata?: Record<string, unknown>;
}

export interface UpdateDigitalProductRequest {
  name?: string;
  description?: string;
  type?: DigitalProductType;
  status?: DigitalProductStatus;
  version?: string;
  owner?: string;
  team?: string;
  roadmapUrl?: string;
  documentationUrl?: string;
  repositoryUrl?: string;
  tags?: string[];
  metadata?: Record<string, unknown>;
}

export interface DigitalProductStats {
  total: number;
  byStatus: Record<DigitalProductStatus, number>;
  byType: Record<DigitalProductType, number>;
  productionCount: number;
  avgSatisfaction: number;
}
