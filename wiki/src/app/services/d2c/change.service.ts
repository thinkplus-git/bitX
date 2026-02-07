import { Injectable, inject } from '@angular/core';
import { Observable, tap, catchError, of, map } from 'rxjs';
import { ChangeApiService } from './change-api.service';
import { ChangeState } from '../../state/d2c/change.state';
import { Change, ChangeStatus, ChangeStats, CreateChangeRequest, UpdateChangeRequest } from '../../models/d2c/change.model';

@Injectable({ providedIn: 'root' })
export class ChangeService {
  private readonly api = inject(ChangeApiService);
  private readonly state = inject(ChangeState);

  readonly items = this.state.items;
  readonly selectedItem = this.state.selectedItem;
  readonly stats = this.state.stats;
  readonly isLoading = this.state.isLoading;
  readonly error = this.state.error;

  loadItems(filters?: { status?: ChangeStatus; q?: string }): Observable<Change[]> {
    this.state.setLoading(true);
    this.state.clearError();
    if (filters) this.state.setFilters(filters);
    return this.api.getAll(filters).pipe(
      tap(items => { this.state.setItems(items); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of([]); })
    );
  }

  getById(id: string): Observable<Change | null> {
    return this.api.getById(id).pipe(tap(item => { if (item) this.state.setSelectedId(item.id); }), catchError(() => of(null)));
  }

  loadStatistics(): Observable<ChangeStats | null> {
    return this.api.getStatistics().pipe(tap(stats => { if (stats) this.state.setStats(stats); }), catchError(() => of(null)));
  }

  create(request: CreateChangeRequest): Observable<Change | null> {
    this.state.setLoading(true);
    return this.api.create(request).pipe(
      tap(item => { this.state.addItem(item); this.state.setSelectedId(item.id); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of(null); })
    );
  }

  update(id: string, request: UpdateChangeRequest): Observable<Change | null> {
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
