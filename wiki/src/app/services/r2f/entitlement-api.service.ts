import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Entitlement, EntitlementStatus, EntitlementType, EntitlementStats, CreateEntitlementRequest, UpdateEntitlementRequest } from '../../models/r2f/entitlement.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class EntitlementApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/r2f/entitlements`;
  }

  getAll(filters?: { status?: EntitlementStatus; type?: EntitlementType; subscriptionId?: string; q?: string }): Observable<Entitlement[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.type) params = params.set('type', filters.type);
    if (filters?.subscriptionId) params = params.set('subscriptionId', filters.subscriptionId);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<Entitlement[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<Entitlement> {
    return this.http.get<Entitlement>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<EntitlementStats> {
    return this.http.get<EntitlementStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateEntitlementRequest): Observable<Entitlement> {
    return this.http.post<Entitlement>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateEntitlementRequest): Observable<Entitlement> {
    return this.http.put<Entitlement>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('EntitlementApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
