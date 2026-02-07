import { Injectable, inject } from '@angular/core';
import { Observable, tap, catchError, of, map } from 'rxjs';
import { ConfigurationItemApiService } from './configuration-item-api.service';
import { ConfigurationItemState } from '../../state/d2c/configuration-item.state';
import { ConfigurationItem, ConfigurationItemStatus, ConfigurationItemStats, CreateConfigurationItemRequest, UpdateConfigurationItemRequest } from '../../models/d2c/configuration-item.model';

@Injectable({ providedIn: 'root' })
export class ConfigurationItemService {
  private readonly api = inject(ConfigurationItemApiService);
  private readonly state = inject(ConfigurationItemState);

  readonly items = this.state.items;
  readonly selectedItem = this.state.selectedItem;
  readonly stats = this.state.stats;
  readonly isLoading = this.state.isLoading;
  readonly error = this.state.error;

  loadItems(filters?: { status?: ConfigurationItemStatus; type?: string; q?: string }): Observable<ConfigurationItem[]> {
    this.state.setLoading(true);
    this.state.clearError();
    if (filters) this.state.setFilters(filters);
    return this.api.getAll(filters).pipe(
      tap(items => { this.state.setItems(items); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of([]); })
    );
  }

  getById(id: string): Observable<ConfigurationItem | null> {
    return this.api.getById(id).pipe(tap(item => { if (item) this.state.setSelectedId(item.id); }), catchError(() => of(null)));
  }

  loadStatistics(): Observable<ConfigurationItemStats | null> {
    return this.api.getStatistics().pipe(tap(stats => { if (stats) this.state.setStats(stats); }), catchError(() => of(null)));
  }

  create(request: CreateConfigurationItemRequest): Observable<ConfigurationItem | null> {
    this.state.setLoading(true);
    return this.api.create(request).pipe(
      tap(item => { this.state.addItem(item); this.state.setSelectedId(item.id); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of(null); })
    );
  }

  update(id: string, request: UpdateConfigurationItemRequest): Observable<ConfigurationItem | null> {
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
