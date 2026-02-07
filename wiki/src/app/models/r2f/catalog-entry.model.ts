export type CatalogEntryStatus = 'DRAFT' | 'ACTIVE' | 'SUSPENDED' | 'RETIRED';
export type CatalogEntryType = 'SERVICE' | 'PRODUCT' | 'BUNDLE' | 'RESOURCE';

export interface CatalogEntry {
  id: string;
  workspaceId: string;
  catalogId: string;
  name: string;
  description?: string;
  type: CatalogEntryType;
  status: CatalogEntryStatus;
  category?: string;
  subcategory?: string;
  version: string;
  price?: number;
  currency?: string;
  unit?: string;
  sla?: string;
  fulfillmentTime?: string;
  prerequisites?: string[];
  tags?: string[];
  imageUrl?: string;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateCatalogEntryRequest {
  catalogId: string;
  name: string;
  description?: string;
  type: CatalogEntryType;
  status?: CatalogEntryStatus;
  category?: string;
  subcategory?: string;
  version?: string;
  price?: number;
  currency?: string;
  unit?: string;
  sla?: string;
  fulfillmentTime?: string;
  prerequisites?: string[];
  tags?: string[];
  imageUrl?: string;
  metadata?: Record<string, unknown>;
}

export interface UpdateCatalogEntryRequest {
  name?: string;
  description?: string;
  type?: CatalogEntryType;
  status?: CatalogEntryStatus;
  category?: string;
  subcategory?: string;
  version?: string;
  price?: number;
  currency?: string;
  unit?: string;
  sla?: string;
  fulfillmentTime?: string;
  prerequisites?: string[];
  tags?: string[];
  imageUrl?: string;
  metadata?: Record<string, unknown>;
}

export interface CatalogEntryStats {
  total: number;
  byStatus: Record<CatalogEntryStatus, number>;
  byType: Record<CatalogEntryType, number>;
}
