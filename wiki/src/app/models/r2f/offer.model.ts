export type OfferStatus = 'DRAFT' | 'ACTIVE' | 'EXPIRED' | 'WITHDRAWN';
export type OfferType = 'STANDARD' | 'PROMOTIONAL' | 'CUSTOM' | 'TRIAL';

export interface Offer {
  id: string;
  workspaceId: string;
  catalogEntryId: string;
  name: string;
  description?: string;
  type: OfferType;
  status: OfferStatus;
  price: number;
  currency: string;
  discountPercent?: number;
  validFrom: string;
  validUntil?: string;
  maxSubscriptions?: number;
  currentSubscriptions?: number;
  terms?: string;
  conditions?: string[];
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateOfferRequest {
  catalogEntryId: string;
  name: string;
  description?: string;
  type: OfferType;
  status?: OfferStatus;
  price: number;
  currency: string;
  discountPercent?: number;
  validFrom: string;
  validUntil?: string;
  maxSubscriptions?: number;
  terms?: string;
  conditions?: string[];
  metadata?: Record<string, unknown>;
}

export interface UpdateOfferRequest {
  name?: string;
  description?: string;
  type?: OfferType;
  status?: OfferStatus;
  price?: number;
  currency?: string;
  discountPercent?: number;
  validFrom?: string;
  validUntil?: string;
  maxSubscriptions?: number;
  terms?: string;
  conditions?: string[];
  metadata?: Record<string, unknown>;
}

export interface OfferStats {
  total: number;
  byStatus: Record<OfferStatus, number>;
  byType: Record<OfferType, number>;
  totalRevenue: number;
}
