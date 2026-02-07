import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { ServiceRelease, ServiceReleaseStatus, ServiceReleaseStats, CreateServiceReleaseRequest, UpdateServiceReleaseRequest } from '../../models/r2d/service-release.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class ServiceReleaseApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/r2d/service-releases`;
  }

  getAll(filters?: { status?: ServiceReleaseStatus; logicalServiceId?: string; q?: string }): Observable<ServiceRelease[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.logicalServiceId) params = params.set('logicalServiceId', filters.logicalServiceId);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<ServiceRelease[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<ServiceRelease> {
    return this.http.get<ServiceRelease>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<ServiceReleaseStats> {
    return this.http.get<ServiceReleaseStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateServiceReleaseRequest): Observable<ServiceRelease> {
    return this.http.post<ServiceRelease>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateServiceReleaseRequest): Observable<ServiceRelease> {
    return this.http.put<ServiceRelease>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('ServiceReleaseApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
