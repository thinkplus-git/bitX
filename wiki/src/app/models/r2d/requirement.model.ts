export type RequirementStatus = 'DRAFT' | 'SUBMITTED' | 'APPROVED' | 'IN_PROGRESS' | 'COMPLETED' | 'REJECTED';
export type RequirementType = 'FUNCTIONAL' | 'NON_FUNCTIONAL' | 'TECHNICAL' | 'BUSINESS';
export type RequirementPriority = 'LOW' | 'MEDIUM' | 'HIGH' | 'CRITICAL';

export interface Requirement {
  id: string;
  workspaceId: string;
  digitalProductId?: string;
  name: string;
  description?: string;
  type: RequirementType;
  status: RequirementStatus;
  priority: RequirementPriority;
  version: string;
  source?: string;
  rationale?: string;
  acceptanceCriteria?: string[];
  stakeholders?: string[];
  dueDate?: string;
  completedDate?: string;
  itemCount?: number;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateRequirementRequest {
  digitalProductId?: string;
  name: string;
  description?: string;
  type: RequirementType;
  status?: RequirementStatus;
  priority?: RequirementPriority;
  version?: string;
  source?: string;
  rationale?: string;
  acceptanceCriteria?: string[];
  stakeholders?: string[];
  dueDate?: string;
  metadata?: Record<string, unknown>;
}

export interface UpdateRequirementRequest {
  name?: string;
  description?: string;
  type?: RequirementType;
  status?: RequirementStatus;
  priority?: RequirementPriority;
  version?: string;
  source?: string;
  rationale?: string;
  acceptanceCriteria?: string[];
  stakeholders?: string[];
  dueDate?: string;
  metadata?: Record<string, unknown>;
}

export interface RequirementStats {
  total: number;
  byStatus: Record<RequirementStatus, number>;
  byType: Record<RequirementType, number>;
  byPriority: Record<RequirementPriority, number>;
}
