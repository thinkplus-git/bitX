import { Component, OnInit, OnDestroy, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Subject, takeUntil } from 'rxjs';
import { DigitalProductService } from '../../../services/business/digital-product.service';
import { DigitalProductState } from '../../../state/business/digital-product.state';
import { WorkspaceState } from '../../../state/workspace.state';
import {
  DigitalProduct,
  DigitalProductStatus,
  CreateDigitalProductRequest
} from '../../../models/business/digital-product.model';
import { BadgeComponent } from '../../badge/badge.component';

@Component({
  selector: 'app-digital-products',
  standalone: true,
  imports: [CommonModule, FormsModule, BadgeComponent],
  template: `
    <div class="entity-container">
      <div class="entity-header">
        <h2>Digital Products</h2>
        <p class="subtitle">R2D Value Stream - Manage digital products and services</p>
      </div>

      @if (!workspaceState.hasCurrentWorkspace()) {
        <div class="no-workspace">
          <p>Please select a workspace to manage digital products.</p>
        </div>
      } @else {
        <!-- Stats -->
        @if (state.stats()) {
          <div class="stats-row">
            <div class="stat-item">
              <span class="stat-value">{{ state.stats()?.total || 0 }}</span>
              <span class="stat-label">Total</span>
            </div>
            <div class="stat-item">
              <span class="stat-value">{{ state.stats()?.byStatus?.['ACTIVE'] || 0 }}</span>
              <span class="stat-label">Active</span>
            </div>
            <div class="stat-item">
              <span class="stat-value">{{ state.stats()?.byStatus?.['IN_DEVELOPMENT'] || 0 }}</span>
              <span class="stat-label">In Development</span>
            </div>
          </div>
        }

        <!-- Actions -->
        <div class="actions-row">
          <button class="btn btn-primary" (click)="showCreateForm = true" [disabled]="showCreateForm">
            + New Product
          </button>
          <div class="filter-group">
            <select [(ngModel)]="statusFilter" (change)="applyFilter()">
              <option value="">All Statuses</option>
              <option *ngFor="let status of statuses" [value]="status">{{ formatStatus(status) }}</option>
            </select>
            <input type="text" [(ngModel)]="searchQuery" (input)="applyFilter()" placeholder="Search products...">
          </div>
        </div>

        <!-- Create Form -->
        @if (showCreateForm) {
          <div class="create-form">
            <h3>Create Digital Product</h3>
            <div class="form-group">
              <label>ID *</label>
              <input type="text" [(ngModel)]="newProduct.id" placeholder="DP-001">
            </div>
            <div class="form-group">
              <label>Name *</label>
              <input type="text" [(ngModel)]="newProduct.name" placeholder="Product name">
            </div>
            <div class="form-group">
              <label>Description</label>
              <textarea [(ngModel)]="newProduct.description" placeholder="Product description"></textarea>
            </div>
            <div class="form-group">
              <label>Version</label>
              <input type="text" [(ngModel)]="newProduct.version" placeholder="1.0.0">
            </div>
            <div class="form-actions">
              <button class="btn btn-primary" (click)="createProduct()" [disabled]="!canCreate()">Create</button>
              <button class="btn btn-secondary" (click)="cancelCreate()">Cancel</button>
            </div>
          </div>
        }

        <!-- List -->
        @if (state.isLoading()) {
          <div class="loading">Loading digital products...</div>
        } @else if (state.error()) {
          <div class="error">{{ state.error() }}</div>
        } @else if (!state.hasProducts()) {
          <div class="empty-state">
            <p>No digital products found. Create your first product to get started.</p>
          </div>
        } @else {
          <div class="entity-list">
            @for (product of state.products(); track product.id) {
              <div class="entity-card" [class.selected]="state.selectedProductId() === product.id" (click)="selectProduct(product)">
                <div class="card-header">
                  <span class="entity-id">{{ product.id }}</span>
                  <app-badge [type]="getStatusBadgeType(product.status)">{{ formatStatus(product.status) }}</app-badge>
                </div>
                <div class="card-body">
                  <h4>{{ product.name }}</h4>
                  @if (product.description) {
                    <p class="description">{{ product.description | slice:0:100 }}{{ product.description.length > 100 ? '...' : '' }}</p>
                  }
                  @if (product.version) {
                    <span class="version">v{{ product.version }}</span>
                  }
                </div>
                <div class="card-footer">
                  <span class="created">Created: {{ product.createdAt | date:'short' }}</span>
                  <div class="card-actions">
                    <button class="btn-icon" title="Edit" (click)="editProduct(product); $event.stopPropagation()">✏️</button>
                    <button class="btn-icon" title="Delete" (click)="deleteProduct(product); $event.stopPropagation()">🗑️</button>
                  </div>
                </div>
              </div>
            }
          </div>
        }
      }
    </div>
  `,
  styleUrls: ['../shared/entity.styles.scss']
})
export class DigitalProductsComponent implements OnInit, OnDestroy {
  readonly service = inject(DigitalProductService);
  readonly state = inject(DigitalProductState);
  readonly workspaceState = inject(WorkspaceState);

  statuses = Object.values(DigitalProductStatus);
  statusFilter = '';
  searchQuery = '';
  showCreateForm = false;
  newProduct: CreateDigitalProductRequest = { id: '', name: '' };

  private destroy$ = new Subject<void>();

  ngOnInit(): void {
    if (this.workspaceState.hasCurrentWorkspace()) {
      this.loadData();
    }
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  loadData(): void {
    this.service.loadProducts().pipe(takeUntil(this.destroy$)).subscribe();
    this.service.loadStatistics().pipe(takeUntil(this.destroy$)).subscribe();
  }

  applyFilter(): void {
    const filters: { status?: DigitalProductStatus; q?: string } = {};
    if (this.statusFilter) {
      filters.status = this.statusFilter as DigitalProductStatus;
    }
    if (this.searchQuery) {
      filters.q = this.searchQuery;
    }
    this.service.applyFilters(filters);
  }

  canCreate(): boolean {
    return !!this.newProduct.id && !!this.newProduct.name;
  }

  createProduct(): void {
    if (!this.canCreate()) return;
    this.service.createProduct(this.newProduct).pipe(takeUntil(this.destroy$)).subscribe({
      next: (product) => {
        if (product) {
          this.cancelCreate();
          this.service.loadStatistics().subscribe();
        }
      }
    });
  }

  cancelCreate(): void {
    this.showCreateForm = false;
    this.newProduct = { id: '', name: '' };
  }

  selectProduct(product: DigitalProduct): void {
    this.service.selectProduct(product.id);
  }

  editProduct(product: DigitalProduct): void {
    // TODO: Implement edit modal
    console.log('Edit product:', product);
  }

  deleteProduct(product: DigitalProduct): void {
    if (confirm(`Delete product "${product.name}"?`)) {
      this.service.deleteProduct(product.id).pipe(takeUntil(this.destroy$)).subscribe({
        next: () => this.service.loadStatistics().subscribe()
      });
    }
  }

  formatStatus(status: DigitalProductStatus | string): string {
    return status.replace(/_/g, ' ');
  }

  getStatusBadgeType(status: DigitalProductStatus): 'success' | 'warning' | 'error' | 'info' | 'default' {
    switch (status) {
      case DigitalProductStatus.ACTIVE: return 'success';
      case DigitalProductStatus.IN_DEVELOPMENT: return 'info';
      case DigitalProductStatus.PLANNED: return 'default';
      case DigitalProductStatus.DEPRECATED: return 'warning';
      case DigitalProductStatus.RETIRED: return 'error';
      default: return 'default';
    }
  }
}
