import { Injectable, computed, signal } from '@angular/core';
import { Order, OrderStatus, PaymentStatus, OrderStats } from '../../models/r2f/order.model';

@Injectable({ providedIn: 'root' })
export class OrderState {
  private readonly _items = signal<Order[]>([]);
  private readonly _selectedId = signal<string | null>(null);
  private readonly _stats = signal<OrderStats | null>(null);
  private readonly _isLoading = signal(false);
  private readonly _error = signal<string | null>(null);
  private readonly _filters = signal<{ status?: OrderStatus; paymentStatus?: PaymentStatus; q?: string }>({});

  readonly items = this._items.asReadonly();
  readonly selectedId = this._selectedId.asReadonly();
  readonly stats = this._stats.asReadonly();
  readonly isLoading = this._isLoading.asReadonly();
  readonly error = this._error.asReadonly();
  readonly filters = this._filters.asReadonly();

  readonly selectedItem = computed(() => {
    const id = this._selectedId();
    return id ? this._items().find(item => item.id === id) ?? null : null;
  });

  readonly processingOrders = computed(() => this._items().filter(item => item.status === 'PROCESSING'));
  readonly completedOrders = computed(() => this._items().filter(item => item.status === 'COMPLETED'));
  readonly itemCount = computed(() => this._items().length);

  setItems(items: Order[]): void { this._items.set(items); }
  addItem(item: Order): void { this._items.update(items => [...items, item]); }
  updateItem(id: string, updated: Order): void { this._items.update(items => items.map(item => item.id === id ? updated : item)); }
  removeItem(id: string): void { this._items.update(items => items.filter(item => item.id !== id)); }
  setSelectedId(id: string | null): void { this._selectedId.set(id); }
  setStats(stats: OrderStats): void { this._stats.set(stats); }
  setLoading(loading: boolean): void { this._isLoading.set(loading); }
  setError(error: string | null): void { this._error.set(error); }
  clearError(): void { this._error.set(null); }
  setFilters(filters: { status?: OrderStatus; paymentStatus?: PaymentStatus; q?: string }): void { this._filters.set(filters); }
  reset(): void { this._items.set([]); this._selectedId.set(null); this._stats.set(null); this._error.set(null); this._filters.set({}); }
}
