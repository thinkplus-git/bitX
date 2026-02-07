export type EntitlementStatus = 'ACTIVE' | 'SUSPENDED' | 'REVOKED' | 'EXPIRED';
export type EntitlementType = 'ACCESS' | 'USAGE' | 'FEATURE' | 'LICENSE';

export interface Entitlement {
  id: string;
  workspaceId: string;
  subscriptionId: string;
  userId: string;
  userName?: string;
  type: EntitlementType;
  status: EntitlementStatus;
  name: string;
  description?: string;
  resourceId?: string;
  resourceType?: string;
  permissions?: string[];
  usageLimit?: number;
  usageCount?: number;
  grantedDate: string;
  expirationDate?: string;
  lastAccessedDate?: string;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateEntitlementRequest {
  subscriptionId: string;
  userId: string;
  userName?: string;
  type: EntitlementType;
  status?: EntitlementStatus;
  name: string;
  description?: string;
  resourceId?: string;
  resourceType?: string;
  permissions?: string[];
  usageLimit?: number;
  expirationDate?: string;
  metadata?: Record<string, unknown>;
}

export interface UpdateEntitlementRequest {
  status?: EntitlementStatus;
  name?: string;
  description?: string;
  permissions?: string[];
  usageLimit?: number;
  expirationDate?: string;
  metadata?: Record<string, unknown>;
}

export interface EntitlementStats {
  total: number;
  byStatus: Record<EntitlementStatus, number>;
  byType: Record<EntitlementType, number>;
  activeCount: number;
  expiringCount: number;
}
