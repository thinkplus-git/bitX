import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { LogicalService, LogicalServiceStatus, LogicalServiceType, LogicalServiceStats, CreateLogicalServiceRequest, UpdateLogicalServiceRequest } from '../../models/r2d/logical-service.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class LogicalServiceApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/r2d/logical-services`;
  }

  getAll(filters?: { status?: LogicalServiceStatus; type?: LogicalServiceType; q?: string }): Observable<LogicalService[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.type) params = params.set('type', filters.type);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<LogicalService[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<LogicalService> {
    return this.http.get<LogicalService>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<LogicalServiceStats> {
    return this.http.get<LogicalServiceStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateLogicalServiceRequest): Observable<LogicalService> {
    return this.http.post<LogicalService>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateLogicalServiceRequest): Observable<LogicalService> {
    return this.http.put<LogicalService>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('LogicalServiceApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
