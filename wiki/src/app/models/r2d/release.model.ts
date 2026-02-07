export type ReleaseStatus = 'PLANNED' | 'IN_PROGRESS' | 'READY' | 'DEPLOYED' | 'ROLLED_BACK';
export type ReleaseType = 'MAJOR' | 'MINOR' | 'PATCH' | 'HOTFIX';

export interface Release {
  id: string;
  workspaceId: string;
  buildId?: string;
  digitalProductId?: string;
  name: string;
  version: string;
  type: ReleaseType;
  status: ReleaseStatus;
  description?: string;
  releaseNotes?: string;
  plannedDate?: string;
  actualDate?: string;
  features?: string[];
  bugFixes?: string[];
  breakingChanges?: string[];
  knownIssues?: string[];
  approvedBy?: string;
  approvedDate?: string;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateReleaseRequest {
  buildId?: string;
  digitalProductId?: string;
  name: string;
  version: string;
  type: ReleaseType;
  status?: ReleaseStatus;
  description?: string;
  releaseNotes?: string;
  plannedDate?: string;
  features?: string[];
  bugFixes?: string[];
  breakingChanges?: string[];
  metadata?: Record<string, unknown>;
}

export interface UpdateReleaseRequest {
  name?: string;
  version?: string;
  type?: ReleaseType;
  status?: ReleaseStatus;
  description?: string;
  releaseNotes?: string;
  plannedDate?: string;
  actualDate?: string;
  features?: string[];
  bugFixes?: string[];
  breakingChanges?: string[];
  knownIssues?: string[];
  approvedBy?: string;
  metadata?: Record<string, unknown>;
}

export interface ReleaseStats {
  total: number;
  byStatus: Record<ReleaseStatus, number>;
  byType: Record<ReleaseType, number>;
  deployedCount: number;
}
