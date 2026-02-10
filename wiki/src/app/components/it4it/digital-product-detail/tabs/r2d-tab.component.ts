import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';
import { R2DArtifacts } from '../../../../models/product-health.model';
import { BadgeComponent } from '../../../badge/badge.component';

@Component({
  selector: 'app-r2d-tab',
  standalone: true,
  imports: [CommonModule, BadgeComponent],
  template: `
    <div class="tab-content">
      <div class="section">
        <div class="section-header">
          <h3>Requirements</h3>
          <button class="add-btn" (click)="onCreate('requirement')">+ Add Requirement</button>
        </div>
        @if (artifacts?.requirements?.length) {
          <div class="artifact-list">
            @for (item of artifacts!.requirements; track item.id) {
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
            <p>No requirements linked to this product.</p>
            <button class="link-btn" (click)="onCreate('requirement')">Add your first requirement</button>
          </div>
        }
      </div>

      <div class="section">
        <div class="section-header">
          <h3>Releases</h3>
          <button class="add-btn" (click)="onCreate('release')">+ Add Release</button>
        </div>
        @if (artifacts?.releases?.length) {
          <div class="artifact-list">
            @for (item of artifacts!.releases; track item.id) {
              <div class="artifact-card">
                <span class="artifact-id">{{ item.id }}</span>
                <span class="artifact-name">{{ item.name }}</span>
                @if (item.version) {
                  <span class="version">v{{ item.version }}</span>
                }
                @if (item.status) {
                  <app-badge [type]="getReleaseStatusType(item.status)">{{ formatStatus(item.status) }}</app-badge>
                }
              </div>
            }
          </div>
        } @else {
          <div class="empty-state">
            <p>No releases for this product.</p>
            <button class="link-btn" (click)="onCreate('release')">Create your first release</button>
          </div>
        }
      </div>

      <div class="section">
        <div class="section-header">
          <h3>Defects</h3>
          <button class="add-btn" (click)="onCreate('defect')">+ Report Defect</button>
        </div>
        @if (artifacts?.defects?.length) {
          <div class="artifact-list">
            @for (item of artifacts!.defects; track item.id) {
              <div class="artifact-card" [class.critical]="item.severity === 'CRITICAL'">
                <span class="artifact-id">{{ item.id }}</span>
                <span class="artifact-name">{{ item.name }}</span>
                @if (item.severity) {
                  <app-badge [type]="getSeverityType(item.severity)">{{ item.severity }}</app-badge>
                }
                @if (item.status) {
                  <app-badge [type]="getDefectStatusType(item.status)">{{ formatStatus(item.status) }}</app-badge>
                }
              </div>
            }
          </div>
        } @else {
          <div class="empty-state">
            <p>No defects reported for this product.</p>
            <button class="link-btn" (click)="onCreate('defect')">Report a defect</button>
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

    .artifact-card.critical {
      background: #ffebee;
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

    .version {
      font-size: 0.75rem;
      color: var(--text-muted, #666);
      background: var(--bg-secondary, #f5f5f5);
      padding: 0.125rem 0.5rem;
      border-radius: 4px;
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
export class R2dTabComponent {
  @Input() productId: string = '';
  @Input() artifacts: R2DArtifacts | null = null;
  @Output() createArtifact = new EventEmitter<string>();

  onCreate(type: string): void {
    this.createArtifact.emit(type);
  }

  formatStatus(status: string): string {
    return status?.replace(/_/g, ' ') || '';
  }

  getStatusType(status: string): 'success' | 'warning' | 'error' | 'info' | 'default' {
    switch (status) {
      case 'COMPLETED':
      case 'APPROVED':
        return 'success';
      case 'IN_PROGRESS':
      case 'UNDER_REVIEW':
        return 'info';
      case 'REJECTED':
        return 'error';
      default:
        return 'default';
    }
  }

  getReleaseStatusType(status: string): 'success' | 'warning' | 'error' | 'info' | 'default' {
    switch (status) {
      case 'RELEASED':
      case 'DEPLOYED':
        return 'success';
      case 'IN_PROGRESS':
      case 'TESTING':
        return 'info';
      case 'CANCELLED':
        return 'error';
      case 'SCHEDULED':
        return 'warning';
      default:
        return 'default';
    }
  }

  getSeverityType(severity: string): 'success' | 'warning' | 'error' | 'info' | 'default' {
    switch (severity) {
      case 'CRITICAL':
        return 'error';
      case 'HIGH':
        return 'warning';
      case 'MEDIUM':
        return 'info';
      default:
        return 'default';
    }
  }

  getDefectStatusType(status: string): 'success' | 'warning' | 'error' | 'info' | 'default' {
    switch (status) {
      case 'CLOSED':
      case 'RESOLVED':
        return 'success';
      case 'IN_PROGRESS':
      case 'FIXING':
        return 'info';
      case 'OPEN':
      case 'NEW':
        return 'warning';
      default:
        return 'default';
    }
  }
}
