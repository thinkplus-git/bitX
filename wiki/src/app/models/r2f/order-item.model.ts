export type OrderItemStatus = 'PENDING' | 'ALLOCATED' | 'SHIPPED' | 'DELIVERED' | 'CANCELLED';

export interface OrderItem {
  id: string;
  workspaceId: string;
  orderId: string;
  catalogEntryId: string;
  catalogEntryName?: string;
  status: OrderItemStatus;
  quantity: number;
  unitPrice: number;
  discount: number;
  subtotal: number;
  tax: number;
  total: number;
  currency: string;
  notes?: string;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateOrderItemRequest {
  orderId: string;
  catalogEntryId: string;
  catalogEntryName?: string;
  quantity: number;
  unitPrice: number;
  discount?: number;
  tax?: number;
  notes?: string;
  metadata?: Record<string, unknown>;
}

export interface UpdateOrderItemRequest {
  status?: OrderItemStatus;
  quantity?: number;
  unitPrice?: number;
  discount?: number;
  tax?: number;
  notes?: string;
  metadata?: Record<string, unknown>;
}

export interface OrderItemStats {
  total: number;
  byStatus: Record<OrderItemStatus, number>;
  totalQuantity: number;
  totalRevenue: number;
}
