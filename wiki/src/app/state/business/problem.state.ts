import { Injectable, signal, computed } from '@angular/core';
import { Problem, ProblemStatus, ProblemStats } from '../../models/business/problem.model';

/**
 * Problem State Management
 * Workspace-scoped state for Problems (D2C value stream)
 */
@Injectable({
  providedIn: 'root'
})
export class ProblemState {
  // Core state signals
  private readonly _problems = signal<Problem[]>([]);
  private readonly _selectedProblemId = signal<string | null>(null);
  private readonly _stats = signal<ProblemStats | null>(null);
  private readonly _isLoading = signal<boolean>(false);
  private readonly _error = signal<string | null>(null);
  private readonly _filters = signal<{
    status?: ProblemStatus;
    q?: string;
  }>({});

  // Public readonly signals
  readonly problems = this._problems.asReadonly();
  readonly selectedProblemId = this._selectedProblemId.asReadonly();
  readonly stats = this._stats.asReadonly();
  readonly isLoading = this._isLoading.asReadonly();
  readonly error = this._error.asReadonly();
  readonly filters = this._filters.asReadonly();

  // Computed signals
  readonly selectedProblem = computed(() => {
    const id = this._selectedProblemId();
    if (!id) return null;
    return this._problems().find(p => p.id === id) || null;
  });

  readonly problemCount = computed(() => this._problems().length);

  readonly openProblems = computed(() =>
    this._problems().filter(p =>
      p.status === ProblemStatus.NEW ||
      p.status === ProblemStatus.INVESTIGATING ||
      p.status === ProblemStatus.ROOT_CAUSE_IDENTIFIED
    )
  );

  readonly problemsByStatus = computed(() => {
    const map = new Map<ProblemStatus, Problem[]>();
    Object.values(ProblemStatus).forEach(status => {
      map.set(status, this._problems().filter(p => p.status === status));
    });
    return map;
  });

  readonly hasProblems = computed(() => this._problems().length > 0);

  readonly hasOpenProblems = computed(() => this.openProblems().length > 0);

  // State mutation methods
  setProblems(problems: Problem[]): void {
    this._problems.set(problems);
  }

  addProblem(problem: Problem): void {
    this._problems.update(problems => [...problems, problem]);
  }

  updateProblem(id: string, updates: Partial<Problem>): void {
    this._problems.update(problems =>
      problems.map(p => p.id === id ? { ...p, ...updates } : p)
    );
  }

  removeProblem(id: string): void {
    this._problems.update(problems => problems.filter(p => p.id !== id));
    if (this._selectedProblemId() === id) {
      this._selectedProblemId.set(null);
    }
  }

  setSelectedProblem(id: string | null): void {
    this._selectedProblemId.set(id);
  }

  setStats(stats: ProblemStats): void {
    this._stats.set(stats);
  }

  setFilters(filters: { status?: ProblemStatus; q?: string }): void {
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
  getProblemById(id: string): Problem | undefined {
    return this._problems().find(p => p.id === id);
  }

  // Reset state (called on workspace change)
  reset(): void {
    this._problems.set([]);
    this._selectedProblemId.set(null);
    this._stats.set(null);
    this._isLoading.set(false);
    this._error.set(null);
    this._filters.set({});
  }
}
