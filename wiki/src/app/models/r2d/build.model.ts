export type BuildStatus = 'QUEUED' | 'RUNNING' | 'SUCCESS' | 'FAILED' | 'CANCELLED';
export type BuildType = 'CI' | 'NIGHTLY' | 'RELEASE' | 'HOTFIX';

export interface Build {
  id: string;
  workspaceId: string;
  sourceCodeId: string;
  name: string;
  buildNumber: string;
  type: BuildType;
  status: BuildStatus;
  version: string;
  branch: string;
  commit: string;
  triggeredBy?: string;
  startedAt?: string;
  completedAt?: string;
  duration?: number;
  artifactUrl?: string;
  logUrl?: string;
  testsPassed?: number;
  testsFailed?: number;
  coverage?: number;
  errorMessage?: string;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateBuildRequest {
  sourceCodeId: string;
  name: string;
  type: BuildType;
  version: string;
  branch: string;
  commit: string;
  metadata?: Record<string, unknown>;
}

export interface UpdateBuildRequest {
  status?: BuildStatus;
  startedAt?: string;
  completedAt?: string;
  duration?: number;
  artifactUrl?: string;
  logUrl?: string;
  testsPassed?: number;
  testsFailed?: number;
  coverage?: number;
  errorMessage?: string;
  metadata?: Record<string, unknown>;
}

export interface BuildStats {
  total: number;
  byStatus: Record<BuildStatus, number>;
  byType: Record<BuildType, number>;
  successRate: number;
  avgDuration: number;
}
