import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { ChangeTask, ChangeTaskStatus, ChangeTaskStats, CreateChangeTaskRequest, UpdateChangeTaskRequest } from '../../models/d2c/change-task.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class ChangeTaskApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/d2c/change-tasks`;
  }

  getAll(filters?: { status?: ChangeTaskStatus; changeId?: string; q?: string }): Observable<ChangeTask[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.changeId) params = params.set('changeId', filters.changeId);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<ChangeTask[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<ChangeTask> {
    return this.http.get<ChangeTask>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<ChangeTaskStats> {
    return this.http.get<ChangeTaskStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateChangeTaskRequest): Observable<ChangeTask> {
    return this.http.post<ChangeTask>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateChangeTaskRequest): Observable<ChangeTask> {
    return this.http.put<ChangeTask>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('ChangeTaskApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
