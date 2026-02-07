import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Project, ProjectStatus, ProjectStats, CreateProjectRequest, UpdateProjectRequest } from '../../models/s2p/project.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class ProjectApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/s2p/projects`;
  }

  getAll(filters?: { status?: ProjectStatus; initiativeId?: string; q?: string }): Observable<Project[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.initiativeId) params = params.set('initiativeId', filters.initiativeId);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<Project[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<Project> {
    return this.http.get<Project>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<ProjectStats> {
    return this.http.get<ProjectStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateProjectRequest): Observable<Project> {
    return this.http.post<Project>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateProjectRequest): Observable<Project> {
    return this.http.put<Project>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('ProjectApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
