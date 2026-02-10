import { Component, OnInit, OnChanges, SimpleChanges, Input, Output, EventEmitter, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ActivatedRoute } from '@angular/router';
import { StatsCardComponent } from '../../stats-card/stats-card.component';

interface EntityConfig {
  name: string;
  pluralName: string;
  route: string;
  icon: string;
  description: string;
}

interface ValueStreamConfig {
  id: string;
  name: string;
  fullName: string;
  description: string;
  icon: string;
  color: string;
  entities: EntityConfig[];
}

@Component({
  selector: 'app-value-stream',
  standalone: true,
  imports: [CommonModule, StatsCardComponent],
  template: `
    <div class="value-stream-page" *ngIf="config">
      <div class="page-header" [style.borderLeftColor]="config.color">
        <div class="header-icon" [style.backgroundColor]="config.color + '15'" [style.color]="config.color">
          {{ config.icon }}
        </div>
        <div class="header-info">
          <h1>{{ config.fullName }}</h1>
          <p class="description">{{ config.description }}</p>
        </div>
      </div>

      <!-- Stats Overview -->
      <div class="stats-row">
        <app-stats-card
          icon="📊"
          [value]="config.entities.length"
          label="Data Objects"
          subtitle="In this value stream"
          [color]="config.color"
        />
        <app-stats-card
          icon="✅"
          [value]="activeCount"
          label="Active Items"
          subtitle="Currently managed"
          color="#22c55e"
        />
        <app-stats-card
          icon="📈"
          [value]="recentCount"
          label="Recent Updates"
          subtitle="Last 7 days"
          color="#f59e0b"
        />
      </div>

      <!-- Entities Grid -->
      <div class="entities-section">
        <h2>Data Objects</h2>
        <div class="entities-grid">
          @for (entity of config.entities; track entity.name) {
            <a (click)="navigate(entity.route)" class="entity-card">
              <div class="entity-icon" [style.backgroundColor]="config.color + '15'" [style.color]="config.color">
                {{ entity.icon }}
              </div>
              <div class="entity-info">
                <h3>{{ entity.pluralName }}</h3>
                <p>{{ entity.description }}</p>
              </div>
              <div class="entity-arrow" [style.color]="config.color">→</div>
            </a>
          }
        </div>
      </div>
    </div>
  `,
  styles: [`
    .value-stream-page {
      padding: 1.5rem;
      max-width: 1400px;
      margin: 0 auto;
    }

    .page-header {
      display: flex;
      align-items: flex-start;
      gap: 1.5rem;
      padding: 1.5rem;
      background: var(--surface-card, #ffffff);
      border-radius: 12px;
      border-left: 4px solid;
      margin-bottom: 2rem;
      box-shadow: 0 2px 8px rgba(0,0,0,0.08);
    }

    .header-icon {
      width: 64px;
      height: 64px;
      border-radius: 16px;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 2rem;
      flex-shrink: 0;
    }

    .header-info h1 {
      margin: 0 0 0.5rem 0;
      font-size: 1.75rem;
      color: var(--text-primary, #1f2937);
    }

    .description {
      margin: 0;
      color: var(--text-secondary, #6b7280);
      font-size: 1rem;
      line-height: 1.5;
    }

    .stats-row {
      display: grid;
      grid-template-columns: repeat(auto-fit, minmax(240px, 1fr));
      gap: 1.25rem;
      margin-bottom: 2rem;
    }

    .entities-section h2 {
      margin: 0 0 1.25rem 0;
      font-size: 1.25rem;
      color: var(--text-primary, #1f2937);
    }

    .entities-grid {
      display: grid;
      grid-template-columns: repeat(auto-fill, minmax(320px, 1fr));
      gap: 1rem;
    }

    .entity-card {
      display: flex;
      align-items: center;
      gap: 1rem;
      padding: 1.25rem;
      background: var(--surface-card, #ffffff);
      border-radius: 10px;
      box-shadow: 0 2px 6px rgba(0,0,0,0.06);
      text-decoration: none;
      transition: transform 0.15s, box-shadow 0.15s;
    }

    .entity-card:hover {
      transform: translateY(-2px);
      box-shadow: 0 4px 12px rgba(0,0,0,0.1);
    }

    .entity-icon {
      width: 48px;
      height: 48px;
      border-radius: 12px;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 1.5rem;
      flex-shrink: 0;
    }

    .entity-info {
      flex: 1;
    }

    .entity-info h3 {
      margin: 0 0 0.25rem 0;
      font-size: 1rem;
      color: var(--text-primary, #1f2937);
    }

    .entity-info p {
      margin: 0;
      font-size: 0.85rem;
      color: var(--text-secondary, #6b7280);
      line-height: 1.4;
    }

    .entity-arrow {
      font-size: 1.25rem;
      font-weight: 600;
      opacity: 0;
      transition: opacity 0.15s, transform 0.15s;
    }

    .entity-card:hover .entity-arrow {
      opacity: 1;
      transform: translateX(4px);
    }

    @media (max-width: 600px) {
      .page-header {
        flex-direction: column;
        align-items: center;
        text-align: center;
      }

      .entities-grid {
        grid-template-columns: 1fr;
      }
    }
  `]
})
export class ValueStreamComponent implements OnInit, OnChanges {
  private route = inject(ActivatedRoute);

