import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { UsageRecord, UsageRecordStatus, UsageType, UsageRecordStats, CreateUsageRecordRequest, UpdateUsageRecordRequest } from '../../models/r2f/usage-record.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class UsageRecordApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/r2f/usage-records`;
  }

  getAll(filters?: { status?: UsageRecordStatus; type?: UsageType; subscriptionId?: string; q?: string }): Observable<UsageRecord[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.type) params = params.set('type', filters.type);
    if (filters?.subscriptionId) params = params.set('subscriptionId', filters.subscriptionId);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<UsageRecord[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<UsageRecord> {
    return this.http.get<UsageRecord>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<UsageRecordStats> {
    return this.http.get<UsageRecordStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateUsageRecordRequest): Observable<UsageRecord> {
    return this.http.post<UsageRecord>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateUsageRecordRequest): Observable<UsageRecord> {
    return this.http.put<UsageRecord>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('UsageRecordApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
