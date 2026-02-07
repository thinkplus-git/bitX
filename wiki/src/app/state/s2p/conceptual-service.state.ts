import { Injectable, signal, computed } from '@angular/core';
import { ConceptualService, ConceptualServiceStatus, ConceptualServiceStats } from '../../models/s2p/conceptual-service.model';

/**
 * ConceptualService State Management
 * Workspace-scoped state for Conceptual Services (S2P value stream)
 */
@Injectable({
  providedIn: 'root'
})
export class ConceptualServiceState {
  private readonly _items = signal<ConceptualService[]>([]);
  private readonly _selectedId = signal<string | null>(null);
  private readonly _stats = signal<ConceptualServiceStats | null>(null);
  private readonly _isLoading = signal<boolean>(false);
  private readonly _error = signal<string | null>(null);
  private readonly _filters = signal<{ status?: ConceptualServiceStatus; portfolioId?: string; q?: string }>({});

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
    this._items().filter(i => i.status === ConceptualServiceStatus.ACTIVE)
  );

  readonly itemsByStatus = computed(() => {
    const map = new Map<ConceptualServiceStatus, ConceptualService[]>();
    Object.values(ConceptualServiceStatus).forEach(status => {
      map.set(status, this._items().filter(i => i.status === status));
    });
    return map;
  });

  setItems(items: ConceptualService[]): void { this._items.set(items); }
  addItem(item: ConceptualService): void { this._items.update(items => [...items, item]); }
  updateItem(id: string, updates: Partial<ConceptualService>): void {
    this._items.update(items => items.map(i => i.id === id ? { ...i, ...updates } : i));
  }
  removeItem(id: string): void {
    this._items.update(items => items.filter(i => i.id !== id));
    if (this._selectedId() === id) this._selectedId.set(null);
  }
  setSelectedId(id: string | null): void { this._selectedId.set(id); }
  setStats(stats: ConceptualServiceStats): void { this._stats.set(stats); }
  setFilters(filters: { status?: ConceptualServiceStatus; portfolioId?: string; q?: string }): void { this._filters.set(filters); }
  clearFilters(): void { this._filters.set({}); }
  setLoading(loading: boolean): void { this._isLoading.set(loading); }
  setError(error: string | null): void { this._error.set(error); }
  clearError(): void { this._error.set(null); }
  getById(id: string): ConceptualService | undefined { return this._items().find(i => i.id === id); }

  reset(): void {
    this._items.set([]);
    this._selectedId.set(null);
    this._stats.set(null);
    this._isLoading.set(false);
    this._error.set(null);
    this._filters.set({});
  }
}
