import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { TestExecution, TestExecutionStatus, TestExecutionStats, CreateTestExecutionRequest, UpdateTestExecutionRequest } from '../../models/r2d/test-execution.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class TestExecutionApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/r2d/test-executions`;
  }

  getAll(filters?: { status?: TestExecutionStatus; testCaseId?: string; buildId?: string; q?: string }): Observable<TestExecution[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.testCaseId) params = params.set('testCaseId', filters.testCaseId);
    if (filters?.buildId) params = params.set('buildId', filters.buildId);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<TestExecution[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<TestExecution> {
    return this.http.get<TestExecution>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<TestExecutionStats> {
    return this.http.get<TestExecutionStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateTestExecutionRequest): Observable<TestExecution> {
    return this.http.post<TestExecution>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateTestExecutionRequest): Observable<TestExecution> {
    return this.http.put<TestExecution>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('TestExecutionApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
