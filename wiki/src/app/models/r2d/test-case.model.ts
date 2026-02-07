export type TestCaseStatus = 'DRAFT' | 'READY' | 'DEPRECATED';
export type TestCaseType = 'UNIT' | 'INTEGRATION' | 'E2E' | 'PERFORMANCE' | 'SECURITY';
export type TestCasePriority = 'LOW' | 'MEDIUM' | 'HIGH' | 'CRITICAL';

export interface TestCase {
  id: string;
  workspaceId: string;
  requirementId?: string;
  name: string;
  description?: string;
  type: TestCaseType;
  status: TestCaseStatus;
  priority: TestCasePriority;
  preconditions?: string;
  steps?: string[];
  expectedResult?: string;
  automatable: boolean;
  automated: boolean;
  scriptPath?: string;
  estimatedDuration?: number;
  tags?: string[];
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateTestCaseRequest {
  requirementId?: string;
  name: string;
  description?: string;
  type: TestCaseType;
  status?: TestCaseStatus;
  priority?: TestCasePriority;
  preconditions?: string;
  steps?: string[];
  expectedResult?: string;
  automatable?: boolean;
  automated?: boolean;
  scriptPath?: string;
  estimatedDuration?: number;
  tags?: string[];
  metadata?: Record<string, unknown>;
}

export interface UpdateTestCaseRequest {
  name?: string;
  description?: string;
  type?: TestCaseType;
  status?: TestCaseStatus;
  priority?: TestCasePriority;
  preconditions?: string;
  steps?: string[];
  expectedResult?: string;
  automatable?: boolean;
  automated?: boolean;
  scriptPath?: string;
  estimatedDuration?: number;
  tags?: string[];
  metadata?: Record<string, unknown>;
}

export interface TestCaseStats {
  total: number;
  byStatus: Record<TestCaseStatus, number>;
  byType: Record<TestCaseType, number>;
  byPriority: Record<TestCasePriority, number>;
  automatedCount: number;
  automationRate: number;
}
