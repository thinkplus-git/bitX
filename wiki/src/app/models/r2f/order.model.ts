export type OrderStatus = 'DRAFT' | 'SUBMITTED' | 'PROCESSING' | 'COMPLETED' | 'CANCELLED' | 'FAILED';
export type PaymentStatus = 'PENDING' | 'PAID' | 'REFUNDED' | 'FAILED';

export interface Order {
  id: string;
  workspaceId: string;
  fulfillmentRequestId?: string;
  customerId: string;
  customerName?: string;
  status: OrderStatus;
  paymentStatus: PaymentStatus;
  orderNumber: string;
  orderDate: string;
  completedDate?: string;
  subtotal: number;
  tax: number;
  discount: number;
  total: number;
  currency: string;
  itemCount: number;
  shippingAddress?: string;
  billingAddress?: string;
  notes?: string;
  metadata?: Record<string, unknown>;
  createdAt: string;
  updatedAt: string;
  createdBy?: string;
  updatedBy?: string;
}

export interface CreateOrderRequest {
  fulfillmentRequestId?: string;
  customerId: string;
  customerName?: string;
  status?: OrderStatus;
  subtotal: number;
  tax?: number;
  discount?: number;
  currency: string;
  shippingAddress?: string;
  billingAddress?: string;
  notes?: string;
  metadata?: Record<string, unknown>;
}

export interface UpdateOrderRequest {
  status?: OrderStatus;
  paymentStatus?: PaymentStatus;
  subtotal?: number;
  tax?: number;
  discount?: number;
  shippingAddress?: string;
  billingAddress?: string;
  notes?: string;
  metadata?: Record<string, unknown>;
}

export interface OrderStats {
  total: number;
  byStatus: Record<OrderStatus, number>;
  byPaymentStatus: Record<PaymentStatus, number>;
  totalRevenue: number;
  avgOrderValue: number;
}
