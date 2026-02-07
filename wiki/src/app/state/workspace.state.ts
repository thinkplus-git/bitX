import { Injectable, signal, computed } from '@angular/core';
import { Workspace } from '../models/workspace.model';

/**
 * Workspace State Management using Angular Signals
 * Provides reactive state management for workspace context across the application.
 */
@Injectable({
  providedIn: 'root'
})
export class WorkspaceState {
  // Core state signals
  private readonly _workspaces = signal<Workspace[]>([]);
  private readonly _currentWorkspaceId = signal<string | null>(null);
  private readonly _isLoading = signal<boolean>(false);
  private readonly _error = signal<string | null>(null);

  // Public readonly signals
  readonly workspaces = this._workspaces.asReadonly();
  readonly currentWorkspaceId = this._currentWorkspaceId.asReadonly();
  readonly isLoading = this._isLoading.asReadonly();
  readonly error = this._error.asReadonly();

  // Computed signals
  readonly currentWorkspace = computed(() => {
    const id = this._currentWorkspaceId();
    if (!id) return null;
    return this._workspaces().find(w => w.id === id) || null;
  });

  readonly activeWorkspaces = computed(() => {
    return this._workspaces().filter(w => w.status === 'ACTIVE');
  });

  readonly hasWorkspaces = computed(() => {
    return this._workspaces().length > 0;
  });

  readonly hasCurrentWorkspace = computed(() => {
    return this._currentWorkspaceId() !== null;
  });

  // State mutation methods
  setWorkspaces(workspaces: Workspace[]): void {
    this._workspaces.set(workspaces);
    // Auto-select first workspace if none selected
    if (!this._currentWorkspaceId() && workspaces.length > 0) {
      this._currentWorkspaceId.set(workspaces[0].id);
    }
  }

  addWorkspace(workspace: Workspace): void {
    this._workspaces.update(workspaces => [...workspaces, workspace]);
  }

  updateWorkspace(id: string, updates: Partial<Workspace>): void {
    this._workspaces.update(workspaces =>
      workspaces.map(w => w.id === id ? { ...w, ...updates } : w)
    );
  }

  removeWorkspace(id: string): void {
    this._workspaces.update(workspaces => workspaces.filter(w => w.id !== id));
    // Clear current workspace if it was removed
    if (this._currentWorkspaceId() === id) {
      const remaining = this._workspaces();
      this._currentWorkspaceId.set(remaining.length > 0 ? remaining[0].id : null);
    }
  }

  setCurrentWorkspace(id: string | null): void {
    this._currentWorkspaceId.set(id);
    // Persist to localStorage for session persistence
    if (id) {
      localStorage.setItem('bitx-current-workspace', id);
    } else {
      localStorage.removeItem('bitx-current-workspace');
    }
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

  // Initialize from localStorage
  initFromStorage(): string | null {
    const savedId = localStorage.getItem('bitx-current-workspace');
    if (savedId) {
      this._currentWorkspaceId.set(savedId);
    }
    return savedId;
  }

  // Reset state
  reset(): void {
    this._workspaces.set([]);
    this._currentWorkspaceId.set(null);
    this._isLoading.set(false);
    this._error.set(null);
    localStorage.removeItem('bitx-current-workspace');
  }
}
