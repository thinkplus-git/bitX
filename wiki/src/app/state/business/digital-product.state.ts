import { Injectable, signal, computed } from '@angular/core';
import { DigitalProduct, DigitalProductStatus, DigitalProductStats } from '../../models/business/digital-product.model';

/**
 * Digital Product State Management
 * Workspace-scoped state for Digital Products (R2D value stream)
 */
@Injectable({
  providedIn: 'root'
})
export class DigitalProductState {
  // Core state signals
  private readonly _products = signal<DigitalProduct[]>([]);
  private readonly _selectedProductId = signal<string | null>(null);
  private readonly _stats = signal<DigitalProductStats | null>(null);
  private readonly _isLoading = signal<boolean>(false);
  private readonly _error = signal<string | null>(null);
  private readonly _filters = signal<{
    status?: DigitalProductStatus;
    q?: string;
  }>({});

  // Public readonly signals
  readonly products = this._products.asReadonly();
  readonly selectedProductId = this._selectedProductId.asReadonly();
  readonly stats = this._stats.asReadonly();
  readonly isLoading = this._isLoading.asReadonly();
  readonly error = this._error.asReadonly();
  readonly filters = this._filters.asReadonly();

  // Computed signals
  readonly selectedProduct = computed(() => {
    const id = this._selectedProductId();
    if (!id) return null;
    return this._products().find(p => p.id === id) || null;
  });

  readonly productCount = computed(() => this._products().length);

  readonly activeProducts = computed(() =>
    this._products().filter(p => p.status === DigitalProductStatus.ACTIVE)
  );

  readonly productsByStatus = computed(() => {
    const map = new Map<DigitalProductStatus, DigitalProduct[]>();
    Object.values(DigitalProductStatus).forEach(status => {
      map.set(status, this._products().filter(p => p.status === status));
    });
    return map;
  });

  readonly hasProducts = computed(() => this._products().length > 0);

  // State mutation methods
  setProducts(products: DigitalProduct[]): void {
    this._products.set(products);
  }

  addProduct(product: DigitalProduct): void {
    this._products.update(products => [...products, product]);
  }

  updateProduct(id: string, updates: Partial<DigitalProduct>): void {
    this._products.update(products =>
      products.map(p => p.id === id ? { ...p, ...updates } : p)
    );
  }

  removeProduct(id: string): void {
    this._products.update(products => products.filter(p => p.id !== id));
    if (this._selectedProductId() === id) {
      this._selectedProductId.set(null);
    }
  }

  setSelectedProduct(id: string | null): void {
    this._selectedProductId.set(id);
  }

  setStats(stats: DigitalProductStats): void {
    this._stats.set(stats);
  }

  setFilters(filters: { status?: DigitalProductStatus; q?: string }): void {
    this._filters.set(filters);
  }

  clearFilters(): void {
    this._filters.set({});
  }

  setLoading(loading: boolean): void {
    this._isLoading.set(loading);
  }

  setError(error: string | null): void {
    this._error.set(error);
  }

  clearError(): void {
    this._error.set(null);
  }

  // Lookup methods
  getProductById(id: string): DigitalProduct | undefined {
    return this._products().find(p => p.id === id);
  }

  // Reset state (called on workspace change)
  reset(): void {
    this._products.set([]);
    this._selectedProductId.set(null);
    this._stats.set(null);
    this._isLoading.set(false);
    this._error.set(null);
    this._filters.set({});
  }
}
