import { Injectable, computed, signal } from '@angular/core';
import { ServiceCatalog, ServiceCatalogStatus, ServiceCatalogStats } from '../../models/r2f/service-catalog.model';

@Injectable({ providedIn: 'root' })
export class ServiceCatalogState {
  private readonly _items = signal<ServiceCatalog[]>([]);
  private readonly _selectedId = signal<string | null>(null);
  private readonly _stats = signal<ServiceCatalogStats | null>(null);
  private readonly _isLoading = signal(false);
  private readonly _error = signal<string | null>(null);
  private readonly _filters = signal<{ status?: ServiceCatalogStatus; q?: string }>({});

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

  readonly publishedItems = computed(() => this._items().filter(item => item.status === 'PUBLISHED'));
  readonly draftItems = computed(() => this._items().filter(item => item.status === 'DRAFT'));
  readonly itemCount = computed(() => this._items().length);

  setItems(items: ServiceCatalog[]): void { this._items.set(items); }
  addItem(item: ServiceCatalog): void { this._items.update(items => [...items, item]); }
  updateItem(id: string, updated: ServiceCatalog): void { this._items.update(items => items.map(item => item.id === id ? updated : item)); }
  removeItem(id: string): void { this._items.update(items => items.filter(item => item.id !== id)); }
  setSelectedId(id: string | null): void { this._selectedId.set(id); }
  setStats(stats: ServiceCatalogStats): void { this._stats.set(stats); }
  setLoading(loading: boolean): void { this._isLoading.set(loading); }
  setError(error: string | null): void { this._error.set(error); }
  clearError(): void { this._error.set(null); }
  setFilters(filters: { status?: ServiceCatalogStatus; q?: string }): void { this._filters.set(filters); }
  reset(): void { this._items.set([]); this._selectedId.set(null); this._stats.set(null); this._error.set(null); this._filters.set({}); }
}
