import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Environment, EnvironmentStatus, EnvironmentType, EnvironmentStats, CreateEnvironmentRequest, UpdateEnvironmentRequest } from '../../models/r2d/environment.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment as env } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class EnvironmentApiService {
  private baseUrl = env.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/r2d/environments`;
  }

  getAll(filters?: { status?: EnvironmentStatus; type?: EnvironmentType; q?: string }): Observable<Environment[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.type) params = params.set('type', filters.type);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<Environment[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<Environment> {
    return this.http.get<Environment>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<EnvironmentStats> {
    return this.http.get<EnvironmentStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateEnvironmentRequest): Observable<Environment> {
    return this.http.post<Environment>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateEnvironmentRequest): Observable<Environment> {
    return this.http.put<Environment>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('EnvironmentApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
