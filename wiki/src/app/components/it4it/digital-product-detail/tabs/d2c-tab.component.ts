import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';
import { D2CArtifacts } from '../../../../models/product-health.model';
import { BadgeComponent } from '../../../badge/badge.component';

@Component({
  selector: 'app-d2c-tab',
  standalone: true,
  imports: [CommonModule, BadgeComponent],
  template: `
    <div class="tab-content">
      <div class="section">
        <div class="section-header">
          <h3>Incidents</h3>
          <button class="add-btn" (click)="onCreate('incident')">+ Report Incident</button>
        </div>
        @if (artifacts?.incidents?.length) {
          <div class="artifact-list">
            @for (item of artifacts!.incidents; track item.id) {
              <div class="artifact-card" [class.critical]="item.priority === 'CRITICAL'">
                <span class="artifact-id">{{ item.id }}</span>
                <span class="artifact-name">{{ item.name }}</span>
                @if (item.priority) {
                  <app-badge [type]="getPriorityType(item.priority)">{{ item.priority }}</app-badge>
                }
                @if (item.status) {
                  <app-badge [type]="getStatusType(item.status)">{{ formatStatus(item.status) }}</app-badge>
                }
              </div>
            }
          </div>
        } @else {
          <div class="empty-state">
            <p>No incidents reported for this product.</p>
            <button class="link-btn" (click)="onCreate('incident')">Report an incident</button>
          </div>
        }
      </div>

      <div class="section">
        <div class="section-header">
          <h3>Problems</h3>
          <button class="add-btn" (click)="onCreate('problem')">+ Create Problem</button>
        </div>
        @if (artifacts?.problems?.length) {
          <div class="artifact-list">
            @for (item of artifacts!.problems; track item.id) {
              <div class="artifact-card" [class.critical]="item.priority === 'CRITICAL'">
                <span class="artifact-id">{{ item.id }}</span>
                <span class="artifact-name">{{ item.name }}</span>
                @if (item.priority) {
                  <app-badge [type]="getPriorityType(item.priority)">{{ item.priority }}</app-badge>
                }
                @if (item.status) {
                  <app-badge [type]="getProblemStatusType(item.status)">{{ formatStatus(item.status) }}</app-badge>
                }
              </div>
            }
          </div>
        } @else {
          <div class="empty-state">
            <p>No problems identified for this product.</p>
            <button class="link-btn" (click)="onCreate('problem')">Create a problem record</button>
          </div>
        }
      </div>

      <div class="section">
        <div class="section-header">
          <h3>Changes</h3>
          <button class="add-btn" (click)="onCreate('change')">+ Request Change</button>
        </div>
        @if (artifacts?.changes?.length) {
          <div class="artifact-list">
            @for (item of artifacts!.changes; track item.id) {
              <div class="artifact-card">
                <span class="artifact-id">{{ item.id }}</span>
                <span class="artifact-name">{{ item.name }}</span>
                @if (item.changeType) {
                  <span class="change-type">{{ item.changeType }}</span>
                }
                @if (item.status) {
                  <app-badge [type]="getChangeStatusType(item.status)">{{ formatStatus(item.status) }}</app-badge>
                }
              </div>
            }
          </div>
        } @else {
          <div class="empty-state">
            <p>No changes planned for this product.</p>
            <button class="link-btn" (click)="onCreate('change')">Request a change</button>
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
      cursor: pointer;
    }

    .artifact-card:hover {
      background: var(--hover-bg, #f5f5f5);
    }

    .artifact-card.critical {
      background: #ffebee;
    }

    .artifact-card.critical:hover {
      background: #ffcdd2;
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

    .change-type {
      font-size: 0.75rem;
      color: var(--text-muted, #666);
      background: var(--bg-secondary, #f5f5f5);
      padding: 0.125rem 0.5rem;
      border-radius: 4px;
      text-transform: uppercase;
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
export class D2cTabComponent {
  @Input() productId: string = '';
  @Input() artifacts: D2CArtifacts | null = null;
  @Output() createArtifact = new EventEmitter<string>();

  onCreate(type: string): void {
    this.createArtifact.emit(type);
  }

  formatStatus(status: string): string {
    return status?.replace(/_/g, ' ') || '';
  }

  getPriorityType(priority: string): 'success' | 'warning' | 'error' | 'info' | 'default' {
    switch (priority) {
      case 'CRITICAL':
        return 'error';
      case 'HIGH':
        return 'warning';
      case 'MEDIUM':
        return 'info';
      case 'LOW':
        return 'default';
      default:
        return 'default';
    }
  }

  getStatusType(status: string): 'success' | 'warning' | 'error' | 'info' | 'default' {
    switch (status) {
      case 'RESOLVED':
      case 'CLOSED':
        return 'success';
      case 'IN_PROGRESS':
      case 'INVESTIGATING':
        return 'info';
      case 'OPEN':
      case 'NEW':
        return 'warning';
      case 'ESCALATED':
        return 'error';
      default:
        return 'default';
    }
  }

  getProblemStatusType(status: string): 'success' | 'warning' | 'error' | 'info' | 'default' {
    switch (status) {
      case 'RESOLVED':
      case 'CLOSED':
        return 'success';
      case 'INVESTIGATING':
      case 'ROOT_CAUSE_IDENTIFIED':
        return 'info';
      case 'OPEN':
      case 'NEW':
        return 'warning';
      default:
        return 'default';
    }
  }

  getChangeStatusType(status: string): 'success' | 'warning' | 'error' | 'info' | 'default' {
    switch (status) {
      case 'CLOSED':
      case 'IMPLEMENTED':
        return 'success';
      case 'IN_PROGRESS':
      case 'SCHEDULED':
        return 'info';
      case 'PENDING_APPROVAL':
      case 'DRAFT':
        return 'warning';
      case 'CANCELLED':
      case 'REJECTED':
        return 'error';
      default:
        return 'default';
    }
  }
}
