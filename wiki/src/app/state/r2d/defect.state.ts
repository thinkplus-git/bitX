import { Injectable, computed, signal } from '@angular/core';
import { Defect, DefectStatus, DefectSeverity, DefectPriority, DefectStats } from '../../models/r2d/defect.model';

@Injectable({ providedIn: 'root' })
export class DefectState {
  private readonly _items = signal<Defect[]>([]);
  private readonly _selectedId = signal<string | null>(null);
  private readonly _stats = signal<DefectStats | null>(null);
  private readonly _isLoading = signal(false);
  private readonly _error = signal<string | null>(null);
  private readonly _filters = signal<{ status?: DefectStatus; severity?: DefectSeverity; priority?: DefectPriority; q?: string }>({});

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

  readonly openDefects = computed(() => this._items().filter(item => ['NEW', 'CONFIRMED', 'IN_PROGRESS'].includes(item.status)));
  readonly criticalDefects = computed(() => this._items().filter(item => item.severity === 'CRITICAL' || item.severity === 'BLOCKER'));
  readonly itemCount = computed(() => this._items().length);

  setItems(items: Defect[]): void { this._items.set(items); }
  addItem(item: Defect): void { this._items.update(items => [...items, item]); }
  updateItem(id: string, updated: Defect): void { this._items.update(items => items.map(item => item.id === id ? updated : item)); }
  removeItem(id: string): void { this._items.update(items => items.filter(item => item.id !== id)); }
  setSelectedId(id: string | null): void { this._selectedId.set(id); }
  setStats(stats: DefectStats): void { this._stats.set(stats); }
  setLoading(loading: boolean): void { this._isLoading.set(loading); }
  setError(error: string | null): void { this._error.set(error); }
  clearError(): void { this._error.set(null); }
  setFilters(filters: { status?: DefectStatus; severity?: DefectSeverity; priority?: DefectPriority; q?: string }): void { this._filters.set(filters); }
  reset(): void { this._items.set([]); this._selectedId.set(null); this._stats.set(null); this._error.set(null); this._filters.set({}); }
}