  @Input() valueStream: string = '';
  @Output() navigateTo = new EventEmitter<string>();

  config: ValueStreamConfig | null = null;
  activeCount = 0;
  recentCount = 0;

  private valueStreamConfigs: Record<string, ValueStreamConfig> = {
    's2p': {
      id: 's2p',
      name: 'S2P',
      fullName: 'Strategy to Portfolio',
      description: 'Transform business strategy into IT portfolio. Manage strategic initiatives, demands, proposals, and service portfolios to align IT investments with business goals.',
      icon: '🎯',
      color: '#3b82f6',
      entities: [
        { name: 'Strategy', pluralName: 'Strategies', route: '/it4it/s2p/strategies', icon: '🎯', description: 'Enterprise IT strategies and vision' },
        { name: 'Initiative', pluralName: 'Initiatives', route: '/it4it/s2p/initiatives', icon: '💡', description: 'Strategic initiatives and programs' },
        { name: 'Demand', pluralName: 'Demands', route: '/it4it/s2p/demands', icon: '📥', description: 'Business demands and requests' },
        { name: 'Proposal', pluralName: 'Proposals', route: '/it4it/s2p/proposals', icon: '📝', description: 'Project proposals and business cases' },
        { name: 'Policy', pluralName: 'Policies', route: '/it4it/s2p/policies', icon: '📜', description: 'Governance policies and standards' },
        { name: 'ServicePortfolio', pluralName: 'Service Portfolios', route: '/it4it/s2p/portfolios', icon: '📊', description: 'Portfolio of IT services' },
        { name: 'ConceptualService', pluralName: 'Conceptual Services', route: '/it4it/s2p/conceptual-services', icon: '💭', description: 'Service blueprints and designs' },
        { name: 'ServiceContract', pluralName: 'Service Contracts', route: '/it4it/s2p/contracts', icon: '📄', description: 'Service level agreements' },
        { name: 'Budget', pluralName: 'Budgets', route: '/it4it/s2p/budgets', icon: '💰', description: 'Financial allocations' },
        { name: 'Project', pluralName: 'Projects', route: '/it4it/s2p/projects', icon: '📁', description: 'Delivery projects' },
        { name: 'Stakeholder', pluralName: 'Stakeholders', route: '/it4it/s2p/stakeholders', icon: '👥', description: 'Key stakeholders' },
        { name: 'BusinessCase', pluralName: 'Business Cases', route: '/it4it/s2p/business-cases', icon: '💼', description: 'Value justifications' }
      ]
    },
    'r2d': {
      id: 'r2d',
      name: 'R2D',
      fullName: 'Requirement to Deploy',
      description: 'Transform requirements into deployed digital products. Manage the full software delivery lifecycle from requirements through build, test, and deployment.',
      icon: '🚀',
      color: '#22c55e',
      entities: [
        { name: 'Requirement', pluralName: 'Requirements', route: '/it4it/r2d/requirements', icon: '📋', description: 'Functional and non-functional requirements' },
        { name: 'RequirementItem', pluralName: 'Requirement Items', route: '/it4it/r2d/requirement-items', icon: '📌', description: 'Individual requirement details' },
        { name: 'DesignSpecification', pluralName: 'Design Specs', route: '/it4it/r2d/design-specs', icon: '✏️', description: 'Design documents and specifications' },
        { name: 'SourceCode', pluralName: 'Source Code', route: '/it4it/r2d/source-code', icon: '💻', description: 'Code repositories and artifacts' },
        { name: 'Build', pluralName: 'Builds', route: '/it4it/r2d/builds', icon: '🔨', description: 'Build outputs and artifacts' },
        { name: 'Release', pluralName: 'Releases', route: '/it4it/r2d/releases', icon: '📦', description: 'Release packages and versions' },
        { name: 'Deployment', pluralName: 'Deployments', route: '/it4it/r2d/deployments', icon: '🚀', description: 'Deployment records' },
        { name: 'ServiceRelease', pluralName: 'Service Releases', route: '/it4it/r2d/service-releases', icon: '🎯', description: 'Production releases' },
        { name: 'LogicalService', pluralName: 'Logical Services', route: '/it4it/r2d/logical-services', icon: '🔧', description: 'Deployed services' },
        { name: 'ServiceInstance', pluralName: 'Service Instances', route: '/it4it/r2d/service-instances', icon: '⚙️', description: 'Running instances' },
        { name: 'DigitalProduct', pluralName: 'Digital Products', route: '/it4it/r2d/digital-products', icon: '💻', description: 'Complete digital products' },
        { name: 'TestCase', pluralName: 'Test Cases', route: '/it4it/r2d/test-cases', icon: '🧪', description: 'Test definitions' },
        { name: 'TestExecution', pluralName: 'Test Executions', route: '/it4it/r2d/test-executions', icon: '▶️', description: 'Test run results' },
        { name: 'Defect', pluralName: 'Defects', route: '/it4it/r2d/defects', icon: '🐛', description: 'Bug and issue tracking' },
        { name: 'Environment', pluralName: 'Environments', route: '/it4it/r2d/environments', icon: '🌐', description: 'Deployment targets' }
      ]
    },
    'r2f': {
      id: 'r2f',
      name: 'R2F',
      fullName: 'Request to Fulfill',
      description: 'Fulfill service requests from consumers. Manage service catalogs, subscriptions, orders, and entitlements to deliver IT services efficiently.',
      icon: '🛒',
      color: '#8b5cf6',
      entities: [
        { name: 'ServiceCatalog', pluralName: 'Service Catalogs', route: '/it4it/r2f/catalogs', icon: '📚', description: 'Published service catalogs' },
        { name: 'CatalogEntry', pluralName: 'Catalog Entries', route: '/it4it/r2f/entries', icon: '📄', description: 'Catalog items and offerings' },
        { name: 'Offer', pluralName: 'Offers', route: '/it4it/r2f/offers', icon: '🏷️', description: 'Service offerings and pricing' },
        { name: 'Subscription', pluralName: 'Subscriptions', route: '/it4it/r2f/subscriptions', icon: '🔔', description: 'Active subscriptions' },
        { name: 'FulfillmentRequest', pluralName: 'Fulfillment Requests', route: '/it4it/r2f/requests', icon: '📨', description: 'Service requests' },
        { name: 'Order', pluralName: 'Orders', route: '/it4it/r2f/orders', icon: '🛒', description: 'Fulfillment orders' },
        { name: 'OrderItem', pluralName: 'Order Items', route: '/it4it/r2f/order-items', icon: '📦', description: 'Order line items' },
        { name: 'ShoppingCart', pluralName: 'Shopping Carts', route: '/it4it/r2f/carts', icon: '🛍️', description: 'Cart management' },
        { name: 'Entitlement', pluralName: 'Entitlements', route: '/it4it/r2f/entitlements', icon: '🔑', description: 'Access rights and licenses' },
        { name: 'UsageRecord', pluralName: 'Usage Records', route: '/it4it/r2f/usage', icon: '📈', description: 'Consumption data' }
      ]
    },
    'd2c': {
      id: 'd2c',
      name: 'D2C',
      fullName: 'Detect to Correct',
      description: 'Detect and correct operational issues. Manage events, incidents, problems, and changes to maintain service quality and availability.',
      icon: '🔧',
      color: '#ef4444',
      entities: [
        { name: 'Event', pluralName: 'Events', route: '/it4it/d2c/events', icon: '⚡', description: 'System events and alerts' },
        { name: 'Incident', pluralName: 'Incidents', route: '/it4it/d2c/incidents', icon: '🚨', description: 'Service incidents' },
        { name: 'Problem', pluralName: 'Problems', route: '/it4it/d2c/problems', icon: '🔍', description: 'Root cause analysis' },
        { name: 'KnownError', pluralName: 'Known Errors', route: '/it4it/d2c/known-errors', icon: '⚠️', description: 'Documented errors' },
        { name: 'Change', pluralName: 'Changes', route: '/it4it/d2c/changes', icon: '🔄', description: 'Change requests' },
        { name: 'ChangeTask', pluralName: 'Change Tasks', route: '/it4it/d2c/change-tasks', icon: '✅', description: 'Change activities' },
        { name: 'ConfigurationItem', pluralName: 'Configuration Items', route: '/it4it/d2c/config-items', icon: '⚙️', description: 'CMDB items' },
        { name: 'Runbook', pluralName: 'Runbooks', route: '/it4it/d2c/runbooks', icon: '📖', description: 'Operational guides' },
        { name: 'Workaround', pluralName: 'Workarounds', route: '/it4it/d2c/workarounds', icon: '🔀', description: 'Temporary fixes' }
      ]
    }
  };

  ngOnInit(): void {
    // Check if valueStream is provided as input first
    if (this.valueStream && this.valueStreamConfigs[this.valueStream]) {
      this.config = this.valueStreamConfigs[this.valueStream];
      this.loadStats();
    } else {
      // Fall back to route params for router-based navigation
      this.route.paramMap.subscribe(params => {
        const streamId = params.get('streamId');
        if (streamId && this.valueStreamConfigs[streamId]) {
          this.config = this.valueStreamConfigs[streamId];
          this.loadStats();
        }
      });
    }
  }

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['valueStream'] && this.valueStream && this.valueStreamConfigs[this.valueStream]) {
      this.config = this.valueStreamConfigs[this.valueStream];
      this.loadStats();
    }
  }

  private loadStats(): void {
    // Mock data - replace with real service calls
    this.activeCount = Math.floor(Math.random() * 100) + 20;
    this.recentCount = Math.floor(Math.random() * 30) + 5;
  }

  navigate(path: string): void {
    // Remove leading slash if present for wiki navigation system
    const cleanPath = path.startsWith('/') ? path.substring(1) : path;
    this.navigateTo.emit(cleanPath);
  }
}
