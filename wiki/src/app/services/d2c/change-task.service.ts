import { Injectable, inject } from '@angular/core';
import { Observable, tap, catchError, of, map } from 'rxjs';
import { ChangeTaskApiService } from './change-task-api.service';
import { ChangeTaskState } from '../../state/d2c/change-task.state';
import { ChangeTask, ChangeTaskStatus, ChangeTaskStats, CreateChangeTaskRequest, UpdateChangeTaskRequest } from '../../models/d2c/change-task.model';

@Injectable({ providedIn: 'root' })
export class ChangeTaskService {
  private readonly api = inject(ChangeTaskApiService);
  private readonly state = inject(ChangeTaskState);

  readonly items = this.state.items;
  readonly selectedItem = this.state.selectedItem;
  readonly stats = this.state.stats;
  readonly isLoading = this.state.isLoading;
  readonly error = this.state.error;

  loadItems(filters?: { status?: ChangeTaskStatus; changeId?: string; q?: string }): Observable<ChangeTask[]> {
    this.state.setLoading(true);
    this.state.clearError();
    if (filters) this.state.setFilters(filters);
    return this.api.getAll(filters).pipe(
      tap(items => { this.state.setItems(items); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of([]); })
    );
  }

  getById(id: string): Observable<ChangeTask | null> {
    return this.api.getById(id).pipe(tap(item => { if (item) this.state.setSelectedId(item.id); }), catchError(() => of(null)));
  }

  loadStatistics(): Observable<ChangeTaskStats | null> {
    return this.api.getStatistics().pipe(tap(stats => { if (stats) this.state.setStats(stats); }), catchError(() => of(null)));
  }

  create(request: CreateChangeTaskRequest): Observable<ChangeTask | null> {
    this.state.setLoading(true);
    return this.api.create(request).pipe(
      tap(item => { this.state.addItem(item); this.state.setSelectedId(item.id); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of(null); })
    );
  }

  update(id: string, request: UpdateChangeTaskRequest): Observable<ChangeTask | null> {
    this.state.setLoading(true);
    return this.api.update(id, request).pipe(
      tap(item => { this.state.updateItem(id, item); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of(null); })
    );
  }

  delete(id: string): Observable<boolean> {
    this.state.setLoading(true);
    return this.api.delete(id).pipe(
      tap(() => { this.state.removeItem(id); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of(undefined); }),
      map(() => true)
    );
  }

  selectItem(id: string | null): void { this.state.setSelectedId(id); }
  reset(): void { this.state.reset(); }
}
