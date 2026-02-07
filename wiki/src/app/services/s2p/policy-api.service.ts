import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Policy, PolicyStatus, PolicyStats, CreatePolicyRequest, UpdatePolicyRequest } from '../../models/s2p/policy.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class PolicyApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/s2p/policies`;
  }

  getAll(filters?: { status?: PolicyStatus; policyType?: string; q?: string }): Observable<Policy[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.policyType) params = params.set('policyType', filters.policyType);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<Policy[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<Policy> {
    return this.http.get<Policy>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<PolicyStats> {
    return this.http.get<PolicyStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreatePolicyRequest): Observable<Policy> {
    return this.http.post<Policy>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdatePolicyRequest): Observable<Policy> {
    return this.http.put<Policy>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('PolicyApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
