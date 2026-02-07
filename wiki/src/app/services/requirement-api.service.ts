import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import {
  Requirement,
  RequirementStats,
  RequirementTraceability,
  CreateRequirementRequest,
  UpdateRequirementRequest,
  DependencyRequest,
  ChildRequest,
  TraceRequest,
  RelationshipResponse,
  RequirementType,
  RequirementStatus,
  Priority
} from '../models/requirement.model';
import { WorkspaceState } from '../state/workspace.state';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class RequirementApiService {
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
    return `${this.baseUrl}/workspaces/${workspaceId}/requirements`;
  }

  /**
   * Get all requirements in the current workspace
   */
  getAllRequirements(filters?: {
    type?: RequirementType;
    status?: RequirementStatus;
    priority?: Priority;
  }): Observable<Requirement[]> {
    let params = new HttpParams();
    if (filters?.type) params = params.set('type', filters.type);
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.priority) params = params.set('priority', filters.priority);

    return this.http.get<Requirement[]>(this.getApiUrl(), { params }).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Get a requirement by ID
   */
  getRequirementById(id: string): Observable<Requirement> {
    return this.http.get<Requirement>(`${this.getApiUrl()}/${id}`).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Search requirements
   */
  searchRequirements(query: string): Observable<Requirement[]> {
    return this.http.get<Requirement[]>(`${this.getApiUrl()}/search`, {
      params: { q: query }
    }).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Get requirement statistics
   */
  getStatistics(): Observable<RequirementStats> {
    return this.http.get<RequirementStats>(`${this.getApiUrl()}/stats`).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Create a new requirement
   */
  createRequirement(requirement: CreateRequirementRequest): Observable<Requirement> {
    return this.http.post<Requirement>(this.getApiUrl(), requirement).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Update a requirement
   */
  updateRequirement(id: string, requirement: UpdateRequirementRequest): Observable<Requirement> {
    return this.http.put<Requirement>(`${this.getApiUrl()}/${id}`, requirement).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Delete a requirement
   */
  deleteRequirement(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(
      catchError(this.handleError)
    );
  }

  // Relationship endpoints

  /**
   * Get traceability data for a requirement
   */
  getTraceability(id: string): Observable<RequirementTraceability> {
    return this.http.get<RequirementTraceability>(`${this.getApiUrl()}/${id}/traceability`).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Get dependencies of a requirement
   */
  getDependencies(id: string): Observable<Requirement[]> {
    return this.http.get<Requirement[]>(`${this.getApiUrl()}/${id}/dependencies`).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Add a dependency
   */
  addDependency(id: string, request: DependencyRequest): Observable<RelationshipResponse> {
    return this.http.post<RelationshipResponse>(`${this.getApiUrl()}/${id}/dependencies`, request).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Remove a dependency
   */
  removeDependency(id: string, dependencyId: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}/dependencies/${dependencyId}`).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Get child requirements
   */
  getChildren(id: string): Observable<Requirement[]> {
    return this.http.get<Requirement[]>(`${this.getApiUrl()}/${id}/children`).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Add a child requirement
   */
  addChild(id: string, request: ChildRequest): Observable<RelationshipResponse> {
    return this.http.post<RelationshipResponse>(`${this.getApiUrl()}/${id}/children`, request).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Get traced requirements
   */
  getTraces(id: string): Observable<Requirement[]> {
    return this.http.get<Requirement[]>(`${this.getApiUrl()}/${id}/traces`).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Add a trace
   */
  addTrace(id: string, request: TraceRequest): Observable<RelationshipResponse> {
    return this.http.post<RelationshipResponse>(`${this.getApiUrl()}/${id}/traces`, request).pipe(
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

    console.error('RequirementApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
