import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { ServicePortfolio, ServicePortfolioStatus, ServicePortfolioStats, CreateServicePortfolioRequest, UpdateServicePortfolioRequest } from '../../models/s2p/service-portfolio.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class ServicePortfolioApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/s2p/portfolios`;
  }

  getAll(filters?: { status?: ServicePortfolioStatus; category?: string; q?: string }): Observable<ServicePortfolio[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.category) params = params.set('category', filters.category);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<ServicePortfolio[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<ServicePortfolio> {
    return this.http.get<ServicePortfolio>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<ServicePortfolioStats> {
    return this.http.get<ServicePortfolioStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateServicePortfolioRequest): Observable<ServicePortfolio> {
    return this.http.post<ServicePortfolio>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateServicePortfolioRequest): Observable<ServicePortfolio> {
    return this.http.put<ServicePortfolio>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('ServicePortfolioApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
