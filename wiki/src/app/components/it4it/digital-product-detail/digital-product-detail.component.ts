import { Component, Input, Output, EventEmitter, OnInit, OnDestroy, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { Subject, takeUntil, forkJoin } from 'rxjs';
import { DigitalProductApiService } from '../../../services/business/digital-product-api.service';
import { WorkspaceState } from '../../../state/workspace.state';
import { DigitalProduct } from '../../../models/business/digital-product.model';
import { ProductHealth, S2PArtifacts, R2DArtifacts, R2FArtifacts, D2CArtifacts } from '../../../models/product-health.model';
import { BadgeComponent } from '../../badge/badge.component';
import { S2pTabComponent } from './tabs/s2p-tab.component';
import { R2dTabComponent } from './tabs/r2d-tab.component';
import { R2fTabComponent } from './tabs/r2f-tab.component';
import { D2cTabComponent } from './tabs/d2c-tab.component';

type TabType = 's2p' | 'r2d' | 'r2f' | 'd2c';

@Component({
  selector: 'app-digital-product-detail',
  standalone: true,
  imports: [
    CommonModule,
    BadgeComponent,
    S2pTabComponent,
    R2dTabComponent,
    R2fTabComponent,
    D2cTabComponent
  ],
  template: `
    <div class="product-detail">
      <!-- Header -->
      <div class="detail-header">
        <button class="back-btn" (click)="goBack()">
          <svg width="20" height="20" viewBox="0 0 24 24" fill="currentColor">
            <path d="M20 11H7.83l5.59-5.59L12 4l-8 8 8 8 1.41-1.41L7.83 13H20v-2z"/>
          </svg>
          Back
        </button>

        @if (isLoading) {
          <div class="loading-header">Loading product...</div>
        } @else if (product) {
          <div class="product-info">
            <h1>{{ product.name }}</h1>
            <div class="product-meta">
              <span class="product-id">{{ product.id }}</span>
              @if (product.version) {
                <span class="version">v{{ product.version }}</span>
              }
              <app-badge [type]="getStatusBadgeType(product.status)">{{ formatStatus(product.status) }}</app-badge>
            </div>
          </div>
          <button class="edit-btn" (click)="editProduct()">Edit</button>
        }
      </div>

      @if (error) {
        <div class="error-message">{{ error }}</div>
      }

      @if (!isLoading && product && health) {
        <!-- Health Summary Bar -->
        <div class="health-summary">
          <div class="health-score" [class]="health.healthStatus.toLowerCase()">
            <span class="score-value">{{ health.overallScore }}%</span>
            <span class="score-label">Health</span>
          </div>

          <div class="value-stream-badges">
            <div class="vs-badge" [class.has-open]="health.s2p.open > 0">
              <span class="vs-name">S2P</span>
              <span class="vs-count">{{ health.s2p.total }}</span>
            </div>
            <div class="vs-badge" [class.has-open]="health.r2d.open > 0" [class.has-critical]="health.r2d.critical > 0">
              <span class="vs-name">R2D</span>
              <span class="vs-count">{{ health.r2d.total }}</span>
              @if (health.r2d.open > 0) {
                <span class="vs-open">({{ health.r2d.open }} open)</span>
              }
            </div>
            <div class="vs-badge" [class.has-open]="health.r2f.open > 0">
              <span class="vs-name">R2F</span>
              <span class="vs-count">{{ health.r2f.total }}</span>
            </div>
            <div class="vs-badge" [class.has-open]="health.d2c.open > 0" [class.has-critical]="health.d2c.critical > 0">
              <span class="vs-name">D2C</span>
              <span class="vs-count">{{ health.d2c.total }}</span>
              @if (health.d2c.open > 0) {
                <span class="vs-open">({{ health.d2c.open }} open)</span>
              }
            </div>
          </div>
        </div>

        <!-- Value Stream Tabs -->
        <div class="tabs-container">
          <div class="tab-list" role="tablist">
            <button
              *ngFor="let tab of tabs"
              class="tab-btn"
              [class.active]="activeTab === tab.id"
              (click)="setActiveTab(tab.id)"
              role="tab"
              [attr.aria-selected]="activeTab === tab.id"
            >
              {{ tab.label }}
              @if (getTabCount(tab.id) > 0) {
                <span class="tab-count">{{ getTabCount(tab.id) }}</span>
              }
            </button>
          </div>

          <div class="tab-content">
            @switch (activeTab) {
              @case ('s2p') {
                <app-s2p-tab [productId]="productId" [artifacts]="artifacts['s2p']" (createArtifact)="onCreateArtifact('s2p', $event)"></app-s2p-tab>
              }
              @case ('r2d') {
                <app-r2d-tab [productId]="productId" [artifacts]="artifacts['r2d']" (createArtifact)="onCreateArtifact('r2d', $event)"></app-r2d-tab>
              }
              @case ('r2f') {
                <app-r2f-tab [productId]="productId" [artifacts]="artifacts['r2f']" (createArtifact)="onCreateArtifact('r2f', $event)"></app-r2f-tab>
              }
              @case ('d2c') {
                <app-d2c-tab [productId]="productId" [artifacts]="artifacts['d2c']" (createArtifact)="onCreateArtifact('d2c', $event)"></app-d2c-tab>
              }
            }
          </div>
        </div>
      }
    </div>
  `,
  styles: [`
    .product-detail {
      padding: 1.5rem;
    }

    .detail-header {
      display: flex;
      align-items: center;
      gap: 1rem;
      margin-bottom: 1.5rem;
      padding-bottom: 1rem;
      border-bottom: 1px solid var(--border-color, #e0e0e0);
    }

    .back-btn {
      display: flex;
      align-items: center;
      gap: 0.25rem;
      padding: 0.5rem 1rem;
      background: none;
      border: 1px solid var(--border-color, #e0e0e0);
      border-radius: 4px;
      cursor: pointer;
      color: var(--text-color, #333);
      font-size: 0.875rem;
    }

    .back-btn:hover {
      background: var(--hover-bg, #f5f5f5);
    }

    .product-info {
      flex: 1;
    }

    .product-info h1 {
      margin: 0 0 0.25rem 0;
      font-size: 1.5rem;
      color: var(--text-color, #333);
    }

    .product-meta {
      display: flex;
      align-items: center;
      gap: 0.75rem;
    }

    .product-id {
      font-family: monospace;
      font-size: 0.875rem;
      color: var(--text-muted, #666);
    }

    .version {
      font-size: 0.875rem;
      color: var(--text-muted, #666);
      background: var(--bg-secondary, #f5f5f5);
      padding: 0.125rem 0.5rem;
      border-radius: 4px;
    }

    .edit-btn {
      padding: 0.5rem 1rem;
      background: var(--primary-color, #1976d2);
      color: white;
      border: none;
      border-radius: 4px;
      cursor: pointer;
      font-size: 0.875rem;
    }

    .edit-btn:hover {
      background: var(--primary-hover, #1565c0);
    }

    .loading-header {
      flex: 1;
      color: var(--text-muted, #666);
    }

    .error-message {
      padding: 1rem;
      background: #ffebee;
      color: #c62828;
      border-radius: 4px;
      margin-bottom: 1rem;
    }

    .health-summary {
      display: flex;
      align-items: center;
      gap: 2rem;
      padding: 1rem;
      background: var(--bg-secondary, #f5f5f5);
      border-radius: 8px;
      margin-bottom: 1.5rem;
    }

    .health-score {
      display: flex;
      flex-direction: column;
      align-items: center;
      padding: 0.75rem 1.5rem;
      border-radius: 8px;
      min-width: 80px;
    }

    .health-score.healthy {
      background: #e8f5e9;
      color: #2e7d32;
    }

    .health-score.warning {
      background: #fff3e0;
      color: #f57c00;
    }

    .health-score.critical {
      background: #ffebee;
      color: #c62828;
    }

    .score-value {
      font-size: 1.5rem;
      font-weight: 600;
    }

    .score-label {
      font-size: 0.75rem;
      text-transform: uppercase;
    }

    .value-stream-badges {
      display: flex;
      gap: 1rem;
      flex: 1;
    }

    .vs-badge {
      display: flex;
      align-items: center;
      gap: 0.5rem;
      padding: 0.5rem 1rem;
      background: white;
      border: 1px solid var(--border-color, #e0e0e0);
      border-radius: 6px;
    }

    .vs-badge.has-open {
      border-color: #f57c00;
    }

    .vs-badge.has-critical {
      border-color: #c62828;
      background: #ffebee;
    }

    .vs-name {
      font-weight: 600;
      font-size: 0.75rem;
      text-transform: uppercase;
      color: var(--text-muted, #666);
    }

    .vs-count {
      font-weight: 600;
      color: var(--text-color, #333);
    }

    .vs-open {
      font-size: 0.75rem;
      color: #f57c00;
    }

    .tabs-container {
      background: white;
      border: 1px solid var(--border-color, #e0e0e0);
      border-radius: 8px;
      overflow: hidden;
    }

    .tab-list {
      display: flex;
      border-bottom: 1px solid var(--border-color, #e0e0e0);
      background: var(--bg-secondary, #f5f5f5);
    }

    .tab-btn {
      padding: 1rem 1.5rem;
      border: none;
      background: none;
      cursor: pointer;
      font-size: 0.875rem;
      font-weight: 500;
      color: var(--text-muted, #666);
      border-bottom: 2px solid transparent;
      transition: all 0.2s;
    }

    .tab-btn:hover {
      color: var(--text-color, #333);
      background: rgba(0,0,0,0.02);
    }

    .tab-btn.active {
      color: var(--primary-color, #1976d2);
      border-bottom-color: var(--primary-color, #1976d2);
      background: white;
    }

    .tab-count {
      display: inline-flex;
      align-items: center;
      justify-content: center;
      min-width: 1.25rem;
      height: 1.25rem;
      padding: 0 0.375rem;
      margin-left: 0.5rem;
      background: var(--bg-secondary, #e0e0e0);
      border-radius: 10px;
      font-size: 0.75rem;
    }

    .tab-btn.active .tab-count {
      background: var(--primary-light, #e3f2fd);
      color: var(--primary-color, #1976d2);
    }

    .tab-content {
      padding: 1.5rem;
      min-height: 400px;
    }
  `]
})
export class DigitalProductDetailComponent implements OnInit, OnDestroy {
  @Input() productId: string = '';
  @Output() navigateTo = new EventEmitter<string>();

  private readonly api = inject(DigitalProductApiService);
  readonly workspaceState = inject(WorkspaceState);

  product: DigitalProduct | null = null;
  health: ProductHealth | null = null;
  artifacts: {
    s2p: S2PArtifacts | null;
    r2d: R2DArtifacts | null;
    r2f: R2FArtifacts | null;
    d2c: D2CArtifacts | null;
  } = {
    s2p: null,
    r2d: null,
    r2f: null,
    d2c: null
  };

  activeTab: TabType = 'd2c';
  tabs = [
    { id: 's2p' as TabType, label: 'Strategy to Portfolio' },
    { id: 'r2d' as TabType, label: 'Requirement to Deploy' },
    { id: 'r2f' as TabType, label: 'Request to Fulfill' },
    { id: 'd2c' as TabType, label: 'Detect to Correct' }
  ];

  isLoading = true;
  error: string | null = null;

  private destroy$ = new Subject<void>();

  ngOnInit(): void {
    if (this.productId && this.workspaceState.hasCurrentWorkspace()) {
      this.loadProduct();
    }
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  loadProduct(): void {
    this.isLoading = true;
    this.error = null;

    forkJoin({
      product: this.api.getDigitalProductById(this.productId),
      health: this.api.getProductHealth(this.productId)
    }).pipe(takeUntil(this.destroy$)).subscribe({
      next: ({ product, health }) => {
        this.product = product;
        this.health = health;
        this.isLoading = false;
        this.loadArtifacts(this.activeTab);
      },
      error: (err) => {
        this.error = err.message || 'Failed to load product';
        this.isLoading = false;
      }
    });
  }

  loadArtifacts(valueStream: TabType): void {
    if (this.artifacts[valueStream]) return;

    this.api.getArtifacts(this.productId, valueStream)
      .pipe(takeUntil(this.destroy$))
      .subscribe({
        next: (artifacts) => {
          (this.artifacts as any)[valueStream] = artifacts;
        },
        error: (err) => {
          console.error(`Failed to load ${valueStream} artifacts:`, err);
        }
      });
  }

  setActiveTab(tab: TabType): void {
    this.activeTab = tab;
    this.loadArtifacts(tab);
  }

  getTabCount(tab: TabType): number {
    if (!this.health) return 0;
    return this.health[tab]?.total || 0;
  }

  goBack(): void {
    this.navigateTo.emit('digital-products');
  }

  editProduct(): void {
    console.log('Edit product:', this.productId);
  }

  onCreateArtifact(valueStream: string, type: string): void {
    console.log(`Create ${type} in ${valueStream} for product ${this.productId}`);
  }

  formatStatus(status: string): string {
    return status?.replace(/_/g, ' ') || 'Unknown';
  }

  getStatusBadgeType(status: string): 'success' | 'warning' | 'error' | 'info' | 'default' {
    switch (status) {
      case 'ACTIVE':
      case 'PRODUCTION':
        return 'success';
      case 'IN_DEVELOPMENT':
      case 'DEVELOPMENT':
      case 'TESTING':
        return 'info';
      case 'PLANNED':
      case 'CONCEPTUAL':
        return 'default';
      case 'DEPRECATED':
        return 'warning';
      case 'RETIRED':
        return 'error';
      default:
        return 'default';
    }
  }
}
