import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { ConfigurationItem, ConfigurationItemStatus, ConfigurationItemStats, CreateConfigurationItemRequest, UpdateConfigurationItemRequest } from '../../models/d2c/configuration-item.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class ConfigurationItemApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/d2c/configuration-items`;
  }

  getAll(filters?: { status?: ConfigurationItemStatus; ciType?: string; q?: string }): Observable<ConfigurationItem[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.ciType) params = params.set('ciType', filters.ciType);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<ConfigurationItem[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<ConfigurationItem> {
    return this.http.get<ConfigurationItem>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<ConfigurationItemStats> {
    return this.http.get<ConfigurationItemStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateConfigurationItemRequest): Observable<ConfigurationItem> {
    return this.http.post<ConfigurationItem>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateConfigurationItemRequest): Observable<ConfigurationItem> {
    return this.http.put<ConfigurationItem>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('ConfigurationItemApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
