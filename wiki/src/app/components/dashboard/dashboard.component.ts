import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { StatsCardComponent } from '../stats-card/stats-card.component';
import { ProgressChartComponent, ProgressData } from '../progress-chart/progress-chart.component';
import { DonutChartComponent, DonutSegment } from '../donut-chart/donut-chart.component';
import { DataGridComponent, GridConfig } from '../data-grid/data-grid.component';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [
    CommonModule,
    StatsCardComponent,
    ProgressChartComponent,
    DonutChartComponent,
    DataGridComponent
  ],
  template: `
    <div class="dashboard">
      <div class="dashboard-header">
        <h1>Project Dashboard</h1>
        <p class="subtitle">BitX - Government Enterprise Multi-Tenant Platform</p>
      </div>

      <!-- Stats Cards -->
      <div class="stats-grid">
        @for (stat of stats; track stat.label) {
          <app-stats-card
            [icon]="stat.icon"
            [value]="stat.value"
            [label]="stat.label"
            [subtitle]="stat.subtitle"
            [color]="stat.color"
          ></app-stats-card>
        }
      </div>

      <!-- Charts Row -->
      <div class="charts-row">
        <div class="chart-col">
          <app-donut-chart
            title="Overall Progress"
            [segments]="donutSegments"
          ></app-donut-chart>
        </div>
        <div class="chart-col wide">
          <app-progress-chart
            title="Phase Progress"
            [data]="phaseProgress"
          ></app-progress-chart>
        </div>
      </div>

      <!-- Requirements Grid -->
      <div class="grid-section">
        <app-data-grid
          title="Requirements Summary"
          [data]="requirementsData"
          [config]="requirementsConfig"
        ></app-data-grid>
      </div>

      <!-- Use Cases Grid -->
      <div class="grid-section">
        <app-data-grid
          title="Use Cases by Module"
          [data]="useCasesData"
          [config]="useCasesConfig"
        ></app-data-grid>
      </div>

      <!-- Architecture Decisions -->
      <div class="grid-section">
        <app-data-grid
          title="Architecture Decision Records"
          [data]="decisionsData"
          [config]="decisionsConfig"
        ></app-data-grid>
      </div>

      <!-- Design Artifacts -->
      <div class="grid-section">
        <app-data-grid
          title="Design Artifacts"
          [data]="designArtifacts"
          [config]="artifactsConfig"
        ></app-data-grid>
      </div>
    </div>
  `,
  styles: [`
    .dashboard {
      padding: 1.5rem;
      max-width: 1400px;
      margin: 0 auto;
    }

    .dashboard-header {
      margin-bottom: 2rem;
    }

    .dashboard-header h1 {
      margin: 0;
      font-size: 1.75rem;
      color: var(--text-primary, #054239);
    }

    .subtitle {
      margin: 0.5rem 0 0 0;
      color: var(--text-secondary, #6b7280);
      font-size: 0.95rem;
    }

    .stats-grid {
      display: grid;
      grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
      gap: 1.25rem;
      margin-bottom: 2rem;
    }

    .charts-row {
      display: grid;
      grid-template-columns: 280px 1fr;
      gap: 1.5rem;
      margin-bottom: 2rem;
    }

    .chart-col {
      min-width: 0;
    }

    .chart-col.wide {
      min-width: 0;
    }

    .grid-section {
      margin-bottom: 2rem;
    }

    @media (max-width: 900px) {
      .charts-row {
        grid-template-columns: 1fr;
      }
    }

    @media (max-width: 600px) {
      .dashboard {
        padding: 1rem;
      }

      .stats-grid {
        grid-template-columns: 1fr;
      }
    }
  `]
})
export class DashboardComponent implements OnInit {
  stats = [
    { icon: '📋', value: 52, label: 'Business Requirements', subtitle: '100% Complete', color: '#22c55e' },
    { icon: '⚙️', value: 139, label: 'Functional Requirements', subtitle: '9 Modules', color: '#3b82f6' },
    { icon: '📝', value: 86, label: 'Use Cases', subtitle: '30 Critical', color: '#8b5cf6' },
    { icon: '🏗️', value: 14, label: 'Services Designed', subtitle: 'Microservices', color: '#f59e0b' },
    { icon: '🔌', value: '55+', label: 'API Endpoints', subtitle: 'OpenAPI 3.1', color: '#06b6d4' },
    { icon: '🔒', value: 7, label: 'ADRs', subtitle: 'Decisions Logged', color: '#ef4444' }
  ];

