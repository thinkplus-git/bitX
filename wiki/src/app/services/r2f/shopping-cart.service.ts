import { Injectable, inject } from '@angular/core';
import { Observable, tap, catchError, of, map } from 'rxjs';
import { ShoppingCartApiService } from './shopping-cart-api.service';
import { ShoppingCartState } from '../../state/r2f/shopping-cart.state';
import { ShoppingCart, ShoppingCartStatus, ShoppingCartStats, CreateShoppingCartRequest, UpdateShoppingCartRequest, AddToCartRequest } from '../../models/r2f/shopping-cart.model';

@Injectable({ providedIn: 'root' })
export class ShoppingCartService {
  private readonly api = inject(ShoppingCartApiService);
  private readonly state = inject(ShoppingCartState);

  readonly items = this.state.items;
  readonly selectedItem = this.state.selectedItem;
  readonly currentCart = this.state.currentCart;
  readonly stats = this.state.stats;
  readonly isLoading = this.state.isLoading;
  readonly error = this.state.error;
  readonly cartItemCount = this.state.cartItemCount;

  loadItems(filters?: { status?: ShoppingCartStatus; userId?: string; q?: string }): Observable<ShoppingCart[]> {
    this.state.setLoading(true);
    this.state.clearError();
    if (filters) this.state.setFilters(filters);
    return this.api.getAll(filters).pipe(
      tap(items => { this.state.setItems(items); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of([]); })
    );
  }

  getById(id: string): Observable<ShoppingCart | null> {
    return this.api.getById(id).pipe(tap(item => { if (item) this.state.setSelectedId(item.id); }), catchError(() => of(null)));
  }

  loadCurrentCart(): Observable<ShoppingCart | null> {
    this.state.setLoading(true);
    return this.api.getCurrentCart().pipe(
      tap(cart => { this.state.setCurrentCart(cart); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of(null); })
    );
  }

  loadStatistics(): Observable<ShoppingCartStats | null> {
    return this.api.getStatistics().pipe(tap(stats => { if (stats) this.state.setStats(stats); }), catchError(() => of(null)));
  }

  create(request: CreateShoppingCartRequest): Observable<ShoppingCart | null> {
    this.state.setLoading(true);
    return this.api.create(request).pipe(
      tap(item => { this.state.addItem(item); this.state.setCurrentCart(item); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of(null); })
    );
  }

  update(id: string, request: UpdateShoppingCartRequest): Observable<ShoppingCart | null> {
    this.state.setLoading(true);
    return this.api.update(id, request).pipe(
      tap(item => { this.state.updateItem(id, item); this.state.setCurrentCart(item); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of(null); })
    );
  }

  addToCart(id: string, request: AddToCartRequest): Observable<ShoppingCart | null> {
    this.state.setLoading(true);
    return this.api.addItem(id, request).pipe(
      tap(item => { this.state.updateItem(id, item); this.state.setCurrentCart(item); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of(null); })
    );
  }

  removeFromCart(id: string, catalogEntryId: string): Observable<ShoppingCart | null> {
    this.state.setLoading(true);
    return this.api.removeItem(id, catalogEntryId).pipe(
      tap(item => { this.state.updateItem(id, item); this.state.setCurrentCart(item); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of(null); })
    );
  }

  checkout(id: string): Observable<ShoppingCart | null> {
    this.state.setLoading(true);
    return this.api.checkout(id).pipe(
      tap(item => { this.state.updateItem(id, item); this.state.setCurrentCart(null); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of(null); })
    );
  }

  delete(id: string): Observable<boolean> {
    this.state.setLoading(true);
    return this.api.delete(id).pipe(
      tap(() => { this.state.removeItem(id); this.state.setLoading(false); }),
      catchError(error => { this.state.setError(error.message); this.state.setLoading(false); return of(undefined); }),
      map(() => true)
    );
  }

  selectItem(id: string | null): void { this.state.setSelectedId(id); }
  reset(): void { this.state.reset(); }
}
