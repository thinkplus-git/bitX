export type DefectStatus = 'NEW' | 'CONFIRMED' | 'IN_PROGRESS' | 'FIXED' | 'VERIFIED' | 'CLOSED' | 'REJECTED';
export type DefectSeverity = 'TRIVIAL' | 'MINOR' | 'MAJOR' | 'CRITICAL' | 'BLOCKER';
export type DefectPriority = 'LOW' | 'MEDIUM' | 'HIGH' | 'URGENT';

export interface Defect {
  id: string;
  workspaceId: string;
  sourceCodeId?: string;
  testExecutionId?: string;
  title: string;
  description?: string;
  status: DefectStatus;
  severity: DefectSeverity;
  priority: DefectPriority;
  reporter?: string;
  assignee?: string;
  environment?: string;
  version?: string;
  stepsToReproduce?: string[];
  expectedBehavior?: string;
  actualBehavior?: string;
  rootCause?: string;
  resolution?: string;
  fixedInVersion?: string;
  dueDate?: string;
  resolvedDate?: string;
  attachments?: string[];
  tags?: string[];
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateDefectRequest {
  sourceCodeId?: string;
  testExecutionId?: string;
  title: string;
  description?: string;
  severity: DefectSeverity;
  priority?: DefectPriority;
  reporter?: string;
  assignee?: string;
  environment?: string;
  version?: string;
  stepsToReproduce?: string[];
  expectedBehavior?: string;
  actualBehavior?: string;
  dueDate?: string;
  attachments?: string[];
  tags?: string[];
  metadata?: Record<string, unknown>;
}

export interface UpdateDefectRequest {
  title?: string;
  description?: string;
  status?: DefectStatus;
  severity?: DefectSeverity;
  priority?: DefectPriority;
  assignee?: string;
  rootCause?: string;
  resolution?: string;
  fixedInVersion?: string;
  dueDate?: string;
  attachments?: string[];
  tags?: string[];
  metadata?: Record<string, unknown>;
}

export interface DefectStats {
  total: number;
  byStatus: Record<DefectStatus, number>;
  bySeverity: Record<DefectSeverity, number>;
  byPriority: Record<DefectPriority, number>;
  openCount: number;
  avgResolutionTime: number;
}
