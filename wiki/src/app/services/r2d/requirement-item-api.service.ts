import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { RequirementItem, RequirementItemStatus, RequirementItemStats, CreateRequirementItemRequest, UpdateRequirementItemRequest } from '../../models/r2d/requirement-item.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class RequirementItemApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/r2d/requirement-items`;
  }

  getAll(filters?: { status?: RequirementItemStatus; requirementId?: string; q?: string }): Observable<RequirementItem[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.requirementId) params = params.set('requirementId', filters.requirementId);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<RequirementItem[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<RequirementItem> {
    return this.http.get<RequirementItem>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<RequirementItemStats> {
    return this.http.get<RequirementItemStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateRequirementItemRequest): Observable<RequirementItem> {
    return this.http.post<RequirementItem>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateRequirementItemRequest): Observable<RequirementItem> {
    return this.http.put<RequirementItem>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('RequirementItemApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
