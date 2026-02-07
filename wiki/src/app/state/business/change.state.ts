import { Injectable, signal, computed } from '@angular/core';
import { Change, ChangeStatus, ChangeType, ChangeStats } from '../../models/business/change.model';

/**
 * Change State Management
 * Workspace-scoped state for Changes (D2C value stream)
 */
@Injectable({
  providedIn: 'root'
})
export class ChangeState {
  // Core state signals
  private readonly _changes = signal<Change[]>([]);
  private readonly _selectedChangeId = signal<string | null>(null);
  private readonly _stats = signal<ChangeStats | null>(null);
  private readonly _isLoading = signal<boolean>(false);
  private readonly _error = signal<string | null>(null);
  private readonly _filters = signal<{
    status?: ChangeStatus;
    type?: ChangeType;
    q?: string;
  }>({});

  // Public readonly signals
  readonly changes = this._changes.asReadonly();
  readonly selectedChangeId = this._selectedChangeId.asReadonly();
  readonly stats = this._stats.asReadonly();
  readonly isLoading = this._isLoading.asReadonly();
  readonly error = this._error.asReadonly();
  readonly filters = this._filters.asReadonly();

  // Computed signals
  readonly selectedChange = computed(() => {
    const id = this._selectedChangeId();
    if (!id) return null;
    return this._changes().find(c => c.id === id) || null;
  });

  readonly changeCount = computed(() => this._changes().length);

  readonly pendingChanges = computed(() =>
    this._changes().filter(c =>
      c.status === ChangeStatus.DRAFT ||
      c.status === ChangeStatus.SUBMITTED ||
      c.status === ChangeStatus.APPROVED
    )
  );

  readonly emergencyChanges = computed(() =>
    this._changes().filter(c => c.type === ChangeType.EMERGENCY)
  );

  readonly changesByStatus = computed(() => {
    const map = new Map<ChangeStatus, Change[]>();
    Object.values(ChangeStatus).forEach(status => {
      map.set(status, this._changes().filter(c => c.status === status));
    });
    return map;
  });

  readonly changesByType = computed(() => {
    const map = new Map<ChangeType, Change[]>();
    Object.values(ChangeType).forEach(type => {
      map.set(type, this._changes().filter(c => c.type === type));
    });
    return map;
  });

  readonly hasChanges = computed(() => this._changes().length > 0);

  readonly hasPendingChanges = computed(() => this.pendingChanges().length > 0);

  readonly hasEmergencyChanges = computed(() => this.emergencyChanges().length > 0);

  // State mutation methods
  setChanges(changes: Change[]): void {
    this._changes.set(changes);
  }

  addChange(change: Change): void {
    this._changes.update(changes => [...changes, change]);
  }

  updateChange(id: string, updates: Partial<Change>): void {
    this._changes.update(changes =>
      changes.map(c => c.id === id ? { ...c, ...updates } : c)
    );
  }

  removeChange(id: string): void {
    this._changes.update(changes => changes.filter(c => c.id !== id));
    if (this._selectedChangeId() === id) {
      this._selectedChangeId.set(null);
    }
  }

  setSelectedChange(id: string | null): void {
    this._selectedChangeId.set(id);
  }

  setStats(stats: ChangeStats): void {
    this._stats.set(stats);
  }

  setFilters(filters: { status?: ChangeStatus; type?: ChangeType; q?: string }): void {
    this._filters.set(filters);
  }

  clearFilters(): void {
    this._filters.set({});
  }

  setLoading(loading: boolean): void {
    this._isLoading.set(loading);
  }

  setError(error: string | null): void {
    this._error.set(error);
  }

  clearError(): void {
    this._error.set(null);
  }

  // Lookup methods
  getChangeById(id: string): Change | undefined {
    return this._changes().find(c => c.id === id);
  }

  // Reset state (called on workspace change)
  reset(): void {
    this._changes.set([]);
    this._selectedChangeId.set(null);
    this._stats.set(null);
    this._isLoading.set(false);
    this._error.set(null);
    this._filters.set({});
  }
}
