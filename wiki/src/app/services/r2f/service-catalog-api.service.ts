import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { ServiceCatalog, ServiceCatalogStatus, ServiceCatalogStats, CreateServiceCatalogRequest, UpdateServiceCatalogRequest } from '../../models/r2f/service-catalog.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class ServiceCatalogApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/r2f/service-catalogs`;
  }

  getAll(filters?: { status?: ServiceCatalogStatus; q?: string }): Observable<ServiceCatalog[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<ServiceCatalog[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<ServiceCatalog> {
    return this.http.get<ServiceCatalog>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<ServiceCatalogStats> {
    return this.http.get<ServiceCatalogStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateServiceCatalogRequest): Observable<ServiceCatalog> {
    return this.http.post<ServiceCatalog>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateServiceCatalogRequest): Observable<ServiceCatalog> {
    return this.http.put<ServiceCatalog>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('ServiceCatalogApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
