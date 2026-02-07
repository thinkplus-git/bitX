import { Injectable, computed, signal } from '@angular/core';
import { TestExecution, TestExecutionStatus, TestExecutionStats } from '../../models/r2d/test-execution.model';

@Injectable({ providedIn: 'root' })
export class TestExecutionState {
  private readonly _items = signal<TestExecution[]>([]);
  private readonly _selectedId = signal<string | null>(null);
  private readonly _stats = signal<TestExecutionStats | null>(null);
  private readonly _isLoading = signal(false);
  private readonly _error = signal<string | null>(null);
  private readonly _filters = signal<{ status?: TestExecutionStatus; testCaseId?: string; buildId?: string; q?: string }>({});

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

  readonly passedExecutions = computed(() => this._items().filter(item => item.status === 'PASSED'));
  readonly failedExecutions = computed(() => this._items().filter(item => item.status === 'FAILED'));
  readonly itemCount = computed(() => this._items().length);

  setItems(items: TestExecution[]): void { this._items.set(items); }
  addItem(item: TestExecution): void { this._items.update(items => [...items, item]); }
  updateItem(id: string, updated: TestExecution): void { this._items.update(items => items.map(item => item.id === id ? updated : item)); }
  removeItem(id: string): void { this._items.update(items => items.filter(item => item.id !== id)); }
  setSelectedId(id: string | null): void { this._selectedId.set(id); }
  setStats(stats: TestExecutionStats): void { this._stats.set(stats); }
  setLoading(loading: boolean): void { this._isLoading.set(loading); }
  setError(error: string | null): void { this._error.set(error); }
  clearError(): void { this._error.set(null); }
  setFilters(filters: { status?: TestExecutionStatus; testCaseId?: string; buildId?: string; q?: string }): void { this._filters.set(filters); }
  reset(): void { this._items.set([]); this._selectedId.set(null); this._stats.set(null); this._error.set(null); this._filters.set({}); }
}
