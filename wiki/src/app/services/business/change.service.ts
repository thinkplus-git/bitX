import { Injectable, inject } from '@angular/core';
import { Observable, tap, catchError, of, map } from 'rxjs';
import { ChangeApiService } from './change-api.service';
import { ChangeState } from '../../state/business/change.state';
import {
  Change,
  ChangeStatus,
  ChangeType,
  ChangeStats,
  CreateChangeRequest,
  UpdateChangeRequest
} from '../../models/business/change.model';

/**
 * Change Facade Service
 * Orchestrates API calls and state updates for Changes
 */
@Injectable({
  providedIn: 'root'
})
export class ChangeService {
  private readonly api = inject(ChangeApiService);
  private readonly state = inject(ChangeState);

  /**
   * Load all changes with optional filters
   */
  loadChanges(filters?: { status?: ChangeStatus; type?: ChangeType; q?: string }): Observable<Change[]> {
    this.state.setLoading(true);
    this.state.clearError();

    if (filters) {
      this.state.setFilters(filters);
    }

    return this.api.getAllChanges(filters).pipe(
      tap(changes => {
        this.state.setChanges(changes);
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
   * Get change by ID
   */
  getChangeById(id: string): Observable<Change | null> {
    return this.api.getChangeById(id).pipe(
      tap(change => {
        if (change) {
          this.state.setSelectedChange(change.id);
        }
      }),
      catchError(() => of(null))
    );
  }

  /**
   * Load statistics
   */
  loadStatistics(): Observable<ChangeStats | null> {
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
   * Create a new change
   */
  createChange(request: CreateChangeRequest): Observable<Change | null> {
    this.state.setLoading(true);
    this.state.clearError();

    return this.api.createChange(request).pipe(
      tap(change => {
        this.state.addChange(change);
        this.state.setSelectedChange(change.id);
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
   * Update an existing change
   */
  updateChange(id: string, request: UpdateChangeRequest): Observable<Change | null> {
    this.state.setLoading(true);
    this.state.clearError();

    return this.api.updateChange(id, request).pipe(
      tap(change => {
        this.state.updateChange(id, change);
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
   * Delete a change
   */
  deleteChange(id: string): Observable<boolean> {
    this.state.setLoading(true);
    this.state.clearError();

    return this.api.deleteChange(id).pipe(
      tap(() => {
        this.state.removeChange(id);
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
   * Select a change
   */
  selectChange(id: string | null): void {
    this.state.setSelectedChange(id);
  }

  /**
   * Apply filters
   */
  applyFilters(filters: { status?: ChangeStatus; type?: ChangeType; q?: string }): void {
    this.state.setFilters(filters);
    this.loadChanges(filters).subscribe();
  }

  /**
   * Clear filters
   */
  clearFilters(): void {
    this.state.clearFilters();
    this.loadChanges().subscribe();
  }

  /**
   * Reset state (called on workspace change)
   */
  reset(): void {
    this.state.reset();
  }
}
