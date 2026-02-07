/**
 * Workspace Model for Multi-Tenant Architecture
 * BitX Wiki - Pure Angular Implementation
 */

export type WorkspaceStatus = 'ACTIVE' | 'ARCHIVED' | 'SUSPENDED';

export interface Workspace {
  id: string;
  name: string;
  description?: string;
  status: WorkspaceStatus;
  createdAt?: string;
  updatedAt?: string;
  createdBy?: string;
}

export interface WorkspaceStats {
  total: number;
  active: number;
}

export interface CreateWorkspaceRequest {
  id?: string;
  name: string;
  description?: string;
}

export interface UpdateWorkspaceRequest {
  name: string;
  description?: string;
  status?: WorkspaceStatus;
}
