import { Component, OnInit, OnDestroy, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Subject, takeUntil } from 'rxjs';
import { ProblemService } from '../../../services/business/problem.service';
import { ProblemState } from '../../../state/business/problem.state';
import { WorkspaceState } from '../../../state/workspace.state';
import {
  Problem,
  ProblemStatus,
  CreateProblemRequest
} from '../../../models/business/problem.model';
import { BadgeComponent } from '../../badge/badge.component';

@Component({
  selector: 'app-problems',
  standalone: true,
  imports: [CommonModule, FormsModule, BadgeComponent],
  template: `
    <div class="entity-container">
      <div class="entity-header">
        <h2>Problems</h2>
        <p class="subtitle">D2C Value Stream - Root cause analysis and problem management</p>
      </div>

      @if (!workspaceState.hasCurrentWorkspace()) {
        <div class="no-workspace">
          <p>Please select a workspace to manage problems.</p>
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
              <span class="stat-value">{{ state.stats()?.byStatus?.['NEW'] || 0 }}</span>
              <span class="stat-label">New</span>
            </div>
            <div class="stat-item">
              <span class="stat-value">{{ state.stats()?.byStatus?.['INVESTIGATING'] || 0 }}</span>
              <span class="stat-label">Investigating</span>
            </div>
            <div class="stat-item">
              <span class="stat-value">{{ state.stats()?.byStatus?.['RESOLVED'] || 0 }}</span>
              <span class="stat-label">Resolved</span>
            </div>
          </div>
        }

        <!-- Actions -->
        <div class="actions-row">
          <button class="btn btn-primary" (click)="showCreateForm = true" [disabled]="showCreateForm">
            + New Problem
          </button>
          <div class="filter-group">
            <select [(ngModel)]="statusFilter" (change)="applyFilter()">
              <option value="">All Statuses</option>
              <option *ngFor="let status of statuses" [value]="status">{{ formatStatus(status) }}</option>
            </select>
            <input type="text" [(ngModel)]="searchQuery" (input)="applyFilter()" placeholder="Search problems...">
          </div>
        </div>

        <!-- Create Form -->
        @if (showCreateForm) {
          <div class="create-form">
            <h3>Create Problem Record</h3>
            <div class="form-group">
              <label>ID *</label>
              <input type="text" [(ngModel)]="newProblem.id" placeholder="PRB-001">
            </div>
            <div class="form-group">
              <label>Title *</label>
              <input type="text" [(ngModel)]="newProblem.title" placeholder="Problem title">
            </div>
            <div class="form-group">
              <label>Description</label>
              <textarea [(ngModel)]="newProblem.description" placeholder="Describe the problem"></textarea>
            </div>
            <div class="form-group">
              <label>Related Incident IDs (comma-separated)</label>
              <input type="text" [(ngModel)]="relatedIncidentIds" placeholder="INC-001, INC-002">
            </div>
            <div class="form-actions">
              <button class="btn btn-primary" (click)="createProblem()" [disabled]="!canCreate()">Create</button>
              <button class="btn btn-secondary" (click)="cancelCreate()">Cancel</button>
            </div>
          </div>
        }

        <!-- List -->
        @if (state.isLoading()) {
          <div class="loading">Loading problems...</div>
        } @else if (state.error()) {
          <div class="error">{{ state.error() }}</div>
        } @else if (!state.hasProblems()) {
          <div class="empty-state">
            <p>No problems found. Create a problem record to track root cause analysis.</p>
          </div>
        } @else {
          <div class="entity-list">
            @for (problem of state.problems(); track problem.id) {
              <div class="entity-card" [class.selected]="state.selectedProblemId() === problem.id" (click)="selectProblem(problem)">
                <div class="card-header">
                  <span class="entity-id">{{ problem.id }}</span>
                  <app-badge [type]="getStatusBadgeType(problem.status)">{{ formatStatus(problem.status) }}</app-badge>
                </div>
                <div class="card-body">
                  <h4>{{ problem.title }}</h4>
                  @if (problem.description) {
                    <p class="description">{{ problem.description | slice:0:100 }}{{ problem.description.length > 100 ? '...' : '' }}</p>
                  }
                  @if (problem.rootCause) {
                    <div class="root-cause">
                      <strong>Root Cause:</strong> {{ problem.rootCause | slice:0:80 }}{{ problem.rootCause.length > 80 ? '...' : '' }}
                    </div>
                  }
                  @if (problem.relatedIncidentIds && problem.relatedIncidentIds.length > 0) {
                    <div class="related-incidents">
                      <span class="label">Related Incidents:</span>
                      @for (incId of problem.relatedIncidentIds; track incId) {
                        <span class="incident-link">{{ incId }}</span>
                      }
                    </div>
                  }
                </div>
                <div class="card-footer">
                  <span class="created">Created: {{ problem.createdAt | date:'short' }}</span>
                  <div class="card-actions">
                    <button class="btn-icon" title="Add Root Cause" (click)="addRootCause(problem); $event.stopPropagation()">🔍</button>
                    <button class="btn-icon" title="Resolve" (click)="resolveProblem(problem); $event.stopPropagation()">✅</button>
                    <button class="btn-icon" title="Delete" (click)="deleteProblem(problem); $event.stopPropagation()">🗑️</button>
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
export class ProblemsComponent implements OnInit, OnDestroy {
  readonly service = inject(ProblemService);
  readonly state = inject(ProblemState);
  readonly workspaceState = inject(WorkspaceState);

  statuses = Object.values(ProblemStatus);
  statusFilter = '';
  searchQuery = '';
  showCreateForm = false;
  newProblem: CreateProblemRequest = { id: '', title: '' };
  relatedIncidentIds = '';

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
    this.service.loadProblems().pipe(takeUntil(this.destroy$)).subscribe();
    this.service.loadStatistics().pipe(takeUntil(this.destroy$)).subscribe();
  }

  applyFilter(): void {
    const filters: { status?: ProblemStatus; q?: string } = {};
    if (this.statusFilter) {
      filters.status = this.statusFilter as ProblemStatus;
    }
    if (this.searchQuery) {
      filters.q = this.searchQuery;
    }
    this.service.applyFilters(filters);
  }

  canCreate(): boolean {
    return !!this.newProblem.id && !!this.newProblem.title;
  }

  createProblem(): void {
    if (!this.canCreate()) return;
    const request: CreateProblemRequest = {
      ...this.newProblem,
      relatedIncidentIds: this.relatedIncidentIds ? this.relatedIncidentIds.split(',').map(s => s.trim()) : undefined
    };
    this.service.createProblem(request).pipe(takeUntil(this.destroy$)).subscribe({
      next: (problem) => {
        if (problem) {
          this.cancelCreate();
          this.service.loadStatistics().subscribe();
        }
      }
    });
  }

  cancelCreate(): void {
    this.showCreateForm = false;
    this.newProblem = { id: '', title: '' };
    this.relatedIncidentIds = '';
  }

  selectProblem(problem: Problem): void {
    this.service.selectProblem(problem.id);
  }

  addRootCause(problem: Problem): void {
    const rootCause = prompt('Enter root cause analysis:');
    if (rootCause) {
      this.service.updateProblem(problem.id, {
        rootCause,
        status: ProblemStatus.ROOT_CAUSE_IDENTIFIED
      }).pipe(takeUntil(this.destroy$)).subscribe();
    }
  }

  resolveProblem(problem: Problem): void {
    this.service.updateProblem(problem.id, { status: ProblemStatus.RESOLVED }).pipe(takeUntil(this.destroy$)).subscribe({
      next: () => this.service.loadStatistics().subscribe()
    });
  }

  deleteProblem(problem: Problem): void {
    if (confirm(`Delete problem "${problem.title}"?`)) {
      this.service.deleteProblem(problem.id).pipe(takeUntil(this.destroy$)).subscribe({
        next: () => this.service.loadStatistics().subscribe()
      });
    }
  }

  formatStatus(status: ProblemStatus | string): string {
    return status.replace(/_/g, ' ');
  }

  getStatusBadgeType(status: ProblemStatus): 'success' | 'warning' | 'error' | 'info' | 'default' {
    switch (status) {
      case ProblemStatus.RESOLVED: return 'success';
      case ProblemStatus.CLOSED: return 'default';
      case ProblemStatus.ROOT_CAUSE_IDENTIFIED: return 'info';
      case ProblemStatus.INVESTIGATING: return 'warning';
      case ProblemStatus.NEW: return 'warning';
      default: return 'default';
    }
  }
}
