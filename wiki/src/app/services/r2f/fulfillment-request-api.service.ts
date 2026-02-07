import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { FulfillmentRequest, FulfillmentRequestStatus, FulfillmentPriority, FulfillmentRequestStats, CreateFulfillmentRequestRequest, UpdateFulfillmentRequestRequest } from '../../models/r2f/fulfillment-request.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class FulfillmentRequestApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/r2f/fulfillment-requests`;
  }

  getAll(filters?: { status?: FulfillmentRequestStatus; priority?: FulfillmentPriority; q?: string }): Observable<FulfillmentRequest[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.priority) params = params.set('priority', filters.priority);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<FulfillmentRequest[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<FulfillmentRequest> {
    return this.http.get<FulfillmentRequest>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<FulfillmentRequestStats> {
    return this.http.get<FulfillmentRequestStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateFulfillmentRequestRequest): Observable<FulfillmentRequest> {
    return this.http.post<FulfillmentRequest>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateFulfillmentRequestRequest): Observable<FulfillmentRequest> {
    return this.http.put<FulfillmentRequest>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('FulfillmentRequestApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
