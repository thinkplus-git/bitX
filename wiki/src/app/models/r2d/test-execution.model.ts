export type TestExecutionStatus = 'PENDING' | 'RUNNING' | 'PASSED' | 'FAILED' | 'BLOCKED' | 'SKIPPED';

export interface TestExecution {
  id: string;
  workspaceId: string;
  testCaseId: string;
  buildId?: string;
  releaseId?: string;
  name: string;
  status: TestExecutionStatus;
  executor?: string;
  environment?: string;
  startedAt?: string;
  completedAt?: string;
  duration?: number;
  actualResult?: string;
  errorMessage?: string;
  stackTrace?: string;
  screenshotUrl?: string;
  logUrl?: string;
  retryCount?: number;
  defectId?: string;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateTestExecutionRequest {
  testCaseId: string;
  buildId?: string;
  releaseId?: string;
  name: string;
  executor?: string;
  environment?: string;
  metadata?: Record<string, unknown>;
}

export interface UpdateTestExecutionRequest {
  status?: TestExecutionStatus;
  startedAt?: string;
  completedAt?: string;
  duration?: number;
  actualResult?: string;
  errorMessage?: string;
  stackTrace?: string;
  screenshotUrl?: string;
  logUrl?: string;
  retryCount?: number;
  defectId?: string;
  metadata?: Record<string, unknown>;
}

export interface TestExecutionStats {
  total: number;
  byStatus: Record<TestExecutionStatus, number>;
  passRate: number;
  avgDuration: number;
  failedCount: number;
}
