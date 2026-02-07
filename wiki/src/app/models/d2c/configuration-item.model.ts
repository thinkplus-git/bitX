/**
 * ConfigurationItem Model - IT4IT D2C Value Stream
 * CMDB items
 */

export enum ConfigurationItemStatus {
  PLANNED = 'PLANNED',
  ORDERED = 'ORDERED',
  RECEIVED = 'RECEIVED',
  IN_STOCK = 'IN_STOCK',
  DEPLOYED = 'DEPLOYED',
  IN_USE = 'IN_USE',
  IN_MAINTENANCE = 'IN_MAINTENANCE',
  DECOMMISSIONED = 'DECOMMISSIONED',
  RETIRED = 'RETIRED',
  DISPOSED = 'DISPOSED'
}

export interface ConfigurationItem {
  id: string;
  nodeId?: string;
  workspaceId: string;
  name: string;
  description?: string;
  status: ConfigurationItemStatus;
  ciType?: string;
  ciClass?: string;
  category?: string;
  subcategory?: string;
  manufacturer?: string;
  model?: string;
  version?: string;
  serialNumber?: string;
  assetTag?: string;
  location?: string;
  environment?: string;
  owner?: string;
  supportGroup?: string;
  installDate?: string;
  warrantyExpiry?: string;
  endOfLifeDate?: string;
  operatingSystem?: string;
  ipAddress?: string;
  hostname?: string;
  criticality?: string;
  cost?: number;
  currency?: string;
  parentCiId?: string;
  attributes?: string;
  tags?: string[];
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface ConfigurationItemStats {
  total: number;
  byStatus?: Record<string, number>;
  byType?: Record<string, number>;
  byCriticality?: Record<string, number>;
}

export interface CreateConfigurationItemRequest {
  name: string;
  description?: string;
  status?: ConfigurationItemStatus;
  ciType?: string;
  ciClass?: string;
  category?: string;
  subcategory?: string;
  manufacturer?: string;
  model?: string;
  version?: string;
  serialNumber?: string;
  assetTag?: string;
  location?: string;
  environment?: string;
  owner?: string;
  supportGroup?: string;
  operatingSystem?: string;
  ipAddress?: string;
  hostname?: string;
  criticality?: string;
  cost?: number;
  currency?: string;
  parentCiId?: string;
  attributes?: string;
  tags?: string[];
}

export interface UpdateConfigurationItemRequest {
  name: string;
  description?: string;
  status: ConfigurationItemStatus;
  ciType?: string;
  ciClass?: string;
  category?: string;
  subcategory?: string;
  manufacturer?: string;
  model?: string;
  version?: string;
  serialNumber?: string;
  assetTag?: string;
  location?: string;
  environment?: string;
  owner?: string;
  supportGroup?: string;
  installDate?: string;
  warrantyExpiry?: string;
  endOfLifeDate?: string;
  operatingSystem?: string;
  ipAddress?: string;
  hostname?: string;
  criticality?: string;
  cost?: number;
  currency?: string;
  parentCiId?: string;
  attributes?: string;
  tags?: string[];
}
