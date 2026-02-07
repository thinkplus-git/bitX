import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Deployment, DeploymentStatus, DeploymentType, DeploymentStats, CreateDeploymentRequest, UpdateDeploymentRequest } from '../../models/r2d/deployment.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class DeploymentApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/r2d/deployments`;
  }

  getAll(filters?: { status?: DeploymentStatus; type?: DeploymentType; environmentId?: string; q?: string }): Observable<Deployment[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.type) params = params.set('type', filters.type);
    if (filters?.environmentId) params = params.set('environmentId', filters.environmentId);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<Deployment[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<Deployment> {
    return this.http.get<Deployment>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<DeploymentStats> {
    return this.http.get<DeploymentStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateDeploymentRequest): Observable<Deployment> {
    return this.http.post<Deployment>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateDeploymentRequest): Observable<Deployment> {
    return this.http.put<Deployment>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('DeploymentApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
