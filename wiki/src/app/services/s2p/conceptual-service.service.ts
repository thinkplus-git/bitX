import { Injectable, inject } from '@angular/core';
import { Observable, tap, catchError, of, map } from 'rxjs';
import { ConceptualServiceApiService } from './conceptual-service-api.service';
import { ConceptualServiceState } from '../../state/s2p/conceptual-service.state';
import { ConceptualService, ConceptualServiceStatus, ConceptualServiceStats, CreateConceptualServiceRequest, UpdateConceptualServiceRequest } from '../../models/s2p/conceptual-service.model';

@Injectable({ providedIn: 'root' })
export class ConceptualServiceService {
  private readonly api = inject(ConceptualServiceApiService);
  private readonly state = inject(ConceptualServiceState);

  readonly items = this.state.items;
  readonly selectedItem = this.state.selectedItem;
  readonly stats = this.state.stats;
  readonly isLoading = this.state.isLoading;
  readonly error = this.state.error;

  loadItems(filters?: { status?: ConceptualServiceStatus; portfolioId?: string; q?: string }): Observable<ConceptualService[]> {
    this.state.setLoading(true);
    this.state.clearError();
    if (filters) this.state.setFilters(filters);

    return this.api.getAll(filters).pipe(
      tap(items => { this.state.setItems(items); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of([]); })
    );
  }

  getById(id: string): Observable<ConceptualService | null> {
    return this.api.getById(id).pipe(
      tap(item => { if (item) this.state.setSelectedId(item.id); }),
      catchError(() => of(null))
    );
  }

  loadStatistics(): Observable<ConceptualServiceStats | null> {
    return this.api.getStatistics().pipe(
      tap(stats => { if (stats) this.state.setStats(stats); }),
      catchError(() => of(null))
    );
  }

  create(request: CreateConceptualServiceRequest): Observable<ConceptualService | null> {
    this.state.setLoading(true);
    this.state.clearError();
    return this.api.create(request).pipe(
      tap(item => { this.state.addItem(item); this.state.setSelectedId(item.id); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of(null); })
    );
  }

  update(id: string, request: UpdateConceptualServiceRequest): Observable<ConceptualService | null> {
    this.state.setLoading(true);
    this.state.clearError();
    return this.api.update(id, request).pipe(
      tap(item => { this.state.updateItem(id, item); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of(null); })
    );
  }

  delete(id: string): Observable<boolean> {
    this.state.setLoading(true);
    this.state.clearError();
    return this.api.delete(id).pipe(
      tap(() => { this.state.removeItem(id); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of(undefined); }),
      map(() => true)
    );
  }

  selectItem(id: string | null): void { this.state.setSelectedId(id); }
  reset(): void { this.state.reset(); }
}
