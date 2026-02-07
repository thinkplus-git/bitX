export type SourceCodeStatus = 'ACTIVE' | 'ARCHIVED' | 'DEPRECATED';
export type RepositoryType = 'GIT' | 'SVN' | 'MERCURIAL';

export interface SourceCode {
  id: string;
  workspaceId: string;
  designSpecificationId?: string;
  name: string;
  description?: string;
  repositoryType: RepositoryType;
  repositoryUrl: string;
  branch: string;
  status: SourceCodeStatus;
  language?: string;
  framework?: string;
  version?: string;
  lastCommit?: string;
  lastCommitDate?: string;
  contributors?: string[];
  loc?: number;
  coverage?: number;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateSourceCodeRequest {
  designSpecificationId?: string;
  name: string;
  description?: string;
  repositoryType: RepositoryType;
  repositoryUrl: string;
  branch: string;
  status?: SourceCodeStatus;
  language?: string;
  framework?: string;
  version?: string;
  contributors?: string[];
  metadata?: Record<string, unknown>;
}

export interface UpdateSourceCodeRequest {
  name?: string;
  description?: string;
  repositoryType?: RepositoryType;
  repositoryUrl?: string;
  branch?: string;
  status?: SourceCodeStatus;
  language?: string;
  framework?: string;
  version?: string;
  lastCommit?: string;
  contributors?: string[];
  loc?: number;
  coverage?: number;
  metadata?: Record<string, unknown>;
}

export interface SourceCodeStats {
  total: number;
  byStatus: Record<SourceCodeStatus, number>;
  byRepositoryType: Record<RepositoryType, number>;
  totalLoc: number;
  avgCoverage: number;
}
