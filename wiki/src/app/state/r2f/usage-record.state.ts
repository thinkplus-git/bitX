import { Injectable, computed, signal } from '@angular/core';
import { UsageRecord, UsageRecordStatus, UsageType, UsageRecordStats } from '../../models/r2f/usage-record.model';

@Injectable({ providedIn: 'root' })
export class UsageRecordState {
  private readonly _items = signal<UsageRecord[]>([]);
  private readonly _selectedId = signal<string | null>(null);
  private readonly _stats = signal<UsageRecordStats | null>(null);
  private readonly _isLoading = signal(false);
  private readonly _error = signal<string | null>(null);
  private readonly _filters = signal<{ status?: UsageRecordStatus; type?: UsageType; subscriptionId?: string; q?: string }>({});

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

  readonly recordedItems = computed(() => this._items().filter(item => item.status === 'RECORDED'));
  readonly billedItems = computed(() => this._items().filter(item => item.status === 'BILLED'));
  readonly itemCount = computed(() => this._items().length);

  setItems(items: UsageRecord[]): void { this._items.set(items); }
  addItem(item: UsageRecord): void { this._items.update(items => [...items, item]); }
  updateItem(id: string, updated: UsageRecord): void { this._items.update(items => items.map(item => item.id === id ? updated : item)); }
  removeItem(id: string): void { this._items.update(items => items.filter(item => item.id !== id)); }
  setSelectedId(id: string | null): void { this._selectedId.set(id); }
  setStats(stats: UsageRecordStats): void { this._stats.set(stats); }
  setLoading(loading: boolean): void { this._isLoading.set(loading); }
  setError(error: string | null): void { this._error.set(error); }
  clearError(): void { this._error.set(null); }
  setFilters(filters: { status?: UsageRecordStatus; type?: UsageType; subscriptionId?: string; q?: string }): void { this._filters.set(filters); }
  reset(): void { this._items.set([]); this._selectedId.set(null); this._stats.set(null); this._error.set(null); this._filters.set({}); }
}
