import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { CatalogEntry, CatalogEntryStatus, CatalogEntryType, CatalogEntryStats, CreateCatalogEntryRequest, UpdateCatalogEntryRequest } from '../../models/r2f/catalog-entry.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class CatalogEntryApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/r2f/catalog-entries`;
  }

  getAll(filters?: { status?: CatalogEntryStatus; type?: CatalogEntryType; catalogId?: string; q?: string }): Observable<CatalogEntry[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.type) params = params.set('type', filters.type);
    if (filters?.catalogId) params = params.set('catalogId', filters.catalogId);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<CatalogEntry[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<CatalogEntry> {
    return this.http.get<CatalogEntry>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<CatalogEntryStats> {
    return this.http.get<CatalogEntryStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateCatalogEntryRequest): Observable<CatalogEntry> {
    return this.http.post<CatalogEntry>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateCatalogEntryRequest): Observable<CatalogEntry> {
    return this.http.put<CatalogEntry>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('CatalogEntryApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
