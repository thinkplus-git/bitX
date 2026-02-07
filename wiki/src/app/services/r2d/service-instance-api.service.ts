import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { ServiceInstance, ServiceInstanceStatus, HealthStatus, ServiceInstanceStats, CreateServiceInstanceRequest, UpdateServiceInstanceRequest } from '../../models/r2d/service-instance.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class ServiceInstanceApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/r2d/service-instances`;
  }

  getAll(filters?: { status?: ServiceInstanceStatus; healthStatus?: HealthStatus; logicalServiceId?: string; environmentId?: string; q?: string }): Observable<ServiceInstance[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.healthStatus) params = params.set('healthStatus', filters.healthStatus);
    if (filters?.logicalServiceId) params = params.set('logicalServiceId', filters.logicalServiceId);
    if (filters?.environmentId) params = params.set('environmentId', filters.environmentId);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<ServiceInstance[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<ServiceInstance> {
    return this.http.get<ServiceInstance>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<ServiceInstanceStats> {
    return this.http.get<ServiceInstanceStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateServiceInstanceRequest): Observable<ServiceInstance> {
    return this.http.post<ServiceInstance>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateServiceInstanceRequest): Observable<ServiceInstance> {
    return this.http.put<ServiceInstance>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('ServiceInstanceApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
