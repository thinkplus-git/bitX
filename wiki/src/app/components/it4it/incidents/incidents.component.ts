import { Component, OnInit, OnDestroy, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Subject, takeUntil } from 'rxjs';
import { IncidentService } from '../../../services/business/incident.service';
import { IncidentState } from '../../../state/business/incident.state';
import { WorkspaceState } from '../../../state/workspace.state';
import {
  Incident,
  IncidentStatus,
  IncidentSeverity,
  CreateIncidentRequest
} from '../../../models/business/incident.model';
import { BadgeComponent } from '../../badge/badge.component';

@Component({
  selector: 'app-incidents',
  standalone: true,
  imports: [CommonModule, FormsModule, BadgeComponent],
  template: `
    <div class="entity-container">
      <div class="entity-header">
        <h2>Incidents</h2>
        <p class="subtitle">D2C Value Stream - Detect and manage service incidents</p>
      </div>

      @if (!workspaceState.hasCurrentWorkspace()) {
        <div class="no-workspace">
          <p>Please select a workspace to manage incidents.</p>
        </div>
      } @else {
        <!-- Stats -->
        @if (state.stats()) {
          <div class="stats-row">
            <div class="stat-item">
              <span class="stat-value">{{ state.stats()?.total || 0 }}</span>
              <span class="stat-label">Total</span>
            </div>
            <div class="stat-item critical">
              <span class="stat-value">{{ state.stats()?.bySeverity?.['CRITICAL'] || 0 }}</span>
              <span class="stat-label">Critical</span>
            </div>
            <div class="stat-item">
              <span class="stat-value">{{ state.stats()?.byStatus?.['NEW'] || 0 }}</span>
              <span class="stat-label">New</span>
            </div>
            <div class="stat-item">
              <span class="stat-value">{{ state.stats()?.byStatus?.['IN_PROGRESS'] || 0 }}</span>
              <span class="stat-label">In Progress</span>
            </div>
          </div>
        }

        <!-- Actions -->
        <div class="actions-row">
          <button class="btn btn-primary" (click)="showCreateForm = true" [disabled]="showCreateForm">
            + Report Incident
          </button>
          <div class="filter-group">
            <select [(ngModel)]="statusFilter" (change)="applyFilter()">
              <option value="">All Statuses</option>
              <option *ngFor="let status of statuses" [value]="status">{{ formatStatus(status) }}</option>
            </select>
            <select [(ngModel)]="severityFilter" (change)="applyFilter()">
              <option value="">All Severities</option>
              <option *ngFor="let severity of severities" [value]="severity">{{ severity }}</option>
            </select>
            <input type="text" [(ngModel)]="searchQuery" (input)="applyFilter()" placeholder="Search incidents...">
          </div>
        </div>

        <!-- Create Form -->
        @if (showCreateForm) {
          <div class="create-form">
            <h3>Report Incident</h3>
            <div class="form-group">
              <label>ID *</label>
              <input type="text" [(ngModel)]="newIncident.id" placeholder="INC-001">
            </div>
            <div class="form-group">
              <label>Title *</label>
              <input type="text" [(ngModel)]="newIncident.title" placeholder="Incident title">
            </div>
            <div class="form-group">
              <label>Description</label>
              <textarea [(ngModel)]="newIncident.description" placeholder="Describe the incident"></textarea>
            </div>
            <div class="form-row">
              <div class="form-group">
                <label>Severity *</label>
                <select [(ngModel)]="newIncident.severity">
                  <option value="">Select severity</option>
                  <option *ngFor="let severity of severities" [value]="severity">{{ severity }}</option>
                </select>
              </div>
              <div class="form-group">
                <label>Affected Service</label>
                <input type="text" [(ngModel)]="newIncident.affectedService" placeholder="Service name">
              </div>
            </div>
            <div class="form-actions">
              <button class="btn btn-primary" (click)="createIncident()" [disabled]="!canCreate()">Report</button>
              <button class="btn btn-secondary" (click)="cancelCreate()">Cancel</button>
            </div>
          </div>
        }

        <!-- List -->
        @if (state.isLoading()) {
          <div class="loading">Loading incidents...</div>
        } @else if (state.error()) {
          <div class="error">{{ state.error() }}</div>
        } @else if (!state.hasIncidents()) {
          <div class="empty-state">
            <p>No incidents found. Your services are running smoothly!</p>
          </div>
        } @else {
          <div class="entity-list">
            @for (incident of state.incidents(); track incident.id) {
              <div class="entity-card" [class.selected]="state.selectedIncidentId() === incident.id"
                   [class.critical]="incident.severity === 'CRITICAL'"
                   (click)="selectIncident(incident)">
                <div class="card-header">
                  <span class="entity-id">{{ incident.id }}</span>
                  <div class="badge-group">
                    <app-badge [type]="getSeverityBadgeType(incident.severity)">{{ incident.severity }}</app-badge>
                    <app-badge [type]="getStatusBadgeType(incident.status)">{{ formatStatus(incident.status) }}</app-badge>
                  </div>
                </div>
                <div class="card-body">
                  <h4>{{ incident.title }}</h4>
                  @if (incident.description) {
                    <p class="description">{{ incident.description | slice:0:100 }}{{ incident.description.length > 100 ? '...' : '' }}</p>
                  }
                  @if (incident.affectedService) {
                    <span class="service-tag">🔧 {{ incident.affectedService }}</span>
                  }
                </div>
                <div class="card-footer">
                  <span class="created">Reported: {{ incident.createdAt | date:'short' }}</span>
                  <div class="card-actions">
                    <button class="btn-icon" title="Resolve" (click)="resolveIncident(incident); $event.stopPropagation()">✅</button>
                    <button class="btn-icon" title="Delete" (click)="deleteIncident(incident); $event.stopPropagation()">🗑️</button>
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
export class IncidentsComponent implements OnInit, OnDestroy {
  readonly service = inject(IncidentService);
  readonly state = inject(IncidentState);
  readonly workspaceState = inject(WorkspaceState);

  statuses = Object.values(IncidentStatus);
  severities = Object.values(IncidentSeverity);
  statusFilter = '';
  severityFilter = '';
  searchQuery = '';
  showCreateForm = false;
  newIncident: CreateIncidentRequest = { id: '', title: '', severity: IncidentSeverity.MEDIUM };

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
    this.service.loadIncidents().pipe(takeUntil(this.destroy$)).subscribe();
    this.service.loadStatistics().pipe(takeUntil(this.destroy$)).subscribe();
  }

  applyFilter(): void {
    const filters: { status?: IncidentStatus; severity?: IncidentSeverity; q?: string } = {};
    if (this.statusFilter) {
      filters.status = this.statusFilter as IncidentStatus;
    }
    if (this.severityFilter) {
      filters.severity = this.severityFilter as IncidentSeverity;
    }
    if (this.searchQuery) {
      filters.q = this.searchQuery;
    }
    this.service.applyFilters(filters);
  }

  canCreate(): boolean {
    return !!this.newIncident.id && !!this.newIncident.title && !!this.newIncident.severity;
  }

  createIncident(): void {
    if (!this.canCreate()) return;
    this.service.createIncident(this.newIncident).pipe(takeUntil(this.destroy$)).subscribe({
      next: (incident) => {
        if (incident) {
          this.cancelCreate();
          this.service.loadStatistics().subscribe();
        }
      }
    });
  }

  cancelCreate(): void {
    this.showCreateForm = false;
    this.newIncident = { id: '', title: '', severity: IncidentSeverity.MEDIUM };
  }

  selectIncident(incident: Incident): void {
    this.service.selectIncident(incident.id);
  }

  resolveIncident(incident: Incident): void {
    this.service.updateIncident(incident.id, { status: IncidentStatus.RESOLVED }).pipe(takeUntil(this.destroy$)).subscribe({
      next: () => this.service.loadStatistics().subscribe()
    });
  }

  deleteIncident(incident: Incident): void {
    if (confirm(`Delete incident "${incident.title}"?`)) {
      this.service.deleteIncident(incident.id).pipe(takeUntil(this.destroy$)).subscribe({
        next: () => this.service.loadStatistics().subscribe()
      });
    }
  }

  formatStatus(status: IncidentStatus | string): string {
    return status.replace(/_/g, ' ');
  }

  getStatusBadgeType(status: IncidentStatus): 'success' | 'warning' | 'error' | 'info' | 'default' {
    switch (status) {
      case IncidentStatus.RESOLVED: return 'success';
      case IncidentStatus.CLOSED: return 'default';
      case IncidentStatus.IN_PROGRESS: return 'info';
      case IncidentStatus.NEW: return 'warning';
      default: return 'default';
    }
  }

  getSeverityBadgeType(severity: IncidentSeverity): 'success' | 'warning' | 'error' | 'info' | 'default' {
    switch (severity) {
      case IncidentSeverity.CRITICAL: return 'error';
      case IncidentSeverity.HIGH: return 'warning';
      case IncidentSeverity.MEDIUM: return 'info';
      case IncidentSeverity.LOW: return 'default';
      default: return 'default';
    }
  }
}
