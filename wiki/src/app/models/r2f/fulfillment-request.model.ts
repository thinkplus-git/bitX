export type FulfillmentRequestStatus = 'SUBMITTED' | 'APPROVED' | 'IN_PROGRESS' | 'COMPLETED' | 'REJECTED' | 'CANCELLED';
export type FulfillmentPriority = 'LOW' | 'MEDIUM' | 'HIGH' | 'CRITICAL';

export interface FulfillmentRequest {
  id: string;
  workspaceId: string;
  subscriptionId?: string;
  catalogEntryId: string;
  requesterId: string;
  requesterName?: string;
  status: FulfillmentRequestStatus;
  priority: FulfillmentPriority;
  title: string;
  description?: string;
  quantity: number;
  requestedDate: string;
  dueDate?: string;
  completedDate?: string;
  assigneeId?: string;
  assigneeName?: string;
  approvalNotes?: string;
  fulfillmentNotes?: string;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateFulfillmentRequestRequest {
  subscriptionId?: string;
  catalogEntryId: string;
  requesterId: string;
  requesterName?: string;
  priority?: FulfillmentPriority;
  title: string;
  description?: string;
  quantity: number;
  dueDate?: string;
  metadata?: Record<string, unknown>;
}

export interface UpdateFulfillmentRequestRequest {
  status?: FulfillmentRequestStatus;
  priority?: FulfillmentPriority;
  title?: string;
  description?: string;
  quantity?: number;
  dueDate?: string;
  assigneeId?: string;
  assigneeName?: string;
  approvalNotes?: string;
  fulfillmentNotes?: string;
  metadata?: Record<string, unknown>;
}

export interface FulfillmentRequestStats {
  total: number;
  byStatus: Record<FulfillmentRequestStatus, number>;
  byPriority: Record<FulfillmentPriority, number>;
  avgFulfillmentTime: number;
  openCount: number;
}
