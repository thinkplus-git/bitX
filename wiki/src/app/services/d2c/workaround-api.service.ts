import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Workaround, WorkaroundStatus, WorkaroundStats, CreateWorkaroundRequest, UpdateWorkaroundRequest } from '../../models/d2c/workaround.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class WorkaroundApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/d2c/workarounds`;
  }

  getAll(filters?: { status?: WorkaroundStatus; knownErrorId?: string; q?: string }): Observable<Workaround[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.knownErrorId) params = params.set('knownErrorId', filters.knownErrorId);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<Workaround[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<Workaround> {
    return this.http.get<Workaround>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<WorkaroundStats> {
    return this.http.get<WorkaroundStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateWorkaroundRequest): Observable<Workaround> {
    return this.http.post<Workaround>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateWorkaroundRequest): Observable<Workaround> {
    return this.http.put<Workaround>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('WorkaroundApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
