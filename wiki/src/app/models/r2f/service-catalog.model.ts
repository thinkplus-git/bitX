export type ServiceCatalogStatus = 'DRAFT' | 'PUBLISHED' | 'DEPRECATED' | 'ARCHIVED';

export interface ServiceCatalog {
  id: string;
  workspaceId: string;
  name: string;
  description?: string;
  version: string;
  status: ServiceCatalogStatus;
  publishedDate?: string;
  owner?: string;
  categories?: string[];
  entryCount?: number;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateServiceCatalogRequest {
  name: string;
  description?: string;
  version?: string;
  status?: ServiceCatalogStatus;
  owner?: string;
  categories?: string[];
  metadata?: Record<string, unknown>;
}

export interface UpdateServiceCatalogRequest {
  name?: string;
  description?: string;
  version?: string;
  status?: ServiceCatalogStatus;
  owner?: string;
  categories?: string[];
  metadata?: Record<string, unknown>;
}

export interface ServiceCatalogStats {
  total: number;
  byStatus: Record<ServiceCatalogStatus, number>;
  totalEntries: number;
}
