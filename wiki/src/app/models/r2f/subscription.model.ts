export type SubscriptionStatus = 'PENDING' | 'ACTIVE' | 'SUSPENDED' | 'CANCELLED' | 'EXPIRED';
export type BillingCycle = 'MONTHLY' | 'QUARTERLY' | 'ANNUAL' | 'ONE_TIME';

export interface Subscription {
  id: string;
  workspaceId: string;
  offerId: string;
  subscriberId: string;
  subscriberName?: string;
  status: SubscriptionStatus;
  billingCycle: BillingCycle;
  startDate: string;
  endDate?: string;
  renewalDate?: string;
  autoRenew: boolean;
  quantity: number;
  unitPrice: number;
  totalPrice: number;
  currency: string;
  notes?: string;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateSubscriptionRequest {
  offerId: string;
  subscriberId: string;
  subscriberName?: string;
  status?: SubscriptionStatus;
  billingCycle: BillingCycle;
  startDate: string;
  endDate?: string;
  autoRenew?: boolean;
  quantity: number;
  notes?: string;
  metadata?: Record<string, unknown>;
}

export interface UpdateSubscriptionRequest {
  status?: SubscriptionStatus;
  billingCycle?: BillingCycle;
  endDate?: string;
  renewalDate?: string;
  autoRenew?: boolean;
  quantity?: number;
  notes?: string;
  metadata?: Record<string, unknown>;
}

export interface SubscriptionStats {
  total: number;
  byStatus: Record<SubscriptionStatus, number>;
  byBillingCycle: Record<BillingCycle, number>;
  activeCount: number;
  monthlyRevenue: number;
}
