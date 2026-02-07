export type UsageRecordStatus = 'RECORDED' | 'VALIDATED' | 'BILLED' | 'DISPUTED';
export type UsageType = 'API_CALL' | 'STORAGE' | 'COMPUTE' | 'BANDWIDTH' | 'TRANSACTION' | 'OTHER';

export interface UsageRecord {
  id: string;
  workspaceId: string;
  subscriptionId: string;
  entitlementId?: string;
  userId: string;
  userName?: string;
  type: UsageType;
  status: UsageRecordStatus;
  resourceId?: string;
  resourceName?: string;
  quantity: number;
  unit: string;
  unitPrice?: number;
  totalCost?: number;
  currency?: string;
  usageDate: string;
  startTime: string;
  endTime?: string;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateUsageRecordRequest {
  subscriptionId: string;
  entitlementId?: string;
  userId: string;
  userName?: string;
  type: UsageType;
  resourceId?: string;
  resourceName?: string;
  quantity: number;
  unit: string;
  unitPrice?: number;
  usageDate: string;
  startTime: string;
  endTime?: string;
  metadata?: Record<string, unknown>;
}

export interface UpdateUsageRecordRequest {
  status?: UsageRecordStatus;
  quantity?: number;
  unitPrice?: number;
  endTime?: string;
  metadata?: Record<string, unknown>;
}

export interface UsageRecordStats {
  total: number;
  byStatus: Record<UsageRecordStatus, number>;
  byType: Record<UsageType, number>;
  totalQuantity: number;
  totalCost: number;
}
