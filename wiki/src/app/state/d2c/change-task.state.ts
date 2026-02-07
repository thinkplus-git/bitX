import { Injectable, signal, computed } from '@angular/core';
import { ChangeTask, ChangeTaskStatus, ChangeTaskStats } from '../../models/d2c/change-task.model';

@Injectable({ providedIn: 'root' })
export class ChangeTaskState {
  private readonly _items = signal<ChangeTask[]>([]);
  private readonly _selectedId = signal<string | null>(null);
  private readonly _stats = signal<ChangeTaskStats | null>(null);
  private readonly _isLoading = signal<boolean>(false);
  private readonly _error = signal<string | null>(null);
  private readonly _filters = signal<{ status?: ChangeTaskStatus; changeId?: string; q?: string }>({});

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

  setItems(items: ChangeTask[]): void { this._items.set(items); }
  addItem(item: ChangeTask): void { this._items.update(items => [...items, item]); }
  updateItem(id: string, updates: Partial<ChangeTask>): void {
    this._items.update(items => items.map(i => i.id === id ? { ...i, ...updates } : i));
  }
  removeItem(id: string): void {
    this._items.update(items => items.filter(i => i.id !== id));
    if (this._selectedId() === id) this._selectedId.set(null);
  }
  setSelectedId(id: string | null): void { this._selectedId.set(id); }
  setStats(stats: ChangeTaskStats): void { this._stats.set(stats); }
  setFilters(filters: { status?: ChangeTaskStatus; changeId?: string; q?: string }): void { this._filters.set(filters); }
  clearFilters(): void { this._filters.set({}); }
  setLoading(loading: boolean): void { this._isLoading.set(loading); }
  setError(error: string | null): void { this._error.set(error); }
  clearError(): void { this._error.set(null); }
  getById(id: string): ChangeTask | undefined { return this._items().find(i => i.id === id); }

  reset(): void {
    this._items.set([]);
    this._selectedId.set(null);
    this._stats.set(null);
    this._isLoading.set(false);
    this._error.set(null);
    this._filters.set({});
  }
}
