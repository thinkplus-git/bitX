import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';
import { R2FArtifacts } from '../../../../models/product-health.model';
import { BadgeComponent } from '../../../badge/badge.component';

@Component({
  selector: 'app-r2f-tab',
  standalone: true,
  imports: [CommonModule, BadgeComponent],
  template: `
    <div class="tab-content">
      <div class="section">
        <div class="section-header">
          <h3>Service Offers</h3>
          <button class="add-btn" (click)="onCreate('offer')">+ Add Offer</button>
        </div>
        @if (artifacts?.offers?.length) {
          <div class="artifact-list">
            @for (item of artifacts!.offers; track item.id) {
              <div class="artifact-card">
                <span class="artifact-id">{{ item.id }}</span>
                <span class="artifact-name">{{ item.name }}</span>
                @if (item.status) {
                  <app-badge [type]="getStatusType(item.status)">{{ formatStatus(item.status) }}</app-badge>
                }
              </div>
            }
          </div>
        } @else {
          <div class="empty-state">
            <p>No service offers defined for this product.</p>
            <button class="link-btn" (click)="onCreate('offer')">Create your first offer</button>
          </div>
        }
      </div>

      <div class="section">
        <div class="section-header">
          <h3>Subscriptions</h3>
          <button class="add-btn" (click)="onCreate('subscription')">+ Add Subscription</button>
        </div>
        @if (artifacts?.subscriptions?.length) {
          <div class="artifact-list">
            @for (item of artifacts!.subscriptions; track item.id) {
              <div class="artifact-card">
                <span class="artifact-id">{{ item.id }}</span>
                <span class="artifact-name">{{ item.name || item.subscriberName }}</span>
                @if (item.status) {
                  <app-badge [type]="getSubscriptionStatusType(item.status)">{{ formatStatus(item.status) }}</app-badge>
                }
              </div>
            }
          </div>
        } @else {
          <div class="empty-state">
            <p>No subscriptions for this product.</p>
            <button class="link-btn" (click)="onCreate('subscription')">Add a subscription</button>
          </div>
        }
      </div>

      <div class="section">
        <div class="section-header">
          <h3>Usage Records</h3>
          <button class="add-btn" (click)="onCreate('usage')">+ Add Usage Record</button>
        </div>
        @if (artifacts?.usageRecords?.length) {
          <div class="artifact-list">
            @for (item of artifacts!.usageRecords; track item.id) {
              <div class="artifact-card">
                <span class="artifact-id">{{ item.id }}</span>
                <span class="artifact-name">{{ item.name || item.description }}</span>
                @if (item.quantity) {
                  <span class="quantity">{{ item.quantity }} {{ item.unit }}</span>
                }
              </div>
            }
          </div>
        } @else {
          <div class="empty-state">
            <p>No usage records for this product.</p>
            <button class="link-btn" (click)="onCreate('usage')">Record usage</button>
          </div>
        }
      </div>
    </div>
  `,
  styles: [`
    .tab-content {
      display: flex;
      flex-direction: column;
      gap: 1.5rem;
    }

    .section {
      border: 1px solid var(--border-color, #e0e0e0);
      border-radius: 8px;
      overflow: hidden;
    }

    .section-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding: 0.75rem 1rem;
      background: var(--bg-secondary, #f5f5f5);
      border-bottom: 1px solid var(--border-color, #e0e0e0);
    }

    .section-header h3 {
      margin: 0;
      font-size: 1rem;
      font-weight: 600;
    }

    .add-btn {
      padding: 0.375rem 0.75rem;
      font-size: 0.75rem;
      background: var(--primary-color, #1976d2);
      color: white;
      border: none;
      border-radius: 4px;
      cursor: pointer;
    }

    .add-btn:hover {
      background: var(--primary-hover, #1565c0);
    }

    .artifact-list {
      padding: 0.5rem;
    }

    .artifact-card {
      display: flex;
      align-items: center;
      gap: 0.75rem;
      padding: 0.75rem;
      border-radius: 4px;
    }

    .artifact-card:hover {
      background: var(--hover-bg, #f5f5f5);
    }

    .artifact-id {
      font-family: monospace;
      font-size: 0.75rem;
      color: var(--text-muted, #666);
    }

    .artifact-name {
      flex: 1;
      font-weight: 500;
    }

    .quantity {
      font-size: 0.875rem;
      color: var(--text-muted, #666);
    }

    .empty-state {
      padding: 2rem;
      text-align: center;
      color: var(--text-muted, #666);
    }

    .empty-state p {
      margin: 0 0 1rem 0;
    }

    .link-btn {
      padding: 0.5rem 1rem;
      background: none;
      border: 1px solid var(--primary-color, #1976d2);
      color: var(--primary-color, #1976d2);
      border-radius: 4px;
      cursor: pointer;
    }

    .link-btn:hover {
      background: var(--primary-light, #e3f2fd);
    }
  `]
})
export class R2fTabComponent {
  @Input() productId: string = '';
  @Input() artifacts: R2FArtifacts | null = null;
  @Output() createArtifact = new EventEmitter<string>();

  onCreate(type: string): void {
    this.createArtifact.emit(type);
  }

  formatStatus(status: string): string {
    return status?.replace(/_/g, ' ') || '';
  }

  getStatusType(status: string): 'success' | 'warning' | 'error' | 'info' | 'default' {
    switch (status) {
      case 'ACTIVE':
      case 'AVAILABLE':
        return 'success';
      case 'DRAFT':
        return 'info';
      case 'DEPRECATED':
        return 'warning';
      case 'RETIRED':
        return 'error';
      default:
        return 'default';
    }
  }

  getSubscriptionStatusType(status: string): 'success' | 'warning' | 'error' | 'info' | 'default' {
    switch (status) {
      case 'ACTIVE':
        return 'success';
      case 'PENDING':
        return 'info';
      case 'SUSPENDED':
        return 'warning';
      case 'CANCELLED':
      case 'EXPIRED':
        return 'error';
      default:
        return 'default';
    }
  }
}
