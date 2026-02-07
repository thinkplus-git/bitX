import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Stakeholder, StakeholderType, StakeholderStats, CreateStakeholderRequest, UpdateStakeholderRequest } from '../../models/s2p/stakeholder.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class StakeholderApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/s2p/stakeholders`;
  }

  getAll(filters?: { stakeholderType?: StakeholderType; isActive?: boolean; q?: string }): Observable<Stakeholder[]> {
    let params = new HttpParams();
    if (filters?.stakeholderType) params = params.set('stakeholderType', filters.stakeholderType);
    if (filters?.isActive !== undefined) params = params.set('isActive', filters.isActive.toString());
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<Stakeholder[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<Stakeholder> {
    return this.http.get<Stakeholder>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<StakeholderStats> {
    return this.http.get<StakeholderStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateStakeholderRequest): Observable<Stakeholder> {
    return this.http.post<Stakeholder>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateStakeholderRequest): Observable<Stakeholder> {
    return this.http.put<Stakeholder>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('StakeholderApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
