import { Injectable, inject } from '@angular/core';
import { Observable, tap, catchError, of, map } from 'rxjs';
import { DigitalProductApiService } from './digital-product-api.service';
import { DigitalProductState } from '../../state/business/digital-product.state';
import {
  DigitalProduct,
  DigitalProductStatus,
  DigitalProductStats,
  CreateDigitalProductRequest,
  UpdateDigitalProductRequest
} from '../../models/business/digital-product.model';

/**
 * Digital Product Facade Service
 * Orchestrates API calls and state updates for Digital Products
 */
@Injectable({
  providedIn: 'root'
})
export class DigitalProductService {
  private readonly api = inject(DigitalProductApiService);
  private readonly state = inject(DigitalProductState);

  /**
   * Load all digital products with optional filters
   */
  loadProducts(filters?: { status?: DigitalProductStatus; q?: string }): Observable<DigitalProduct[]> {
    this.state.setLoading(true);
    this.state.clearError();

    if (filters) {
      this.state.setFilters(filters);
    }

    return this.api.getAllDigitalProducts(filters).pipe(
      tap(products => {
        this.state.setProducts(products);
        this.state.setLoading(false);
      }),
      catchError(error => {
        this.state.setError(error.message);
        this.state.setLoading(false);
        return of([]);
      })
    );
  }

  /**
   * Get product by ID
   */
  getProductById(id: string): Observable<DigitalProduct | null> {
    return this.api.getDigitalProductById(id).pipe(
      tap(product => {
        if (product) {
          this.state.setSelectedProduct(product.id);
        }
      }),
      catchError(() => of(null))
    );
  }

  /**
   * Load statistics
   */
  loadStatistics(): Observable<DigitalProductStats | null> {
    return this.api.getStatistics().pipe(
      tap(stats => {
        if (stats) {
          this.state.setStats(stats);
        }
      }),
      catchError(() => of(null))
    );
  }

  /**
   * Create a new digital product
   */
  createProduct(request: CreateDigitalProductRequest): Observable<DigitalProduct | null> {
    this.state.setLoading(true);
    this.state.clearError();

    return this.api.createDigitalProduct(request).pipe(
      tap(product => {
        this.state.addProduct(product);
        this.state.setSelectedProduct(product.id);
        this.state.setLoading(false);
      }),
      catchError(error => {
        this.state.setError(error.message);
        this.state.setLoading(false);
        return of(null);
      })
    );
  }

  /**
   * Update an existing digital product
   */
  updateProduct(id: string, request: UpdateDigitalProductRequest): Observable<DigitalProduct | null> {
    this.state.setLoading(true);
    this.state.clearError();

    return this.api.updateDigitalProduct(id, request).pipe(
      tap(product => {
        this.state.updateProduct(id, product);
        this.state.setLoading(false);
      }),
      catchError(error => {
        this.state.setError(error.message);
        this.state.setLoading(false);
        return of(null);
      })
    );
  }

  /**
   * Delete a digital product
   */
  deleteProduct(id: string): Observable<boolean> {
    this.state.setLoading(true);
    this.state.clearError();

    return this.api.deleteDigitalProduct(id).pipe(
      tap(() => {
        this.state.removeProduct(id);
        this.state.setLoading(false);
      }),
      catchError(error => {
        this.state.setError(error.message);
        this.state.setLoading(false);
        return of(undefined);
      }),
      map(() => true)
    );
  }

  /**
   * Select a product
   */
  selectProduct(id: string | null): void {
    this.state.setSelectedProduct(id);
  }

  /**
   * Apply filters
   */
  applyFilters(filters: { status?: DigitalProductStatus; q?: string }): void {
    this.state.setFilters(filters);
    this.loadProducts(filters).subscribe();
  }

  /**
   * Clear filters
   */
  clearFilters(): void {
    this.state.clearFilters();
    this.loadProducts().subscribe();
  }

  /**
   * Reset state (called on workspace change)
   */
  reset(): void {
    this.state.reset();
  }
}
