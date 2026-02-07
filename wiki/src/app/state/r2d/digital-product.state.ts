import { Injectable, computed, signal } from '@angular/core';
import { DigitalProduct, DigitalProductStatus, DigitalProductType, DigitalProductStats } from '../../models/r2d/digital-product.model';

@Injectable({ providedIn: 'root' })
export class DigitalProductState {
  private readonly _items = signal<DigitalProduct[]>([]);
  private readonly _selectedId = signal<string | null>(null);
  private readonly _stats = signal<DigitalProductStats | null>(null);
  private readonly _isLoading = signal(false);
  private readonly _error = signal<string | null>(null);
  private readonly _filters = signal<{ status?: DigitalProductStatus; type?: DigitalProductType; q?: string }>({});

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

  readonly productionProducts = computed(() => this._items().filter(item => item.status === 'PRODUCTION'));
  readonly developmentProducts = computed(() => this._items().filter(item => item.status === 'DEVELOPMENT'));
  readonly itemCount = computed(() => this._items().length);

  setItems(items: DigitalProduct[]): void { this._items.set(items); }
  addItem(item: DigitalProduct): void { this._items.update(items => [...items, item]); }
  updateItem(id: string, updated: DigitalProduct): void { this._items.update(items => items.map(item => item.id === id ? updated : item)); }
  removeItem(id: string): void { this._items.update(items => items.filter(item => item.id !== id)); }
  setSelectedId(id: string | null): void { this._selectedId.set(id); }
  setStats(stats: DigitalProductStats): void { this._stats.set(stats); }
  setLoading(loading: boolean): void { this._isLoading.set(loading); }
  setError(error: string | null): void { this._error.set(error); }
  clearError(): void { this._error.set(null); }
  setFilters(filters: { status?: DigitalProductStatus; type?: DigitalProductType; q?: string }): void { this._filters.set(filters); }
  reset(): void { this._items.set([]); this._selectedId.set(null); this._stats.set(null); this._error.set(null); this._filters.set({}); }
}
