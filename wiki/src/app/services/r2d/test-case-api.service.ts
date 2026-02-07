import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { TestCase, TestCaseStatus, TestCaseType, TestCasePriority, TestCaseStats, CreateTestCaseRequest, UpdateTestCaseRequest } from '../../models/r2d/test-case.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class TestCaseApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/r2d/test-cases`;
  }

  getAll(filters?: { status?: TestCaseStatus; type?: TestCaseType; priority?: TestCasePriority; q?: string }): Observable<TestCase[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.type) params = params.set('type', filters.type);
    if (filters?.priority) params = params.set('priority', filters.priority);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<TestCase[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<TestCase> {
    return this.http.get<TestCase>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<TestCaseStats> {
    return this.http.get<TestCaseStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateTestCaseRequest): Observable<TestCase> {
    return this.http.post<TestCase>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateTestCaseRequest): Observable<TestCase> {
    return this.http.put<TestCase>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('TestCaseApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
