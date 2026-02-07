import { Injectable, signal, computed } from '@angular/core';
import { Stakeholder, StakeholderType, StakeholderStats } from '../../models/s2p/stakeholder.model';

/**
 * Stakeholder State Management
 * Workspace-scoped state for Stakeholders (S2P value stream)
 */
@Injectable({
  providedIn: 'root'
})
export class StakeholderState {
  private readonly _items = signal<Stakeholder[]>([]);
  private readonly _selectedId = signal<string | null>(null);
  private readonly _stats = signal<StakeholderStats | null>(null);
  private readonly _isLoading = signal<boolean>(false);
  private readonly _error = signal<string | null>(null);
  private readonly _filters = signal<{ stakeholderType?: StakeholderType; isActive?: boolean; q?: string }>({});

  readonly items = this._items.asReadonly();
  readonly selectedId = this._selectedId.asReadonly();
  readonly stats = this._stats.asReadonly();
  readonly isLoading = this._isLoading.asReadonly();
  readonly error = this._error.asReadonly();
  readonly filters = this._filters.asReadonly();

  readonly selectedItem = computed(() => {
    const id = this._selectedId();
    return id ? this._items().find(i => i.id === id) || null : null;
  });

  readonly itemCount = computed(() => this._items().length);

  readonly activeItems = computed(() =>
    this._items().filter(i => i.isActive === true)
  );

  readonly itemsByType = computed(() => {
    const map = new Map<StakeholderType, Stakeholder[]>();
    Object.values(StakeholderType).forEach(type => {
      map.set(type, this._items().filter(i => i.stakeholderType === type));
    });
    return map;
  });

  setItems(items: Stakeholder[]): void { this._items.set(items); }
  addItem(item: Stakeholder): void { this._items.update(items => [...items, item]); }
  updateItem(id: string, updates: Partial<Stakeholder>): void {
    this._items.update(items => items.map(i => i.id === id ? { ...i, ...updates } : i));
  }
  removeItem(id: string): void {
    this._items.update(items => items.filter(i => i.id !== id));
    if (this._selectedId() === id) this._selectedId.set(null);
  }
  setSelectedId(id: string | null): void { this._selectedId.set(id); }
  setStats(stats: StakeholderStats): void { this._stats.set(stats); }
  setFilters(filters: { stakeholderType?: StakeholderType; isActive?: boolean; q?: string }): void { this._filters.set(filters); }
  clearFilters(): void { this._filters.set({}); }
  setLoading(loading: boolean): void { this._isLoading.set(loading); }
  setError(error: string | null): void { this._error.set(error); }
  clearError(): void { this._error.set(null); }
  getById(id: string): Stakeholder | undefined { return this._items().find(i => i.id === id); }

  reset(): void {
    this._items.set([]);
    this._selectedId.set(null);
    this._stats.set(null);
    this._isLoading.set(false);
    this._error.set(null);
    this._filters.set({});
  }
}
