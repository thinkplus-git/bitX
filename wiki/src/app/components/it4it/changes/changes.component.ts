import { Component, OnInit, OnDestroy, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Subject, takeUntil } from 'rxjs';
import { ChangeService } from '../../../services/business/change.service';
import { ChangeState } from '../../../state/business/change.state';
import { WorkspaceState } from '../../../state/workspace.state';
import {
  Change,
  ChangeStatus,
  ChangeType,
  CreateChangeRequest
} from '../../../models/business/change.model';
import { BadgeComponent } from '../../badge/badge.component';

@Component({
  selector: 'app-changes',
  standalone: true,
  imports: [CommonModule, FormsModule, BadgeComponent],
  template: `
    <div class="entity-container">
      <div class="entity-header">
        <h2>Changes</h2>
        <p class="subtitle">D2C Value Stream - Change management and CAB approvals</p>
      </div>

      @if (!workspaceState.hasCurrentWorkspace()) {
        <div class="no-workspace">
          <p>Please select a workspace to manage changes.</p>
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
              <span class="stat-value">{{ state.stats()?.byStatus?.['SUBMITTED'] || 0 }}</span>
              <span class="stat-label">Pending</span>
            </div>
            <div class="stat-item">
              <span class="stat-value">{{ state.stats()?.byStatus?.['APPROVED'] || 0 }}</span>
              <span class="stat-label">Approved</span>
            </div>
            <div class="stat-item">
              <span class="stat-value">{{ state.stats()?.byType?.['EMERGENCY'] || 0 }}</span>
              <span class="stat-label">Emergency</span>
            </div>
          </div>
        }

        <!-- Actions -->
        <div class="actions-row">
          <button class="btn btn-primary" (click)="showCreateForm = true" [disabled]="showCreateForm">
            + Request Change
          </button>
          <div class="filter-group">
            <select [(ngModel)]="statusFilter" (change)="applyFilter()">
              <option value="">All Statuses</option>
              <option *ngFor="let status of statuses" [value]="status">{{ formatStatus(status) }}</option>
            </select>
            <select [(ngModel)]="typeFilter" (change)="applyFilter()">
              <option value="">All Types</option>
              <option *ngFor="let type of types" [value]="type">{{ type }}</option>
            </select>
            <input type="text" [(ngModel)]="searchQuery" (input)="applyFilter()" placeholder="Search changes...">
          </div>
        </div>

        <!-- Create Form -->
        @if (showCreateForm) {
          <div class="create-form">
            <h3>Request Change</h3>
            <div class="form-group">
              <label>ID *</label>
              <input type="text" [(ngModel)]="newChange.id" placeholder="CHG-001">
            </div>
            <div class="form-group">
              <label>Title *</label>
              <input type="text" [(ngModel)]="newChange.title" placeholder="Change title">
            </div>
            <div class="form-group">
              <label>Description</label>
              <textarea [(ngModel)]="newChange.description" placeholder="Describe the change"></textarea>
            </div>
            <div class="form-row">
              <div class="form-group">
                <label>Type *</label>
                <select [(ngModel)]="newChange.type">
                  <option value="">Select type</option>
                  <option *ngFor="let type of types" [value]="type">{{ type }}</option>
                </select>
              </div>
              <div class="form-group">
                <label>Scheduled Date</label>
                <input type="datetime-local" [(ngModel)]="scheduledDate">
              </div>
            </div>
            <div class="form-group">
              <label>Justification</label>
              <textarea [(ngModel)]="newChange.justification" placeholder="Business justification for the change"></textarea>
            </div>
            <div class="form-group">
              <label>Rollback Plan</label>
              <textarea [(ngModel)]="newChange.rollbackPlan" placeholder="Plan to rollback if change fails"></textarea>
            </div>
            <div class="form-actions">
              <button class="btn btn-primary" (click)="createChange()" [disabled]="!canCreate()">Submit</button>
              <button class="btn btn-secondary" (click)="cancelCreate()">Cancel</button>
            </div>
          </div>
        }

        <!-- List -->
        @if (state.isLoading()) {
          <div class="loading">Loading changes...</div>
        } @else if (state.error()) {
          <div class="error">{{ state.error() }}</div>
        } @else if (!state.hasChanges()) {
          <div class="empty-state">
            <p>No changes found. Submit a change request to get started.</p>
          </div>
        } @else {
          <div class="entity-list">
            @for (change of state.changes(); track change.id) {
              <div class="entity-card" [class.selected]="state.selectedChangeId() === change.id"
                   [class.emergency]="change.type === 'EMERGENCY'"
                   (click)="selectChange(change)">
                <div class="card-header">
                  <span class="entity-id">{{ change.id }}</span>
                  <div class="badge-group">
                    <app-badge [type]="getTypeBadgeType(change.type)">{{ change.type }}</app-badge>
                    <app-badge [type]="getStatusBadgeType(change.status)">{{ formatStatus(change.status) }}</app-badge>
                  </div>
                </div>
                <div class="card-body">
                  <h4>{{ change.title }}</h4>
                  @if (change.description) {
                    <p class="description">{{ change.description | slice:0:100 }}{{ change.description.length > 100 ? '...' : '' }}</p>
                  }
                  @if (change.scheduledStart) {
                    <div class="scheduled">
                      <span class="label">Scheduled:</span>
                      {{ change.scheduledStart | date:'medium' }}
                    </div>
                  }
                </div>
                <div class="card-footer">
                  <span class="created">Created: {{ change.createdAt | date:'short' }}</span>
                  <div class="card-actions">
                    @if (change.status === 'SUBMITTED') {
                      <button class="btn-icon" title="Approve" (click)="approveChange(change); $event.stopPropagation()">✅</button>
                      <button class="btn-icon" title="Reject" (click)="rejectChange(change); $event.stopPropagation()">❌</button>
                    }
                    @if (change.status === 'APPROVED') {
                      <button class="btn-icon" title="Implement" (click)="implementChange(change); $event.stopPropagation()">🚀</button>
                    }
                    <button class="btn-icon" title="Delete" (click)="deleteChange(change); $event.stopPropagation()">🗑️</button>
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
export class ChangesComponent implements OnInit, OnDestroy {
  readonly service = inject(ChangeService);
  readonly state = inject(ChangeState);
  readonly workspaceState = inject(WorkspaceState);

  statuses = Object.values(ChangeStatus);
  types = Object.values(ChangeType);
  statusFilter = '';
  typeFilter = '';
  searchQuery = '';
  showCreateForm = false;
  newChange: CreateChangeRequest = { id: '', title: '', type: ChangeType.STANDARD };
  scheduledDate = '';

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
    this.service.loadChanges().pipe(takeUntil(this.destroy$)).subscribe();
    this.service.loadStatistics().pipe(takeUntil(this.destroy$)).subscribe();
  }

  applyFilter(): void {
    const filters: { status?: ChangeStatus; type?: ChangeType; q?: string } = {};
    if (this.statusFilter) {
      filters.status = this.statusFilter as ChangeStatus;
    }
    if (this.typeFilter) {
      filters.type = this.typeFilter as ChangeType;
    }
    if (this.searchQuery) {
      filters.q = this.searchQuery;
    }
    this.service.applyFilters(filters);
  }

  canCreate(): boolean {
    return !!this.newChange.id && !!this.newChange.title && !!this.newChange.type;
  }

  createChange(): void {
    if (!this.canCreate()) return;
    const request: CreateChangeRequest = {
      ...this.newChange,
      scheduledStart: this.scheduledDate ? new Date(this.scheduledDate).toISOString() : undefined
    };
    this.service.createChange(request).pipe(takeUntil(this.destroy$)).subscribe({
      next: (change) => {
        if (change) {
          this.cancelCreate();
          this.service.loadStatistics().subscribe();
        }
      }
    });
  }

  cancelCreate(): void {
    this.showCreateForm = false;
    this.newChange = { id: '', title: '', type: ChangeType.STANDARD };
    this.scheduledDate = '';
  }

  selectChange(change: Change): void {
    this.service.selectChange(change.id);
  }

  approveChange(change: Change): void {
    this.service.updateChange(change.id, { status: ChangeStatus.APPROVED }).pipe(takeUntil(this.destroy$)).subscribe({
      next: () => this.service.loadStatistics().subscribe()
    });
  }

  rejectChange(change: Change): void {
    const reason = prompt('Enter rejection reason:');
    if (reason) {
      this.service.updateChange(change.id, { status: ChangeStatus.REJECTED }).pipe(takeUntil(this.destroy$)).subscribe({
        next: () => this.service.loadStatistics().subscribe()
      });
    }
  }

  implementChange(change: Change): void {
    this.service.updateChange(change.id, { status: ChangeStatus.IMPLEMENTED }).pipe(takeUntil(this.destroy$)).subscribe({
      next: () => this.service.loadStatistics().subscribe()
    });
  }

  deleteChange(change: Change): void {
    if (confirm(`Delete change "${change.title}"?`)) {
      this.service.deleteChange(change.id).pipe(takeUntil(this.destroy$)).subscribe({
        next: () => this.service.loadStatistics().subscribe()
      });
    }
  }

  formatStatus(status: ChangeStatus | string): string {
    return status.replace(/_/g, ' ');
  }

  getStatusBadgeType(status: ChangeStatus): 'success' | 'warning' | 'error' | 'info' | 'default' {
    switch (status) {
      case ChangeStatus.IMPLEMENTED: return 'success';
      case ChangeStatus.CLOSED: return 'default';
      case ChangeStatus.APPROVED: return 'info';
      case ChangeStatus.SUBMITTED: return 'warning';
      case ChangeStatus.REJECTED: return 'error';
      case ChangeStatus.FAILED: return 'error';
      case ChangeStatus.DRAFT: return 'default';
      default: return 'default';
    }
  }

  getTypeBadgeType(type: ChangeType): 'success' | 'warning' | 'error' | 'info' | 'default' {
    switch (type) {
      case ChangeType.EMERGENCY: return 'error';
      case ChangeType.EXPEDITED: return 'warning';
      case ChangeType.STANDARD: return 'info';
      case ChangeType.NORMAL: return 'default';
      default: return 'default';
    }
  }
}
