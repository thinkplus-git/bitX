/**
 * Requirement Model for Requirements Management
 * BitX Wiki - Pure Angular Implementation
 */

export type RequirementType = 'BUSINESS' | 'FUNCTIONAL' | 'NON_FUNCTIONAL';
export type RequirementStatus = 'DRAFT' | 'APPROVED' | 'IMPLEMENTED' | 'VERIFIED';
export type Priority = 'CRITICAL' | 'HIGH' | 'MEDIUM' | 'LOW';

export interface Requirement {
  id: string;
  workspaceId: string;
  title: string;
  description?: string;
  type: RequirementType;
  status: RequirementStatus;
  priority: Priority;
  acceptanceCriteria?: string;
  rationale?: string;
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
  assignedTo?: string;
}

export interface RequirementStats {
  total: number;
  byStatus: {
    draft: number;
    approved: number;
    implemented: number;
    verified: number;
  };
}

export interface CreateRequirementRequest {
  id?: string;
  title: string;
  description?: string;
  type?: RequirementType;
  status?: RequirementStatus;
  priority?: Priority;
  acceptanceCriteria?: string;
  rationale?: string;
  assignedTo?: string;
}

export interface UpdateRequirementRequest {
  title: string;
  description?: string;
  type: RequirementType;
  status: RequirementStatus;
  priority: Priority;
  acceptanceCriteria?: string;
  rationale?: string;
  assignedTo?: string;
}

export interface RequirementTraceability {
  requirement: Requirement;
  dependencies: Requirement[];
  dependents: Requirement[];
  children: Requirement[];
  traces: Requirement[];
}

export interface DependencyRequest {
  dependencyId: string;
}

export interface ChildRequest {
  childId: string;
}

export interface TraceRequest {
  targetId: string;
}

export interface RelationshipResponse {
  message: string;
  requirementId?: string;
  dependencyId?: string;
  parentId?: string;
  childId?: string;
  sourceId?: string;
  targetId?: string;
}
