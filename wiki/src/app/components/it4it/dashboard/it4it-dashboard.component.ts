import { Component, OnInit, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';
import { StatsCardComponent } from '../../stats-card/stats-card.component';

interface ValueStreamCard {
  id: string;
  name: string;
  fullName: string;
  description: string;
  icon: string;
  color: string;
  entities: EntityInfo[];
  totalCount: number;
  activeCount: number;
}

interface EntityInfo {
  name: string;
  route: string;
  count: number;
  icon: string;
}

@Component({
  selector: 'app-it4it-dashboard',
  standalone: true,
  imports: [CommonModule, StatsCardComponent],
  template: `
    <div class="it4it-dashboard">
      <div class="dashboard-header">
        <h1>IT4IT Digital Product Dashboard</h1>
        <p class="subtitle">Comprehensive IT Value Chain Management</p>
      </div>

      <!-- Summary Stats -->
      <div class="summary-stats">
        <app-stats-card
          icon="📊"
          [value]="totalEntities"
          label="Total Data Objects"
          subtitle="Across all value streams"
          color="#054239"
        />
        <app-stats-card
          icon="🔄"
          [value]="valueStreams.length"
          label="Value Streams"
          subtitle="IT4IT Reference Architecture"
          color="#3b82f6"
        />
        <app-stats-card
          icon="✅"
          [value]="activeItems"
          label="Active Items"
          subtitle="Currently in progress"
          color="#22c55e"
        />
        <app-stats-card
          icon="⚡"
          [value]="recentActivity"
          label="Recent Updates"
          subtitle="Last 24 hours"
          color="#f59e0b"
        />
      </div>

      <!-- Value Stream Cards -->
      <div class="value-streams-grid">
        @for (vs of valueStreams; track vs.id) {
          <div class="value-stream-card" [style.borderTopColor]="vs.color">
            <div class="vs-header">
              <div class="vs-icon" [style.backgroundColor]="vs.color + '15'" [style.color]="vs.color">
                {{ vs.icon }}
              </div>
              <div class="vs-info">
                <h3>{{ vs.name }}</h3>
                <span class="vs-full-name">{{ vs.fullName }}</span>
              </div>
              <div class="vs-count" [style.backgroundColor]="vs.color" [style.color]="'white'">
                {{ vs.totalCount }}
              </div>
            </div>
            <p class="vs-description">{{ vs.description }}</p>
            <div class="entities-list">
              @for (entity of vs.entities; track entity.name) {
                <a (click)="navigate(entity.route)" class="entity-item">
                  <span class="entity-icon">{{ entity.icon }}</span>
                  <span class="entity-name">{{ entity.name }}</span>
                  <span class="entity-count" [style.color]="vs.color">{{ entity.count }}</span>
                </a>
              }
            </div>
            <div class="vs-footer">
              <a (click)="navigate('it4it/' + vs.id)" class="view-all-link" [style.color]="vs.color">
                View All {{ vs.name }} →
              </a>
            </div>
          </div>
        }
      </div>

      <!-- Lifecycle Pipeline -->
      <div class="lifecycle-section">
        <h2>Product Lifecycle Pipeline</h2>
        <div class="pipeline">
          @for (stage of pipelineStages; track stage.name; let i = $index) {
            <div class="pipeline-stage" [style.borderColor]="stage.color">
              <div class="stage-icon" [style.backgroundColor]="stage.color">{{ stage.icon }}</div>
              <div class="stage-info">
                <span class="stage-name">{{ stage.name }}</span>
                <span class="stage-count">{{ stage.count }} items</span>
              </div>
              @if (i < pipelineStages.length - 1) {
                <div class="stage-arrow">→</div>
              }
            </div>
          }
        </div>
      </div>

      <!-- Quick Actions -->
      <div class="quick-actions">
        <h2>Quick Actions</h2>
        <div class="actions-grid">
          <button class="action-btn" (click)="createNew('incident')">
            <span class="action-icon">🚨</span>
            <span>New Incident</span>
          </button>
          <button class="action-btn" (click)="createNew('change')">
            <span class="action-icon">🔄</span>
            <span>New Change</span>
          </button>
          <button class="action-btn" (click)="createNew('requirement')">
            <span class="action-icon">📋</span>
            <span>New Requirement</span>
          </button>
          <button class="action-btn" (click)="createNew('release')">
            <span class="action-icon">🚀</span>
            <span>New Release</span>
          </button>
        </div>
      </div>
    </div>
  `,
  styles: [`
    .it4it-dashboard {
      padding: 1.5rem;
      max-width: 1600px;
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

    .summary-stats {
      display: grid;
      grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
      gap: 1.25rem;
      margin-bottom: 2rem;
    }

    .value-streams-grid {
      display: grid;
      grid-template-columns: repeat(auto-fit, minmax(380px, 1fr));
      gap: 1.5rem;
      margin-bottom: 2rem;
    }

    .value-stream-card {
      background: var(--surface-card, #ffffff);
      border-radius: 12px;
      padding: 1.5rem;
      box-shadow: 0 2px 8px rgba(0,0,0,0.08);
      border-top: 4px solid;
      transition: transform 0.2s, box-shadow 0.2s;
    }

    .value-stream-card:hover {
      transform: translateY(-2px);
      box-shadow: 0 4px 16px rgba(0,0,0,0.12);
    }

    .vs-header {
      display: flex;
      align-items: center;
      gap: 1rem;
      margin-bottom: 1rem;
    }

    .vs-icon {
      width: 48px;
      height: 48px;
      border-radius: 12px;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 1.5rem;
    }

    .vs-info {
      flex: 1;
    }

    .vs-info h3 {
      margin: 0;
      font-size: 1.25rem;
      color: var(--text-primary, #1f2937);
    }

    .vs-full-name {
      font-size: 0.8rem;
      color: var(--text-secondary, #6b7280);
    }

    .vs-count {
      font-size: 1.25rem;
      font-weight: 700;
      padding: 0.5rem 1rem;
      border-radius: 8px;
    }

    .vs-description {
      color: var(--text-secondary, #6b7280);
      font-size: 0.9rem;
      margin-bottom: 1rem;
      line-height: 1.5;
    }

    .entities-list {
      display: flex;
      flex-direction: column;
      gap: 0.5rem;
      max-height: 200px;
      overflow-y: auto;
      margin-bottom: 1rem;
    }

    .entity-item {
      display: flex;
      align-items: center;
      gap: 0.75rem;
      padding: 0.5rem 0.75rem;
      border-radius: 6px;
      text-decoration: none;
      color: var(--text-primary, #1f2937);
      transition: background 0.15s;
      cursor: pointer;
    }

    .entity-item:hover {
      background: var(--surface-hover, #f3f4f6);
    }

    .entity-icon {
      font-size: 1rem;
    }

    .entity-name {
      flex: 1;
      font-size: 0.9rem;
    }

    .entity-count {
      font-weight: 600;
      font-size: 0.85rem;
    }

    .vs-footer {
      padding-top: 0.75rem;
      border-top: 1px solid var(--border-color, #e5e7eb);
    }

    .view-all-link {
      font-size: 0.9rem;
      font-weight: 500;
      text-decoration: none;
      transition: opacity 0.15s;
      cursor: pointer;
    }

    .view-all-link:hover {
      opacity: 0.8;
    }

    .lifecycle-section {
      background: var(--surface-card, #ffffff);
      border-radius: 12px;
      padding: 1.5rem;
      box-shadow: 0 2px 8px rgba(0,0,0,0.08);
      margin-bottom: 2rem;
    }

    .lifecycle-section h2 {
      margin: 0 0 1.5rem 0;
      font-size: 1.25rem;
      color: var(--text-primary, #1f2937);
    }

    .pipeline {
      display: flex;
      align-items: center;
      justify-content: space-between;
      gap: 0.5rem;
      overflow-x: auto;
      padding: 0.5rem 0;
    }

    .pipeline-stage {
      display: flex;
      align-items: center;
      gap: 0.75rem;
      padding: 1rem 1.25rem;
      background: var(--surface-ground, #f9fafb);
      border-radius: 10px;
      border: 2px solid;
      flex: 1;
      min-width: 180px;
    }

    .stage-icon {
      width: 40px;
      height: 40px;
      border-radius: 50%;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 1.25rem;
      color: white;
    }

    .stage-info {
      display: flex;
      flex-direction: column;
    }

    .stage-name {
      font-weight: 600;
      font-size: 0.95rem;
      color: var(--text-primary, #1f2937);
    }

    .stage-count {
      font-size: 0.8rem;
      color: var(--text-secondary, #6b7280);
    }

    .stage-arrow {
      font-size: 1.5rem;
      color: var(--text-muted, #9ca3af);
      margin-left: auto;
    }

    .quick-actions {
      background: var(--surface-card, #ffffff);
      border-radius: 12px;
      padding: 1.5rem;
      box-shadow: 0 2px 8px rgba(0,0,0,0.08);
    }

    .quick-actions h2 {
      margin: 0 0 1rem 0;
      font-size: 1.25rem;
      color: var(--text-primary, #1f2937);
    }

    .actions-grid {
      display: flex;
      gap: 1rem;
      flex-wrap: wrap;
    }

    .action-btn {
      display: flex;
      align-items: center;
      gap: 0.5rem;
      padding: 0.75rem 1.25rem;
      background: var(--primary-color, #054239);
      color: white;
      border: none;
      border-radius: 8px;
      font-size: 0.9rem;
      cursor: pointer;
      transition: background 0.15s, transform 0.1s;
    }

    .action-btn:hover {
      background: var(--primary-hover, #065f46);
      transform: translateY(-1px);
    }

    .action-icon {
      font-size: 1.1rem;
    }

    @media (max-width: 900px) {
      .value-streams-grid {
        grid-template-columns: 1fr;
      }

      .pipeline {
        flex-direction: column;
        align-items: stretch;
      }

      .stage-arrow {
        transform: rotate(90deg);
        margin: 0.5rem auto;
      }
    }

    @media (max-width: 600px) {
      .it4it-dashboard {
        padding: 1rem;
      }

      .summary-stats {
        grid-template-columns: 1fr 1fr;
      }

      .actions-grid {
        flex-direction: column;
      }

      .action-btn {
        justify-content: center;
      }
    }
  `]
})
export class It4itDashboardComponent implements OnInit {
  @Output() navigateTo = new EventEmitter<string>();

  totalEntities = 46;
  activeItems = 127;
  recentActivity = 23;

  valueStreams: ValueStreamCard[] = [
    {
      id: 's2p',
      name: 'S2P',
      fullName: 'Strategy to Portfolio',
      description: 'Transform business strategy into IT portfolio with initiatives, demands, and proposals.',
      icon: '🎯',
      color: '#3b82f6',
      totalCount: 12,
      activeCount: 8,
      entities: [
        { name: 'Strategies', route: '/it4it/s2p/strategies', count: 5, icon: '🎯' },
        { name: 'Initiatives', route: '/it4it/s2p/initiatives', count: 12, icon: '💡' },
        { name: 'Demands', route: '/it4it/s2p/demands', count: 8, icon: '📥' },
        { name: 'Proposals', route: '/it4it/s2p/proposals', count: 6, icon: '📝' },
        { name: 'Policies', route: '/it4it/s2p/policies', count: 4, icon: '📜' },
        { name: 'Portfolios', route: '/it4it/s2p/portfolios', count: 3, icon: '📊' },
      ]
    },
    {
      id: 'r2d',
      name: 'R2D',
      fullName: 'Requirement to Deploy',
      description: 'Transform requirements into deployed digital products through build and release.',
      icon: '🚀',
      color: '#22c55e',
      totalCount: 15,
      activeCount: 24,
      entities: [
        { name: 'Requirements', route: '/it4it/r2d/requirements', count: 18, icon: '📋' },
        { name: 'Builds', route: '/it4it/r2d/builds', count: 45, icon: '🔨' },
        { name: 'Releases', route: '/it4it/r2d/releases', count: 12, icon: '📦' },
        { name: 'Deployments', route: '/it4it/r2d/deployments', count: 34, icon: '🚀' },
        { name: 'Digital Products', route: '/it4it/r2d/digital-products', count: 8, icon: '💻' },
        { name: 'Defects', route: '/it4it/r2d/defects', count: 23, icon: '🐛' },
      ]
    },
    {
      id: 'r2f',
      name: 'R2F',
      fullName: 'Request to Fulfill',
      description: 'Fulfill service requests from consumers through catalog and subscription management.',
      icon: '🛒',
      color: '#8b5cf6',
      totalCount: 10,
      activeCount: 45,
      entities: [
        { name: 'Service Catalogs', route: '/it4it/r2f/catalogs', count: 3, icon: '📚' },
        { name: 'Catalog Entries', route: '/it4it/r2f/entries', count: 42, icon: '📄' },
        { name: 'Subscriptions', route: '/it4it/r2f/subscriptions', count: 156, icon: '🔔' },
        { name: 'Orders', route: '/it4it/r2f/orders', count: 89, icon: '🛒' },
        { name: 'Entitlements', route: '/it4it/r2f/entitlements', count: 234, icon: '🔑' },
        { name: 'Usage Records', route: '/it4it/r2f/usage', count: 1250, icon: '📈' },
      ]
    },
    {
      id: 'd2c',
      name: 'D2C',
      fullName: 'Detect to Correct',
      description: 'Detect and correct operational issues through incident, problem, and change management.',
      icon: '🔧',
      color: '#ef4444',
      totalCount: 9,
      activeCount: 15,
      entities: [
        { name: 'Events', route: '/it4it/d2c/events', count: 523, icon: '⚡' },
        { name: 'Incidents', route: '/it4it/d2c/incidents', count: 12, icon: '🚨' },
        { name: 'Problems', route: '/it4it/d2c/problems', count: 5, icon: '🔍' },
        { name: 'Changes', route: '/it4it/d2c/changes', count: 8, icon: '🔄' },
        { name: 'Known Errors', route: '/it4it/d2c/known-errors', count: 14, icon: '⚠️' },
        { name: 'Configuration Items', route: '/it4it/d2c/config-items', count: 89, icon: '⚙️' },
      ]
    }
  ];

  pipelineStages = [
    { name: 'Strategy', icon: '🎯', count: 5, color: '#3b82f6' },
    { name: 'Design', icon: '✏️', count: 12, color: '#8b5cf6' },
    { name: 'Build', icon: '🔨', count: 8, color: '#f59e0b' },
    { name: 'Deploy', icon: '🚀', count: 3, color: '#22c55e' },
    { name: 'Operate', icon: '⚙️', count: 15, color: '#06b6d4' }
  ];

  ngOnInit(): void {
    // Load real data from services in a real implementation
  }

  navigate(path: string): void {
    // Remove leading slash if present for wiki navigation system
    const cleanPath = path.startsWith('/') ? path.substring(1) : path;
    this.navigateTo.emit(cleanPath);
  }

  createNew(type: string): void {
    const typeRoutes: Record<string, string> = {
      'incident': 'it4it/d2c/incidents',
      'change': 'it4it/d2c/changes',
      'requirement': 'it4it/r2d/requirements',
      'release': 'it4it/r2d/releases'
    };
    if (typeRoutes[type]) {
      this.navigate(typeRoutes[type]);
    }
  }
}
