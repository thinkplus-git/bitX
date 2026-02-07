import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { Subscription, SubscriptionStatus, BillingCycle, SubscriptionStats, CreateSubscriptionRequest, UpdateSubscriptionRequest } from '../../models/r2f/subscription.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class SubscriptionApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/r2f/subscriptions`;
  }

  getAll(filters?: { status?: SubscriptionStatus; billingCycle?: BillingCycle; offerId?: string; q?: string }): Observable<Subscription[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.billingCycle) params = params.set('billingCycle', filters.billingCycle);
    if (filters?.offerId) params = params.set('offerId', filters.offerId);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<Subscription[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<Subscription> {
    return this.http.get<Subscription>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<SubscriptionStats> {
    return this.http.get<SubscriptionStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateSubscriptionRequest): Observable<Subscription> {
    return this.http.post<Subscription>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateSubscriptionRequest): Observable<Subscription> {
    return this.http.put<Subscription>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('SubscriptionApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
