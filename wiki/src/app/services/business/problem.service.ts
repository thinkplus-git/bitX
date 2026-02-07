import { Injectable, inject } from '@angular/core';
import { Observable, tap, catchError, of, map } from 'rxjs';
import { ProblemApiService } from './problem-api.service';
import { ProblemState } from '../../state/business/problem.state';
import {
  Problem,
  ProblemStatus,
  ProblemStats,
  CreateProblemRequest,
  UpdateProblemRequest
} from '../../models/business/problem.model';

/**
 * Problem Facade Service
 * Orchestrates API calls and state updates for Problems
 */
@Injectable({
  providedIn: 'root'
})
export class ProblemService {
  private readonly api = inject(ProblemApiService);
  private readonly state = inject(ProblemState);

  /**
   * Load all problems with optional filters
   */
  loadProblems(filters?: { status?: ProblemStatus; q?: string }): Observable<Problem[]> {
    this.state.setLoading(true);
    this.state.clearError();

    if (filters) {
      this.state.setFilters(filters);
    }

    return this.api.getAllProblems(filters).pipe(
      tap(problems => {
        this.state.setProblems(problems);
        this.state.setLoading(false);
      }),
      catchError(error => {
        this.state.setError(error.message);
        this.state.setLoading(false);
        return of([]);
      })
    );
  }

  /**
   * Get problem by ID
   */
  getProblemById(id: string): Observable<Problem | null> {
    return this.api.getProblemById(id).pipe(
      tap(problem => {
        if (problem) {
          this.state.setSelectedProblem(problem.id);
        }
      }),
      catchError(() => of(null))
    );
  }

  /**
   * Load statistics
   */
  loadStatistics(): Observable<ProblemStats | null> {
    return this.api.getStatistics().pipe(
      tap(stats => {
        if (stats) {
          this.state.setStats(stats);
        }
      }),
      catchError(() => of(null))
    );
  }

  /**
   * Create a new problem
   */
  createProblem(request: CreateProblemRequest): Observable<Problem | null> {
    this.state.setLoading(true);
    this.state.clearError();

    return this.api.createProblem(request).pipe(
      tap(problem => {
        this.state.addProblem(problem);
        this.state.setSelectedProblem(problem.id);
        this.state.setLoading(false);
      }),
      catchError(error => {
        this.state.setError(error.message);
        this.state.setLoading(false);
        return of(null);
      })
    );
  }

  /**
   * Update an existing problem
   */
  updateProblem(id: string, request: UpdateProblemRequest): Observable<Problem | null> {
    this.state.setLoading(true);
    this.state.clearError();

    return this.api.updateProblem(id, request).pipe(
      tap(problem => {
        this.state.updateProblem(id, problem);
        this.state.setLoading(false);
      }),
      catchError(error => {
        this.state.setError(error.message);
        this.state.setLoading(false);
        return of(null);
      })
    );
  }

  /**
   * Delete a problem
   */
  deleteProblem(id: string): Observable<boolean> {
    this.state.setLoading(true);
    this.state.clearError();

    return this.api.deleteProblem(id).pipe(
      tap(() => {
        this.state.removeProblem(id);
        this.state.setLoading(false);
      }),
      catchError(error => {
        this.state.setError(error.message);
        this.state.setLoading(false);
        return of(undefined);
      }),
      map(() => true)
    );
  }

  /**
   * Select a problem
   */
  selectProblem(id: string | null): void {
    this.state.setSelectedProblem(id);
  }

  /**
   * Apply filters
   */
  applyFilters(filters: { status?: ProblemStatus; q?: string }): void {
    this.state.setFilters(filters);
    this.loadProblems(filters).subscribe();
  }

  /**
   * Clear filters
   */
  clearFilters(): void {
    this.state.clearFilters();
    this.loadProblems().subscribe();
  }

  /**
   * Reset state (called on workspace change)
   */
  reset(): void {
    this.state.reset();
  }
}
