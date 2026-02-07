export type ShoppingCartStatus = 'ACTIVE' | 'ABANDONED' | 'CONVERTED' | 'EXPIRED';

export interface CartItem {
  catalogEntryId: string;
  catalogEntryName?: string;
  quantity: number;
  unitPrice: number;
  subtotal: number;
}

export interface ShoppingCart {
  id: string;
  workspaceId: string;
  userId: string;
  userName?: string;
  status: ShoppingCartStatus;
  items: CartItem[];
  itemCount: number;
  subtotal: number;
  tax: number;
  discount: number;
  total: number;
  currency: string;
  expiresAt?: string;
  convertedOrderId?: string;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateShoppingCartRequest {
  userId: string;
  userName?: string;
  items?: CartItem[];
  currency?: string;
  metadata?: Record<string, unknown>;
}

export interface UpdateShoppingCartRequest {
  status?: ShoppingCartStatus;
  items?: CartItem[];
  discount?: number;
  expiresAt?: string;
  metadata?: Record<string, unknown>;
}

export interface AddToCartRequest {
  catalogEntryId: string;
  catalogEntryName?: string;
  quantity: number;
  unitPrice: number;
}

export interface ShoppingCartStats {
  total: number;
  byStatus: Record<ShoppingCartStatus, number>;
  activeCount: number;
  abandonedCount: number;
  conversionRate: number;
  avgCartValue: number;
}
