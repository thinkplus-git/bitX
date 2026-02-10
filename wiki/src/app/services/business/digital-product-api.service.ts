import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import {
  DigitalProduct,
  DigitalProductStats,
  DigitalProductStatus,
  CreateDigitalProductRequest,
  UpdateDigitalProductRequest
} from '../../models/business/digital-product.model';
import {
  ProductHealth,
  Dashboard,
  ValueStreamArtifacts
} from '../../models/product-health.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

/**
 * Digital Product API Service
 * Workspace-scoped CRUD operations for Digital Products
 */
@Injectable({
  providedIn: 'root'
})
export class DigitalProductApiService {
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
    return `${this.baseUrl}/workspaces/${workspaceId}/digital-products`;
  }

  getAllDigitalProducts(filters?: {
    status?: DigitalProductStatus;
    q?: string;
  }): Observable<DigitalProduct[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.q) params = params.set('q', filters.q);

    return this.http.get<DigitalProduct[]>(this.getApiUrl(), { params }).pipe(
      catchError(this.handleError)
    );
  }

  getDigitalProductById(id: string): Observable<DigitalProduct> {
    return this.http.get<DigitalProduct>(`${this.getApiUrl()}/${id}`).pipe(
      catchError(this.handleError)
    );
  }

  getStatistics(): Observable<DigitalProductStats> {
    return this.http.get<DigitalProductStats>(`${this.getApiUrl()}/stats`).pipe(
      catchError(this.handleError)
    );
  }

  createDigitalProduct(product: CreateDigitalProductRequest): Observable<DigitalProduct> {
    return this.http.post<DigitalProduct>(this.getApiUrl(), product).pipe(
      catchError(this.handleError)
    );
  }

  updateDigitalProduct(id: string, product: UpdateDigitalProductRequest): Observable<DigitalProduct> {
    return this.http.put<DigitalProduct>(`${this.getApiUrl()}/${id}`, product).pipe(
      catchError(this.handleError)
    );
  }

  deleteDigitalProduct(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(
      catchError(this.handleError)
    );
  }

  getProductHealth(id: string): Observable<ProductHealth> {
    return this.http.get<ProductHealth>(`${this.getApiUrl()}/${id}/health`).pipe(
      catchError(this.handleError)
    );
  }

  getAllProductsHealth(): Observable<ProductHealth[]> {
    return this.http.get<ProductHealth[]>(`${this.getApiUrl()}/health`).pipe(
      catchError(this.handleError)
    );
  }

  getArtifacts(productId: string, valueStream: string): Observable<ValueStreamArtifacts> {
    return this.http.get<ValueStreamArtifacts>(`${this.getApiUrl()}/${productId}/artifacts/${valueStream}`).pipe(
      catchError(this.handleError)
    );
  }

  getDashboard(): Observable<Dashboard> {
    return this.http.get<Dashboard>(`${this.getApiUrl()}/dashboard`).pipe(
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

    console.error('DigitalProductApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
