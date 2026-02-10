import { Component, Input, Output, EventEmitter, OnInit, OnChanges, SimpleChanges } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

export interface EntityColumn {
  key: string;
  label: string;
  type?: 'text' | 'date' | 'status' | 'badge' | 'number';
  width?: string;
}

export interface EntityAction {
  id: string;
  label: string;
  icon: string;
  color?: string;
}

@Component({
  selector: 'app-entity-list',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="entity-list">
      <div class="list-header">
        <div class="header-left">
          <h2>{{ title }}</h2>
          <span class="count-badge">{{ items.length }} items</span>
        </div>
        <div class="header-actions">
          <div class="search-box">
            <input
              type="text"
              [placeholder]="'Search ' + title.toLowerCase() + '...'"
              [(ngModel)]="searchTerm"
              (input)="onSearch()"
            />
          </div>
          <button class="btn-primary" (click)="onCreate.emit()">
            <span>+</span> New {{ entityName }}
          </button>
        </div>
      </div>

      <div class="list-filters" *ngIf="filters.length > 0">
        @for (filter of filters; track filter.key) {
          <select
            [value]="activeFilters[filter.key] || ''"
            (change)="onFilterChange(filter.key, $event)"
          >
            <option value="">All {{ filter.label }}</option>
            @for (option of filter.options; track option.value) {
              <option [value]="option.value">{{ option.label }}</option>
            }
          </select>
        }
      </div>

      <div class="table-container">
        <table class="entity-table">
          <thead>
            <tr>
              @for (col of columns; track col.key) {
                <th [style.width]="col.width || 'auto'">{{ col.label }}</th>
              }
              <th class="actions-col">Actions</th>
            </tr>
          </thead>
          <tbody>
            @if (loading) {
              <tr>
                <td [attr.colspan]="columns.length + 1" class="loading-cell">
                  <div class="loading-spinner"></div>
                  Loading...
                </td>
              </tr>
            } @else if (filteredItems.length === 0) {
              <tr>
                <td [attr.colspan]="columns.length + 1" class="empty-cell">
                  No {{ title.toLowerCase() }} found
                </td>
              </tr>
            } @else {
              @for (item of filteredItems; track item.id) {
                <tr (click)="onRowClick.emit(item)" class="clickable-row">
                  @for (col of columns; track col.key) {
                    <td>
                      @switch (col.type) {
                        @case ('status') {
                          <span class="status-badge" [class]="'status-' + getStatusClass(item[col.key])">
                            {{ item[col.key] }}
                          </span>
                        }
                        @case ('badge') {
                          <span class="badge" [style.backgroundColor]="getBadgeColor(item[col.key])">
                            {{ item[col.key] }}
                          </span>
                        }
                        @case ('date') {
                          {{ formatDate(item[col.key]) }}
                        }
                        @case ('number') {
                          {{ item[col.key] | number }}
                        }
                        @default {
                          {{ item[col.key] }}
                        }
                      }
                    </td>
                  }
                  <td class="actions-cell">
                    <button class="action-btn edit" (click)="onEdit.emit(item); $event.stopPropagation()" title="Edit">
                      ✏️
                    </button>
                    <button class="action-btn delete" (click)="onDelete.emit(item); $event.stopPropagation()" title="Delete">
                      🗑️
                    </button>
                  </td>
                </tr>
              }
            }
          </tbody>
        </table>
      </div>

      <div class="list-footer" *ngIf="filteredItems.length > 0">
        <span class="showing-text">
          Showing {{ filteredItems.length }} of {{ items.length }} {{ title.toLowerCase() }}
        </span>
      </div>
    </div>
  `,
  styles: [`
    .entity-list {
      background: var(--surface-card, #fff);
      border-radius: 12px;
      box-shadow: 0 2px 8px rgba(0,0,0,0.08);
      overflow: hidden;
    }

    .list-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding: 1.25rem 1.5rem;
      border-bottom: 1px solid var(--border-color, #e5e7eb);
    }

    .header-left {
      display: flex;
      align-items: center;
      gap: 0.75rem;
    }

    .header-left h2 {
      margin: 0;
      font-size: 1.25rem;
      color: var(--text-primary, #1f2937);
    }

    .count-badge {
      background: var(--primary-light, #e0f2fe);
      color: var(--primary-color, #0369a1);
      padding: 0.25rem 0.75rem;
      border-radius: 20px;
      font-size: 0.8rem;
      font-weight: 500;
    }

    .header-actions {
      display: flex;
      align-items: center;
      gap: 1rem;
    }

    .search-box input {
      padding: 0.5rem 1rem;
      border: 1px solid var(--border-color, #e5e7eb);
      border-radius: 6px;
      width: 250px;
      font-size: 0.9rem;
    }

    .search-box input:focus {
      outline: none;
      border-color: var(--primary-color, #0369a1);
    }

    .btn-primary {
      display: flex;
      align-items: center;
      gap: 0.5rem;
      padding: 0.5rem 1rem;
      background: var(--primary-color, #054239);
      color: white;
      border: none;
      border-radius: 6px;
      font-size: 0.9rem;
      cursor: pointer;
      transition: background 0.15s;
    }

    .btn-primary:hover {
      background: var(--primary-hover, #065f46);
    }

    .list-filters {
      display: flex;
      gap: 1rem;
      padding: 1rem 1.5rem;
      background: var(--surface-ground, #f9fafb);
      border-bottom: 1px solid var(--border-color, #e5e7eb);
    }

    .list-filters select {
      padding: 0.4rem 0.75rem;
      border: 1px solid var(--border-color, #e5e7eb);
      border-radius: 6px;
      font-size: 0.85rem;
      background: white;
    }

    .table-container {
      overflow-x: auto;
    }

    .entity-table {
      width: 100%;
      border-collapse: collapse;
    }

    .entity-table th {
      text-align: left;
      padding: 0.75rem 1rem;
      background: var(--surface-ground, #f9fafb);
      color: var(--text-secondary, #6b7280);
      font-weight: 600;
      font-size: 0.8rem;
      text-transform: uppercase;
      letter-spacing: 0.025em;
      border-bottom: 1px solid var(--border-color, #e5e7eb);
    }

    .entity-table td {
      padding: 0.875rem 1rem;
      border-bottom: 1px solid var(--border-color, #e5e7eb);
      color: var(--text-primary, #1f2937);
      font-size: 0.9rem;
    }

    .clickable-row {
      cursor: pointer;
      transition: background 0.15s;
    }

    .clickable-row:hover {
      background: var(--surface-hover, #f3f4f6);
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

    .badge {
      display: inline-block;
      padding: 0.2rem 0.6rem;
      border-radius: 4px;
      font-size: 0.75rem;
      font-weight: 500;
      color: white;
    }

    .actions-col {
      width: 100px;
      text-align: center;
    }

    .actions-cell {
      display: flex;
      justify-content: center;
      gap: 0.5rem;
    }

    .action-btn {
      padding: 0.35rem 0.5rem;
      background: transparent;
      border: 1px solid var(--border-color, #e5e7eb);
      border-radius: 4px;
      cursor: pointer;
      font-size: 0.9rem;
      transition: background 0.15s;
    }

    .action-btn:hover {
      background: var(--surface-hover, #f3f4f6);
    }

    .action-btn.delete:hover {
      background: #fee2e2;
    }

    .loading-cell, .empty-cell {
      text-align: center;
      padding: 3rem !important;
      color: var(--text-secondary, #6b7280);
    }

    .loading-spinner {
      width: 24px;
      height: 24px;
      border: 3px solid var(--border-color, #e5e7eb);
      border-top-color: var(--primary-color, #0369a1);
      border-radius: 50%;
      animation: spin 1s linear infinite;
      margin: 0 auto 0.5rem;
    }

    @keyframes spin {
      to { transform: rotate(360deg); }
    }

    .list-footer {
      padding: 0.75rem 1.5rem;
      background: var(--surface-ground, #f9fafb);
      border-top: 1px solid var(--border-color, #e5e7eb);
    }

    .showing-text {
      font-size: 0.85rem;
      color: var(--text-secondary, #6b7280);
    }

    @media (max-width: 768px) {
      .list-header {
        flex-direction: column;
        gap: 1rem;
        align-items: flex-start;
      }

      .header-actions {
        width: 100%;
        flex-direction: column;
      }

      .search-box input {
        width: 100%;
      }

      .list-filters {
        flex-wrap: wrap;
      }
    }
  `]
})
export class EntityListComponent implements OnInit, OnChanges {
  @Input() title: string = 'Items';
  @Input() entityName: string = 'Item';
  @Input() items: any[] = [];
  @Input() columns: EntityColumn[] = [];
  @Input() filters: { key: string; label: string; options: { value: string; label: string }[] }[] = [];
  @Input() loading: boolean = false;

  @Output() onCreate = new EventEmitter<void>();
  @Output() onEdit = new EventEmitter<any>();
  @Output() onDelete = new EventEmitter<any>();
  @Output() onRowClick = new EventEmitter<any>();
  @Output() onFilterChanged = new EventEmitter<Record<string, string>>();

  searchTerm: string = '';
  activeFilters: Record<string, string> = {};
  filteredItems: any[] = [];

  ngOnInit(): void {
    this.applyFilters();
  }

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['items']) {
      this.applyFilters();
    }
  }

  onSearch(): void {
    this.applyFilters();
  }

  onFilterChange(key: string, event: Event): void {
    const value = (event.target as HTMLSelectElement).value;
    this.activeFilters[key] = value;
    this.applyFilters();
    this.onFilterChanged.emit(this.activeFilters);
  }

  private applyFilters(): void {
    let result = [...this.items];

    // Apply search
    if (this.searchTerm) {
      const term = this.searchTerm.toLowerCase();
      result = result.filter(item =>
        Object.values(item).some(val =>
          String(val).toLowerCase().includes(term)
        )
      );
    }

    // Apply filters
    for (const [key, value] of Object.entries(this.activeFilters)) {
      if (value) {
        result = result.filter(item => item[key] === value);
      }
    }

    this.filteredItems = result;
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
}
