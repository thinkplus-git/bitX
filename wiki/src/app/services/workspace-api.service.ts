import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError, tap } from 'rxjs/operators';
import {
  Workspace,
  WorkspaceStats,
  CreateWorkspaceRequest,
  UpdateWorkspaceRequest
} from '../models/workspace.model';
import { WorkspaceState } from '../state/workspace.state';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class WorkspaceApiService {
  private apiUrl = `${environment.apiUrl}/workspaces`;

  constructor(
    private http: HttpClient,
    private workspaceState: WorkspaceState
  ) {}

  /**
   * Get all workspaces
   */
  getAllWorkspaces(activeOnly: boolean = false): Observable<Workspace[]> {
    this.workspaceState.setLoading(true);
    let params = new HttpParams();
    if (activeOnly) {
      params = params.set('activeOnly', 'true');
    }
    return this.http.get<Workspace[]>(this.apiUrl, { params }).pipe(
      tap(workspaces => {
        this.workspaceState.setWorkspaces(workspaces);
        this.workspaceState.setLoading(false);
      }),
      catchError(error => {
        this.workspaceState.setLoading(false);
        return this.handleError(error);
      })
    );
  }

  /**
   * Get a workspace by ID
   */
  getWorkspaceById(id: string): Observable<Workspace> {
    return this.http.get<Workspace>(`${this.apiUrl}/${id}`).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Search workspaces
   */
  searchWorkspaces(query: string): Observable<Workspace[]> {
    return this.http.get<Workspace[]>(`${this.apiUrl}/search`, {
      params: { q: query }
    }).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Get workspace statistics
   */
  getStatistics(): Observable<WorkspaceStats> {
    return this.http.get<WorkspaceStats>(`${this.apiUrl}/stats`).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Create a new workspace
   */
  createWorkspace(workspace: CreateWorkspaceRequest): Observable<Workspace> {
    return this.http.post<Workspace>(this.apiUrl, workspace).pipe(
      tap(created => {
        this.workspaceState.addWorkspace(created);
      }),
      catchError(this.handleError)
    );
  }

  /**
   * Update a workspace
   */
  updateWorkspace(id: string, workspace: UpdateWorkspaceRequest): Observable<Workspace> {
    return this.http.put<Workspace>(`${this.apiUrl}/${id}`, workspace).pipe(
      tap(updated => {
        this.workspaceState.updateWorkspace(id, updated);
      }),
      catchError(this.handleError)
    );
  }

  /**
   * Archive a workspace
   */
  archiveWorkspace(id: string): Observable<Workspace> {
    return this.http.post<Workspace>(`${this.apiUrl}/${id}/archive`, {}).pipe(
      tap(archived => {
        this.workspaceState.updateWorkspace(id, archived);
      }),
      catchError(this.handleError)
    );
  }

  /**
   * Activate a workspace
   */
  activateWorkspace(id: string): Observable<Workspace> {
    return this.http.post<Workspace>(`${this.apiUrl}/${id}/activate`, {}).pipe(
      tap(activated => {
        this.workspaceState.updateWorkspace(id, activated);
      }),
      catchError(this.handleError)
    );
  }

  /**
   * Delete a workspace
   */
  deleteWorkspace(id: string): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`).pipe(
      tap(() => {
        this.workspaceState.removeWorkspace(id);
      }),
      catchError(this.handleError)
    );
  }

  /**
   * Initialize workspaces and restore session
   */
  initialize(): Observable<Workspace[]> {
    // Restore saved workspace from localStorage
    this.workspaceState.initFromStorage();

    return this.getAllWorkspaces(true);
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

    console.error('WorkspaceApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