  donutSegments: DonutSegment[] = [
    { label: 'Phase 1: Requirements', value: 100, color: '#22c55e' },
    { label: 'Phase 2: Design', value: 50, color: '#f59e0b' },
    { label: 'Phase 3: Build', value: 0, color: '#e5e7eb' },
    { label: 'Phase 4: Test', value: 0, color: '#e5e7eb' }
  ];

  phaseProgress: ProgressData[] = [
    { label: 'Phase 1: Requirements', value: 14, total: 14, color: '#22c55e', status: 'complete' },
    { label: 'Phase 2: Design', value: 5, total: 10, color: '#f59e0b', status: 'in-progress' },
    { label: 'Phase 3: Build', value: 0, total: 10, color: '#9ca3af', status: 'pending' },
    { label: 'Phase 4: Test', value: 0, total: 8, color: '#9ca3af', status: 'pending' }
  ];

  requirementsConfig: GridConfig = {
    columns: [
      { field: 'category', header: 'Category', sortable: true },
      { field: 'count', header: 'Count', sortable: true, type: 'number' },
      { field: 'critical', header: 'Critical', sortable: true, type: 'number' },
      { field: 'high', header: 'High', sortable: true, type: 'number' },
      { field: 'medium', header: 'Medium', sortable: true, type: 'number' },
      { field: 'status', header: 'Status', type: 'status' }
    ],
    pageSize: 10,
    showPagination: false,
    showSearch: false,
    striped: true
  };

  requirementsData = [
    { category: 'Multi-Tenancy', count: 7, critical: 3, high: 3, medium: 1, status: 'Complete' },
    { category: 'Multi-Channel', count: 5, critical: 2, high: 2, medium: 1, status: 'Complete' },
    { category: 'Multi-Language', count: 5, critical: 2, high: 2, medium: 1, status: 'Complete' },
    { category: 'Security', count: 8, critical: 5, high: 2, medium: 1, status: 'Complete' },
    { category: 'Licensing', count: 5, critical: 1, high: 3, medium: 1, status: 'Complete' },
    { category: 'Performance', count: 5, critical: 2, high: 2, medium: 1, status: 'Complete' },
    { category: 'Workflow/AI', count: 5, critical: 2, high: 2, medium: 1, status: 'Complete' },
    { category: 'Backup/Recovery', count: 5, critical: 2, high: 2, medium: 1, status: 'Complete' },
    { category: 'Integration', count: 5, critical: 2, high: 2, medium: 1, status: 'Complete' },
    { category: 'Notification Center', count: 12, critical: 4, high: 5, medium: 3, status: 'Complete' }
  ];

  useCasesConfig: GridConfig = {
    columns: [
      { field: 'module', header: 'Module', sortable: true },
      { field: 'total', header: 'Total', sortable: true, type: 'number' },
      { field: 'critical', header: 'Critical', type: 'number' },
      { field: 'high', header: 'High', type: 'number' },
      { field: 'medium', header: 'Medium', type: 'number' },
      { field: 'status', header: 'Status', type: 'status' }
    ],
    pageSize: 10,
    showPagination: false,
    showSearch: false,
    striped: true
  };

  useCasesData = [
    { module: 'Authentication', total: 7, critical: 3, high: 3, medium: 1, status: 'Complete' },
    { module: 'Tenant Management', total: 9, critical: 2, high: 5, medium: 2, status: 'Complete' },
    { module: 'User Management', total: 12, critical: 3, high: 6, medium: 3, status: 'Complete' },
    { module: 'Organization', total: 8, critical: 2, high: 4, medium: 2, status: 'Complete' },
    { module: 'Service Request', total: 10, critical: 5, high: 4, medium: 1, status: 'Complete' },
    { module: 'Workflow', total: 10, critical: 4, high: 5, medium: 1, status: 'Complete' },
    { module: 'File Management', total: 8, critical: 3, high: 4, medium: 1, status: 'Complete' },
    { module: 'Notification Center', total: 14, critical: 6, high: 5, medium: 3, status: 'Complete' },
    { module: 'Reporting', total: 8, critical: 2, high: 4, medium: 2, status: 'Complete' }
  ];

