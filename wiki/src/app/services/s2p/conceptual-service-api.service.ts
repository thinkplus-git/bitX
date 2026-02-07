import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { ConceptualService, ConceptualServiceStatus, ConceptualServiceStats, CreateConceptualServiceRequest, UpdateConceptualServiceRequest } from '../../models/s2p/conceptual-service.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class ConceptualServiceApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/s2p/conceptual-services`;
  }

  getAll(filters?: { status?: ConceptualServiceStatus; portfolioId?: string; q?: string }): Observable<ConceptualService[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.portfolioId) params = params.set('portfolioId', filters.portfolioId);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<ConceptualService[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<ConceptualService> {
    return this.http.get<ConceptualService>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<ConceptualServiceStats> {
    return this.http.get<ConceptualServiceStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateConceptualServiceRequest): Observable<ConceptualService> {
    return this.http.post<ConceptualService>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateConceptualServiceRequest): Observable<ConceptualService> {
    return this.http.put<ConceptualService>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('ConceptualServiceApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
