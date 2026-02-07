import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { DigitalProduct, DigitalProductStatus, DigitalProductType, DigitalProductStats, CreateDigitalProductRequest, UpdateDigitalProductRequest } from '../../models/r2d/digital-product.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class DigitalProductApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/r2d/digital-products`;
  }

  getAll(filters?: { status?: DigitalProductStatus; type?: DigitalProductType; q?: string }): Observable<DigitalProduct[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.type) params = params.set('type', filters.type);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<DigitalProduct[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<DigitalProduct> {
    return this.http.get<DigitalProduct>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<DigitalProductStats> {
    return this.http.get<DigitalProductStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateDigitalProductRequest): Observable<DigitalProduct> {
    return this.http.post<DigitalProduct>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateDigitalProductRequest): Observable<DigitalProduct> {
    return this.http.put<DigitalProduct>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('DigitalProductApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
