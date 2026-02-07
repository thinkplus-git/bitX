import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { BusinessCase, BusinessCaseStatus, BusinessCaseStats, CreateBusinessCaseRequest, UpdateBusinessCaseRequest } from '../../models/s2p/business-case.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class BusinessCaseApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/s2p/business-cases`;
  }

  getAll(filters?: { status?: BusinessCaseStatus; proposalId?: string; q?: string }): Observable<BusinessCase[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.proposalId) params = params.set('proposalId', filters.proposalId);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<BusinessCase[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<BusinessCase> {
    return this.http.get<BusinessCase>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<BusinessCaseStats> {
    return this.http.get<BusinessCaseStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateBusinessCaseRequest): Observable<BusinessCase> {
    return this.http.post<BusinessCase>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateBusinessCaseRequest): Observable<BusinessCase> {
    return this.http.put<BusinessCase>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('BusinessCaseApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
