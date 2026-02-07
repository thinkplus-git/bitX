import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import {
  Problem,
  ProblemStats,
  ProblemStatus,
  CreateProblemRequest,
  UpdateProblemRequest
} from '../../models/business/problem.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

/**
 * Problem API Service
 * Workspace-scoped CRUD operations for Problems
 */
@Injectable({
  providedIn: 'root'
})
export class ProblemApiService {
  private baseUrl = environment.apiUrl;

  constructor(
    private http: HttpClient,
    private workspaceState: WorkspaceState
  ) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) {
      throw new Error('No workspace selected');
    }
    return `${this.baseUrl}/workspaces/${workspaceId}/problems`;
  }

  getAllProblems(filters?: {
    status?: ProblemStatus;
    q?: string;
  }): Observable<Problem[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.q) params = params.set('q', filters.q);

    return this.http.get<Problem[]>(this.getApiUrl(), { params }).pipe(
      catchError(this.handleError)
    );
  }

  getProblemById(id: string): Observable<Problem> {
    return this.http.get<Problem>(`${this.getApiUrl()}/${id}`).pipe(
      catchError(this.handleError)
    );
  }

  getStatistics(): Observable<ProblemStats> {
    return this.http.get<ProblemStats>(`${this.getApiUrl()}/stats`).pipe(
      catchError(this.handleError)
    );
  }

  createProblem(problem: CreateProblemRequest): Observable<Problem> {
    return this.http.post<Problem>(this.getApiUrl(), problem).pipe(
      catchError(this.handleError)
    );
  }

  updateProblem(id: string, problem: UpdateProblemRequest): Observable<Problem> {
    return this.http.put<Problem>(`${this.getApiUrl()}/${id}`, problem).pipe(
      catchError(this.handleError)
    );
  }

  deleteProblem(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(
      catchError(this.handleError)
    );
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    let errorMessage = 'An error occurred';

    if (error.error instanceof ErrorEvent) {
      errorMessage = error.error.message;
    } else if (error.error?.error) {
      errorMessage = error.error.error;
    } else {
      errorMessage = `Error Code: ${error.status}\nMessage: ${error.message}`;
    }

    console.error('ProblemApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
