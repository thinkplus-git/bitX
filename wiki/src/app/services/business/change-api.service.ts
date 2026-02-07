import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import {
  Change,
  ChangeStats,
  ChangeType,
  ChangeStatus,
  CreateChangeRequest,
  UpdateChangeRequest
} from '../../models/business/change.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

/**
 * Change API Service
 * Workspace-scoped CRUD operations for Changes
 */
@Injectable({
  providedIn: 'root'
})
export class ChangeApiService {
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
    return `${this.baseUrl}/workspaces/${workspaceId}/changes`;
  }

  getAllChanges(filters?: {
    status?: ChangeStatus;
    type?: ChangeType;
    q?: string;
  }): Observable<Change[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.type) params = params.set('type', filters.type);
    if (filters?.q) params = params.set('q', filters.q);

    return this.http.get<Change[]>(this.getApiUrl(), { params }).pipe(
      catchError(this.handleError)
    );
  }

  getChangeById(id: string): Observable<Change> {
    return this.http.get<Change>(`${this.getApiUrl()}/${id}`).pipe(
      catchError(this.handleError)
    );
  }

  getStatistics(): Observable<ChangeStats> {
    return this.http.get<ChangeStats>(`${this.getApiUrl()}/stats`).pipe(
      catchError(this.handleError)
    );
  }

  createChange(change: CreateChangeRequest): Observable<Change> {
    return this.http.post<Change>(this.getApiUrl(), change).pipe(
      catchError(this.handleError)
    );
  }

  updateChange(id: string, change: UpdateChangeRequest): Observable<Change> {
    return this.http.put<Change>(`${this.getApiUrl()}/${id}`, change).pipe(
      catchError(this.handleError)
    );
  }

  deleteChange(id: string): Observable<void> {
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

    console.error('ChangeApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
