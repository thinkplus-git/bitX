/**
 * Digital Product Model - IT4IT R2D Value Stream
 * Workspace-scoped business data
 */

export enum DigitalProductStatus {
  PLANNED = 'PLANNED',
  CONCEPTUAL = 'CONCEPTUAL',
  IN_DEVELOPMENT = 'IN_DEVELOPMENT',
  DEVELOPMENT = 'DEVELOPMENT',
  TESTING = 'TESTING',
  ACTIVE = 'ACTIVE',
  PRODUCTION = 'PRODUCTION',
  DEPRECATED = 'DEPRECATED',
  RETIRED = 'RETIRED'
}

export interface DigitalProduct {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  version?: string;
  status: DigitalProductStatus;
  owner?: string;
  productManager?: string;
  valueStreamId?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface DigitalProductStats {
  total: number;
  byStatus?: Record<string, number>;
}

export interface CreateDigitalProductRequest {
  id?: string;
  name: string;
  description?: string;
  version?: string;
  status?: DigitalProductStatus;
  owner?: string;
  productManager?: string;
  valueStreamId?: string;
  tags?: string[];
}

export interface UpdateDigitalProductRequest {
  name: string;
  description?: string;
  version?: string;
  status: DigitalProductStatus;
  owner?: string;
  productManager?: string;
  valueStreamId?: string;
  tags?: string[];
}
