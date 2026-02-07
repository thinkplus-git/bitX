export type RequirementItemStatus = 'PENDING' | 'IN_PROGRESS' | 'COMPLETED' | 'DEFERRED';

export interface RequirementItem {
  id: string;
  workspaceId: string;
  requirementId: string;
  name: string;
  description?: string;
  status: RequirementItemStatus;
  sequence: number;
  testable: boolean;
  verificationMethod?: string;
  notes?: string;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateRequirementItemRequest {
  requirementId: string;
  name: string;
  description?: string;
  status?: RequirementItemStatus;
  sequence?: number;
  testable?: boolean;
  verificationMethod?: string;
  notes?: string;
  metadata?: Record<string, unknown>;
}

export interface UpdateRequirementItemRequest {
  name?: string;
  description?: string;
  status?: RequirementItemStatus;
  sequence?: number;
  testable?: boolean;
  verificationMethod?: string;
  notes?: string;
  metadata?: Record<string, unknown>;
}

export interface RequirementItemStats {
  total: number;
  byStatus: Record<RequirementItemStatus, number>;
  testableCount: number;
}
