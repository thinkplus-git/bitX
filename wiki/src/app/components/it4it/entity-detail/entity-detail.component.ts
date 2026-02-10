import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';

export interface EntityField {
  key: string;
  label: string;
  type?: 'text' | 'date' | 'status' | 'badge' | 'number' | 'textarea' | 'link' | 'list';
  section?: string;
}

@Component({
  selector: 'app-entity-detail',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="entity-detail">
      <div class="detail-header">
        <button class="back-btn" (click)="onBack.emit()">
          <span>←</span> Back to {{ listTitle }}
        </button>
        <div class="header-actions">
          <button class="btn-secondary" (click)="onEdit.emit(entity)">
            ✏️ Edit
          </button>
          <button class="btn-danger" (click)="onDelete.emit(entity)">
            🗑️ Delete
          </button>
        </div>
      </div>

      <div class="detail-content" *ngIf="entity">
        <div class="entity-title-section">
          <div class="entity-icon" [style.backgroundColor]="iconBgColor" [style.color]="iconColor">
            {{ icon }}
          </div>
          <div class="entity-title-info">
            <h1>{{ entity[titleField] || 'Untitled' }}</h1>
            <div class="entity-meta">
              <span class="entity-id">ID: {{ entity.id }}</span>
              <span class="status-badge" *ngIf="entity.status" [class]="'status-' + entity.status?.toLowerCase()">
                {{ entity.status }}
              </span>
            </div>
          </div>
        </div>

        <div class="detail-sections">
          @for (section of getSections(); track section) {
            <div class="detail-section">
              <h3 class="section-title">{{ section || 'General Information' }}</h3>
              <div class="fields-grid">
                @for (field of getFieldsForSection(section); track field.key) {
                  <div class="field" [class.full-width]="field.type === 'textarea' || field.type === 'list'">
                    <label>{{ field.label }}</label>
                    <div class="field-value">
                      @switch (field.type) {
                        @case ('status') {
                          <span class="status-badge" [class]="'status-' + getStatusClass(entity[field.key])">
                            {{ entity[field.key] || '-' }}
                          </span>
                        }
                        @case ('badge') {
                          <span class="badge" [style.backgroundColor]="getBadgeColor(entity[field.key])">
                            {{ entity[field.key] || '-' }}
                          </span>
                        }
                        @case ('date') {
                          {{ formatDate(entity[field.key]) }}
                        }
                        @case ('number') {
                          {{ entity[field.key] | number }}
                        }
                        @case ('textarea') {
                          <p class="text-block">{{ entity[field.key] || '-' }}</p>
                        }
                        @case ('link') {
                          <a [href]="entity[field.key]" target="_blank" class="link">
                            {{ entity[field.key] || '-' }}
                          </a>
                        }
                        @case ('list') {
                          <ul class="value-list" *ngIf="entity[field.key]?.length > 0">
                            @for (item of entity[field.key]; track item) {
                              <li>{{ item }}</li>
                            }
                          </ul>
                          <span *ngIf="!entity[field.key]?.length">-</span>
                        }
                        @default {
                          {{ entity[field.key] || '-' }}
                        }
                      }
                    </div>
                  </div>
                }
              </div>
            </div>
          }
        </div>

        <div class="audit-section" *ngIf="entity.createdAt || entity.updatedAt">
          <h3 class="section-title">Audit Information</h3>
          <div class="audit-info">
            <div class="audit-item" *ngIf="entity.createdAt">
              <span class="audit-label">Created:</span>
              <span>{{ formatDateTime(entity.createdAt) }}</span>
              <span *ngIf="entity.createdBy"> by {{ entity.createdBy }}</span>
            </div>
            <div class="audit-item" *ngIf="entity.updatedAt">
              <span class="audit-label">Updated:</span>
              <span>{{ formatDateTime(entity.updatedAt) }}</span>
              <span *ngIf="entity.updatedBy"> by {{ entity.updatedBy }}</span>
            </div>
          </div>
        </div>
      </div>

      <div class="loading-state" *ngIf="loading">
        <div class="loading-spinner"></div>
        Loading...
      </div>

      <div class="error-state" *ngIf="error">
        <span class="error-icon">⚠️</span>
        <p>{{ error }}</p>
        <button class="btn-secondary" (click)="onRetry.emit()">Retry</button>
      </div>
    </div>
  `,
  styles: [`
    .entity-detail {
      padding: 1.5rem;
      max-width: 1200px;
      margin: 0 auto;
    }

    .detail-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 1.5rem;
    }

    .back-btn {
      display: flex;
      align-items: center;
      gap: 0.5rem;
      padding: 0.5rem 1rem;
      background: transparent;
      border: 1px solid var(--border-color, #e5e7eb);
      border-radius: 6px;
      cursor: pointer;
      font-size: 0.9rem;
      color: var(--text-secondary, #6b7280);
      transition: background 0.15s;
    }

    .back-btn:hover {
      background: var(--surface-hover, #f3f4f6);
    }

    .header-actions {
      display: flex;
      gap: 0.75rem;
    }

    .btn-secondary {
      padding: 0.5rem 1rem;
      background: var(--surface-card, #fff);
      border: 1px solid var(--border-color, #e5e7eb);
      border-radius: 6px;
      cursor: pointer;
      font-size: 0.9rem;
      transition: background 0.15s;
    }

    .btn-secondary:hover {
      background: var(--surface-hover, #f3f4f6);
    }

    .btn-danger {
      padding: 0.5rem 1rem;
      background: #fee2e2;
      border: 1px solid #fecaca;
      border-radius: 6px;
      cursor: pointer;
      font-size: 0.9rem;
      color: #991b1b;
      transition: background 0.15s;
    }

    .btn-danger:hover {
      background: #fecaca;
    }

    .detail-content {
      background: var(--surface-card, #fff);
      border-radius: 12px;
      box-shadow: 0 2px 8px rgba(0,0,0,0.08);
      overflow: hidden;
    }

    .entity-title-section {
      display: flex;
      align-items: center;
      gap: 1.25rem;
      padding: 1.5rem;
      border-bottom: 1px solid var(--border-color, #e5e7eb);
    }

    .entity-icon {
      width: 64px;
      height: 64px;
      border-radius: 16px;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 2rem;
      flex-shrink: 0;
    }

    .entity-title-info h1 {
      margin: 0 0 0.5rem 0;
      font-size: 1.5rem;
      color: var(--text-primary, #1f2937);
    }

    .entity-meta {
      display: flex;
      align-items: center;
      gap: 1rem;
    }

    .entity-id {
      font-size: 0.85rem;
      color: var(--text-secondary, #6b7280);
      font-family: monospace;
    }

    .status-badge {
      display: inline-block;
      padding: 0.25rem 0.75rem;
      border-radius: 20px;
      font-size: 0.8rem;
      font-weight: 500;
    }

    .status-active, .status-open, .status-approved {
      background: #dcfce7;
      color: #166534;
    }

    .status-inactive, .status-closed, .status-rejected {
      background: #fee2e2;
      color: #991b1b;
    }

    .status-pending, .status-draft, .status-in_progress {
      background: #fef3c7;
      color: #92400e;
    }

    .detail-sections {
      padding: 1.5rem;
    }

    .detail-section {
      margin-bottom: 2rem;
    }

    .detail-section:last-child {
      margin-bottom: 0;
    }

    .section-title {
      margin: 0 0 1rem 0;
      font-size: 1rem;
      color: var(--text-primary, #1f2937);
      padding-bottom: 0.5rem;
      border-bottom: 2px solid var(--primary-color, #054239);
      display: inline-block;
    }

    .fields-grid {
      display: grid;
      grid-template-columns: repeat(2, 1fr);
      gap: 1.25rem;
    }

    .field {
      display: flex;
      flex-direction: column;
      gap: 0.35rem;
    }

    .field.full-width {
      grid-column: 1 / -1;
    }

    .field label {
      font-size: 0.8rem;
      color: var(--text-secondary, #6b7280);
      text-transform: uppercase;
      letter-spacing: 0.025em;
      font-weight: 500;
    }

    .field-value {
      font-size: 0.95rem;
      color: var(--text-primary, #1f2937);
    }

    .text-block {
      margin: 0;
      line-height: 1.6;
      white-space: pre-wrap;
    }

    .link {
      color: var(--primary-color, #0369a1);
      text-decoration: none;
    }

    .link:hover {
      text-decoration: underline;
    }

    .value-list {
      margin: 0;
      padding-left: 1.25rem;
    }

    .value-list li {
      margin-bottom: 0.25rem;
    }

    .badge {
      display: inline-block;
      padding: 0.2rem 0.6rem;
      border-radius: 4px;
      font-size: 0.75rem;
      font-weight: 500;
      color: white;
    }

    .audit-section {
      padding: 1.5rem;
      background: var(--surface-ground, #f9fafb);
      border-top: 1px solid var(--border-color, #e5e7eb);
    }

    .audit-info {
      display: flex;
      gap: 2rem;
    }

    .audit-item {
      font-size: 0.85rem;
      color: var(--text-secondary, #6b7280);
    }

    .audit-label {
      font-weight: 500;
      margin-right: 0.5rem;
    }

    .loading-state, .error-state {
      text-align: center;
      padding: 4rem 2rem;
      color: var(--text-secondary, #6b7280);
    }

    .loading-spinner {
      width: 32px;
      height: 32px;
      border: 3px solid var(--border-color, #e5e7eb);
      border-top-color: var(--primary-color, #0369a1);
      border-radius: 50%;
      animation: spin 1s linear infinite;
      margin: 0 auto 1rem;
    }

    @keyframes spin {
      to { transform: rotate(360deg); }
    }

    .error-icon {
      font-size: 2rem;
      display: block;
      margin-bottom: 0.5rem;
    }

    @media (max-width: 768px) {
      .detail-header {
        flex-direction: column;
        gap: 1rem;
        align-items: flex-start;
      }

      .entity-title-section {
        flex-direction: column;
        text-align: center;
      }

      .entity-meta {
        justify-content: center;
      }

      .fields-grid {
        grid-template-columns: 1fr;
      }

      .audit-info {
        flex-direction: column;
        gap: 0.5rem;
      }
    }
  `]
})
export class EntityDetailComponent {
  @Input() entity: any;
  @Input() fields: EntityField[] = [];
  @Input() titleField: string = 'name';
  @Input() listTitle: string = 'List';
  @Input() icon: string = '📄';
  @Input() iconColor: string = '#054239';
  @Input() iconBgColor: string = '#e0f2fe';
  @Input() loading: boolean = false;
  @Input() error: string | null = null;

  @Output() onBack = new EventEmitter<void>();
  @Output() onEdit = new EventEmitter<any>();
  @Output() onDelete = new EventEmitter<any>();
  @Output() onRetry = new EventEmitter<void>();

  getSections(): string[] {
    const sections = new Set<string>();
    this.fields.forEach(f => sections.add(f.section || ''));
    return Array.from(sections);
  }

  getFieldsForSection(section: string): EntityField[] {
    return this.fields.filter(f => (f.section || '') === section);
  }

  getStatusClass(status: string): string {
    if (!status) return '';
    return status.toLowerCase().replace(/\s+/g, '_');
  }

  getBadgeColor(value: string): string {
    const colors: Record<string, string> = {
      'critical': '#ef4444',
      'high': '#f97316',
      'medium': '#eab308',
      'low': '#22c55e',
      'info': '#3b82f6'
    };
    return colors[value?.toLowerCase()] || '#6b7280';
  }

  formatDate(date: string | Date): string {
    if (!date) return '-';
    return new Date(date).toLocaleDateString();
  }

  formatDateTime(date: string | Date): string {
    if (!date) return '-';
    return new Date(date).toLocaleString();
  }
}
