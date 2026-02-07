import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Change, ChangeStatus, ChangeStats, CreateChangeRequest, UpdateChangeRequest } from '../../models/d2c/change.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class ChangeApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/d2c/changes`;
  }

  getAll(filters?: { status?: ChangeStatus; q?: string }): Observable<Change[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<Change[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<Change> {
    return this.http.get<Change>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<ChangeStats> {
    return this.http.get<ChangeStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateChangeRequest): Observable<Change> {
    return this.http.post<Change>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateChangeRequest): Observable<Change> {
    return this.http.put<Change>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('ChangeApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
