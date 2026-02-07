import { Injectable, computed, signal } from '@angular/core';
import { Deployment, DeploymentStatus, DeploymentType, DeploymentStats } from '../../models/r2d/deployment.model';

@Injectable({ providedIn: 'root' })
export class DeploymentState {
  private readonly _items = signal<Deployment[]>([]);
  private readonly _selectedId = signal<string | null>(null);
  private readonly _stats = signal<DeploymentStats | null>(null);
  private readonly _isLoading = signal(false);
  private readonly _error = signal<string | null>(null);
  private readonly _filters = signal<{ status?: DeploymentStatus; type?: DeploymentType; environmentId?: string; q?: string }>({});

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

  readonly successfulDeployments = computed(() => this._items().filter(item => item.status === 'SUCCESS'));
  readonly inProgressDeployments = computed(() => this._items().filter(item => item.status === 'IN_PROGRESS'));
  readonly itemCount = computed(() => this._items().length);

  setItems(items: Deployment[]): void { this._items.set(items); }
  addItem(item: Deployment): void { this._items.update(items => [...items, item]); }
  updateItem(id: string, updated: Deployment): void { this._items.update(items => items.map(item => item.id === id ? updated : item)); }
  removeItem(id: string): void { this._items.update(items => items.filter(item => item.id !== id)); }
  setSelectedId(id: string | null): void { this._selectedId.set(id); }
  setStats(stats: DeploymentStats): void { this._stats.set(stats); }
  setLoading(loading: boolean): void { this._isLoading.set(loading); }
  setError(error: string | null): void { this._error.set(error); }
  clearError(): void { this._error.set(null); }
  setFilters(filters: { status?: DeploymentStatus; type?: DeploymentType; environmentId?: string; q?: string }): void { this._filters.set(filters); }
  reset(): void { this._items.set([]); this._selectedId.set(null); this._stats.set(null); this._error.set(null); this._filters.set({}); }
}
