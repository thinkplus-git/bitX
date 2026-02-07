import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import {
  Incident,
  IncidentStats,
  IncidentSeverity,
  IncidentStatus,
  CreateIncidentRequest,
  UpdateIncidentRequest
} from '../../models/business/incident.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

/**
 * Incident API Service
 * Workspace-scoped CRUD operations for Incidents
 */
@Injectable({
  providedIn: 'root'
})
export class IncidentApiService {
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
    return `${this.baseUrl}/workspaces/${workspaceId}/incidents`;
  }

  getAllIncidents(filters?: {
    status?: IncidentStatus;
    severity?: IncidentSeverity;
    q?: string;
  }): Observable<Incident[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.severity) params = params.set('severity', filters.severity);
    if (filters?.q) params = params.set('q', filters.q);

    return this.http.get<Incident[]>(this.getApiUrl(), { params }).pipe(
      catchError(this.handleError)
    );
  }

  getIncidentById(id: string): Observable<Incident> {
    return this.http.get<Incident>(`${this.getApiUrl()}/${id}`).pipe(
      catchError(this.handleError)
    );
  }

  getStatistics(): Observable<IncidentStats> {
    return this.http.get<IncidentStats>(`${this.getApiUrl()}/stats`).pipe(
      catchError(this.handleError)
    );
  }

  createIncident(incident: CreateIncidentRequest): Observable<Incident> {
    return this.http.post<Incident>(this.getApiUrl(), incident).pipe(
      catchError(this.handleError)
    );
  }

  updateIncident(id: string, incident: UpdateIncidentRequest): Observable<Incident> {
    return this.http.put<Incident>(`${this.getApiUrl()}/${id}`, incident).pipe(
      catchError(this.handleError)
    );
  }

  deleteIncident(id: string): Observable<void> {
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

    console.error('IncidentApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
