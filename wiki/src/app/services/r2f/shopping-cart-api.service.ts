import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { ShoppingCart, ShoppingCartStatus, ShoppingCartStats, CreateShoppingCartRequest, UpdateShoppingCartRequest, AddToCartRequest } from '../../models/r2f/shopping-cart.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class ShoppingCartApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/r2f/shopping-carts`;
  }

  getAll(filters?: { status?: ShoppingCartStatus; userId?: string; q?: string }): Observable<ShoppingCart[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.userId) params = params.set('userId', filters.userId);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<ShoppingCart[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<ShoppingCart> {
    return this.http.get<ShoppingCart>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getCurrentCart(): Observable<ShoppingCart> {
    return this.http.get<ShoppingCart>(`${this.getApiUrl()}/current`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<ShoppingCartStats> {
    return this.http.get<ShoppingCartStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateShoppingCartRequest): Observable<ShoppingCart> {
    return this.http.post<ShoppingCart>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateShoppingCartRequest): Observable<ShoppingCart> {
    return this.http.put<ShoppingCart>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  addItem(id: string, request: AddToCartRequest): Observable<ShoppingCart> {
    return this.http.post<ShoppingCart>(`${this.getApiUrl()}/${id}/items`, request).pipe(catchError(this.handleError));
  }

  removeItem(id: string, catalogEntryId: string): Observable<ShoppingCart> {
    return this.http.delete<ShoppingCart>(`${this.getApiUrl()}/${id}/items/${catalogEntryId}`).pipe(catchError(this.handleError));
  }

  checkout(id: string): Observable<ShoppingCart> {
    return this.http.post<ShoppingCart>(`${this.getApiUrl()}/${id}/checkout`, {}).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('ShoppingCartApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