  decisionsConfig: GridConfig = {
    columns: [
      { field: 'id', header: 'ID', width: '100px' },
      { field: 'decision', header: 'Decision', sortable: true },
      { field: 'rationale', header: 'Rationale' },
      { field: 'status', header: 'Status', type: 'status', width: '120px' }
    ],
    pageSize: 10,
    showPagination: false,
    showSearch: false,
    striped: true
  };

  decisionsData = [
    { id: 'ADR-001', decision: 'Dual Database (PostgreSQL + JanusGraph)', rationale: 'CQRS pattern for performance', status: 'Approved' },
    { id: 'ADR-002', decision: 'Schema-per-Tenant Multi-tenancy', rationale: 'Balance isolation and efficiency', status: 'Approved' },
    { id: 'ADR-003', decision: '3-Tier DMZ Architecture', rationale: 'Government security compliance', status: 'Approved' },
    { id: 'ADR-004', decision: 'Apache Pulsar for Events', rationale: 'Native multi-tenancy support', status: 'Approved' },
    { id: 'ADR-005', decision: 'Open Source Only (MIT/Apache/BSD)', rationale: 'License compliance', status: 'Approved' },
    { id: 'ADR-006', decision: 'JanusGraph with Cassandra Backend', rationale: 'Distributed graph storage', status: 'Approved' },
    { id: 'ADR-007', decision: 'Custom Authentication Service', rationale: 'Full control, no Keycloak', status: 'Approved' }
  ];

  artifactsConfig: GridConfig = {
    columns: [
      { field: 'id', header: 'ID', width: '120px' },
      { field: 'name', header: 'Artifact', sortable: true },
      { field: 'phase', header: 'Phase', width: '100px' },
      { field: 'status', header: 'Status', type: 'status', width: '120px' },
      { field: 'progress', header: 'Progress', type: 'progress', width: '150px' }
    ],
    pageSize: 10,
    showPagination: true,
    showSearch: true,
    striped: true
  };

  designArtifacts = [
    { id: 'SAD-001', name: 'Solution Architecture Document', phase: 'Design', status: 'Complete', progress: 100 },
    { id: 'HLD-001', name: 'High-Level Design', phase: 'Design', status: 'Complete', progress: 100 },
    { id: 'DB-001', name: 'Database Design', phase: 'Design', status: 'Complete', progress: 100 },
    { id: 'API-001', name: 'OpenAPI Specification', phase: 'Design', status: 'Complete', progress: 100 },
    { id: 'SEC-001', name: 'Security Architecture', phase: 'Design', status: 'Complete', progress: 100 },
    { id: 'LLD-AUTH', name: 'LLD: Auth Service', phase: 'Design', status: 'Pending', progress: 0 },
    { id: 'LLD-TENANT', name: 'LLD: Tenant Service', phase: 'Design', status: 'Pending', progress: 0 },
    { id: 'LLD-GRAPH', name: 'LLD: Graph Service', phase: 'Design', status: 'Pending', progress: 0 },
    { id: 'UI-001', name: 'UI/UX Design System', phase: 'Design', status: 'Pending', progress: 0 },
    { id: 'BRD-001', name: 'Business Requirements', phase: 'Reqs', status: 'Complete', progress: 100 },
    { id: 'FRS-001', name: 'Functional Requirements', phase: 'Reqs', status: 'Complete', progress: 100 },
    { id: 'NFR-001', name: 'Security Requirements', phase: 'Reqs', status: 'Complete', progress: 100 },
    { id: 'NFR-002', name: 'Performance Requirements', phase: 'Reqs', status: 'Complete', progress: 100 },
    { id: 'UC-001', name: 'Use Case Diagrams', phase: 'Reqs', status: 'Complete', progress: 100 },
    { id: 'UC-002', name: 'Use Case Descriptions', phase: 'Reqs', status: 'Complete', progress: 100 }
  ];

  ngOnInit(): void {}
}
