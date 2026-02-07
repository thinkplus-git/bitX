import { Injectable, inject } from '@angular/core';
import { Observable, tap, catchError, of, map } from 'rxjs';
import { TestCaseApiService } from './test-case-api.service';
import { TestCaseState } from '../../state/r2d/test-case.state';
import { TestCase, TestCaseStatus, TestCaseType, TestCasePriority, TestCaseStats, CreateTestCaseRequest, UpdateTestCaseRequest } from '../../models/r2d/test-case.model';

@Injectable({ providedIn: 'root' })
export class TestCaseService {
  private readonly api = inject(TestCaseApiService);
  private readonly state = inject(TestCaseState);

  readonly items = this.state.items;
  readonly selectedItem = this.state.selectedItem;
  readonly stats = this.state.stats;
  readonly isLoading = this.state.isLoading;
  readonly error = this.state.error;

  loadItems(filters?: { status?: TestCaseStatus; type?: TestCaseType; priority?: TestCasePriority; q?: string }): Observable<TestCase[]> {
    this.state.setLoading(true);
    this.state.clearError();
    if (filters) this.state.setFilters(filters);
    return this.api.getAll(filters).pipe(
      tap(items => { this.state.setItems(items); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of([]); })
    );
  }

  getById(id: string): Observable<TestCase | null> {
    return this.api.getById(id).pipe(tap(item => { if (item) this.state.setSelectedId(item.id); }), catchError(() => of(null)));
  }

  loadStatistics(): Observable<TestCaseStats | null> {
    return this.api.getStatistics().pipe(tap(stats => { if (stats) this.state.setStats(stats); }), catchError(() => of(null)));
  }

  create(request: CreateTestCaseRequest): Observable<TestCase | null> {
    this.state.setLoading(true);
    return this.api.create(request).pipe(
      tap(item => { this.state.addItem(item); this.state.setSelectedId(item.id); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of(null); })
    );
  }

  update(id: string, request: UpdateTestCaseRequest): Observable<TestCase | null> {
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
