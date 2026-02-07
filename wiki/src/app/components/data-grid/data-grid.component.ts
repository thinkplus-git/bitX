import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';

export interface GridColumn {
  field: string;
  header: string;
  width?: string;
  sortable?: boolean;
  filterable?: boolean;
  type?: 'text' | 'number' | 'status' | 'priority' | 'progress';
}

export interface GridConfig {
  columns: GridColumn[];
  pageSize?: number;
  showPagination?: boolean;
  showSearch?: boolean;
  striped?: boolean;
}

@Component({
  selector: 'app-data-grid',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="data-grid-container">
      @if (title) {
        <h3 class="grid-title">{{ title }}</h3>
      }

      @if (config.showSearch) {
        <div class="grid-toolbar">
          <div class="search-box">
            <input
              type="text"
              [(ngModel)]="searchTerm"
              (ngModelChange)="onSearch()"
              placeholder="Search..."
              class="search-input"
            />
          </div>
          <div class="grid-stats">
            Showing {{ filteredData.length }} of {{ data.length }} items
          </div>
        </div>
      }

      <div class="grid-wrapper">
        <table class="data-grid" [class.striped]="config.striped">
          <thead>
            <tr>
              @for (col of config.columns; track col.field) {
                <th
                  [style.width]="col.width"
                  [class.sortable]="col.sortable"
                  (click)="col.sortable && onSort(col.field)"
                >
                  {{ col.header }}
                  @if (col.sortable) {
                    <span class="sort-icon">
                      @if (sortField === col.field) {
                        {{ sortDirection === 'asc' ? '▲' : '▼' }}
                      } @else {
                        ⇅
                      }
                    </span>
                  }
                </th>
              }
            </tr>
          </thead>
          <tbody>
            @for (row of paginatedData; track $index) {
              <tr>
                @for (col of config.columns; track col.field) {
                  <td [attr.data-label]="col.header">
                    @switch (col.type) {
                      @case ('status') {
                        <span class="status-badge" [class]="getStatusClass(row[col.field])">
                          {{ row[col.field] }}
                        </span>
                      }
                      @case ('priority') {
                        <span class="priority-badge" [class]="getPriorityClass(row[col.field])">
                          {{ row[col.field] }}
                        </span>
                      }
                      @case ('progress') {
                        <div class="mini-progress">
                          <div class="mini-progress-bar" [style.width.%]="row[col.field]"></div>
                          <span class="mini-progress-text">{{ row[col.field] }}%</span>
                        </div>
                      }
                      @default {
                        {{ row[col.field] }}
                      }
                    }
                  </td>
                }
              </tr>
            } @empty {
              <tr>
                <td [attr.colspan]="config.columns.length" class="empty-row">
                  No data available
                </td>
              </tr>
            }
          </tbody>
        </table>
      </div>

      @if (config.showPagination && totalPages > 1) {
        <div class="pagination">
          <button
            class="page-btn"
            [disabled]="currentPage === 1"
            (click)="goToPage(currentPage - 1)"
          >
            ← Prev
          </button>
          <span class="page-info">
            Page {{ currentPage }} of {{ totalPages }}
          </span>
          <button
            class="page-btn"
            [disabled]="currentPage === totalPages"
            (click)="goToPage(currentPage + 1)"
          >
            Next →
          </button>
        </div>
      }
    </div>
  `,
  styles: [`
    .data-grid-container {
      background: var(--surface-card, #ffffff);
      border-radius: 8px;
      padding: 1.5rem;
      box-shadow: 0 2px 8px rgba(0,0,0,0.1);
    }

    .grid-title {
      margin: 0 0 1rem 0;
      font-size: 1.1rem;
      font-weight: 600;
      color: var(--text-primary, #054239);
    }

    .grid-toolbar {
      display: flex;
      justify-content: space-between;
      align-items: center;
      margin-bottom: 1rem;
      gap: 1rem;
      flex-wrap: wrap;
    }

    .search-box {
      flex: 1;
      max-width: 300px;
    }

    .search-input {
      width: 100%;
      padding: 0.5rem 1rem;
      border: 1px solid #e5e7eb;
      border-radius: 6px;
      font-size: 0.9rem;
      outline: none;
      transition: border-color 0.2s;
    }

    .search-input:focus {
      border-color: #054239;
    }

    .grid-stats {
      font-size: 0.85rem;
      color: var(--text-secondary, #6b7280);
    }

    .grid-wrapper {
      overflow-x: auto;
    }

    .data-grid {
      width: 100%;
      border-collapse: collapse;
      font-size: 0.9rem;
    }

    .data-grid th {
      background: var(--surface-ground, #f3f4f6);
      padding: 0.75rem 1rem;
      text-align: left;
      font-weight: 600;
      color: var(--text-primary, #374151);
      border-bottom: 2px solid #e5e7eb;
      white-space: nowrap;
    }

    .data-grid th.sortable {
      cursor: pointer;
      user-select: none;
    }

    .data-grid th.sortable:hover {
      background: #e5e7eb;
    }

    .sort-icon {
      margin-left: 0.5rem;
      font-size: 0.75rem;
      opacity: 0.5;
    }

    .data-grid td {
      padding: 0.75rem 1rem;
      border-bottom: 1px solid #e5e7eb;
      color: var(--text-secondary, #4b5563);
    }

    .data-grid.striped tbody tr:nth-child(odd) {
      background: var(--surface-ground, #f9fafb);
    }

    .data-grid tbody tr:hover {
      background: #f0f9ff;
    }

    .empty-row {
      text-align: center;
      padding: 2rem !important;
      color: #9ca3af;
    }

    .status-badge {
      display: inline-block;
      padding: 0.25rem 0.75rem;
      border-radius: 9999px;
      font-size: 0.8rem;
      font-weight: 500;
    }

    .status-badge.complete,
    .status-badge.done,
    .status-badge.approved {
      background: #dcfce7;
      color: #166534;
    }

    .status-badge.in-progress,
    .status-badge.active {
      background: #fef3c7;
      color: #92400e;
    }

    .status-badge.pending,
    .status-badge.draft {
      background: #f3f4f6;
      color: #6b7280;
    }

    .status-badge.blocked,
    .status-badge.failed {
      background: #fee2e2;
      color: #991b1b;
    }

    .priority-badge {
      display: inline-block;
      padding: 0.25rem 0.75rem;
      border-radius: 4px;
      font-size: 0.8rem;
      font-weight: 600;
    }

    .priority-badge.critical {
      background: #fee2e2;
      color: #991b1b;
    }

    .priority-badge.high {
      background: #ffedd5;
      color: #c2410c;
    }

    .priority-badge.medium {
      background: #fef3c7;
      color: #92400e;
    }

    .priority-badge.low {
      background: #e0e7ff;
      color: #3730a3;
    }

    .mini-progress {
      display: flex;
      align-items: center;
      gap: 0.5rem;
    }

    .mini-progress-bar {
      height: 8px;
      background: #22c55e;
      border-radius: 4px;
      min-width: 60px;
      max-width: 100px;
    }

    .mini-progress-text {
      font-size: 0.8rem;
      font-weight: 500;
      color: var(--text-secondary);
    }

    .pagination {
      display: flex;
      justify-content: center;
      align-items: center;
      gap: 1rem;
      margin-top: 1rem;
      padding-top: 1rem;
      border-top: 1px solid #e5e7eb;
    }

    .page-btn {
      padding: 0.5rem 1rem;
      border: 1px solid #e5e7eb;
      border-radius: 6px;
      background: white;
      cursor: pointer;
      font-size: 0.85rem;
      transition: all 0.2s;
    }

    .page-btn:hover:not(:disabled) {
      background: #f3f4f6;
      border-color: #054239;
    }

    .page-btn:disabled {
      opacity: 0.5;
      cursor: not-allowed;
    }

    .page-info {
      font-size: 0.85rem;
      color: var(--text-secondary, #6b7280);
    }

    @media (max-width: 768px) {
      .data-grid thead {
        display: none;
      }

      .data-grid tbody tr {
        display: block;
        margin-bottom: 1rem;
        border: 1px solid #e5e7eb;
        border-radius: 8px;
      }

      .data-grid tbody td {
        display: flex;
        justify-content: space-between;
        padding: 0.5rem 1rem;
        border-bottom: 1px solid #f3f4f6;
      }

      .data-grid tbody td::before {
        content: attr(data-label);
        font-weight: 600;
        color: var(--text-primary);
      }
    }
  `]
})
export class DataGridComponent {
  @Input() title: string = '';
  @Input() data: any[] = [];
  @Input() config: GridConfig = {
    columns: [],
    pageSize: 10,
    showPagination: true,
    showSearch: true,
    striped: true
  };

  @Output() rowClick = new EventEmitter<any>();

  searchTerm: string = '';
  sortField: string = '';
  sortDirection: 'asc' | 'desc' = 'asc';
  currentPage: number = 1;

  get filteredData(): any[] {
    let result = [...this.data];

    // Apply search filter
    if (this.searchTerm) {
      const term = this.searchTerm.toLowerCase();
      result = result.filter(row =>
        this.config.columns.some(col =>
          String(row[col.field]).toLowerCase().includes(term)
        )
      );
    }

    // Apply sorting
    if (this.sortField) {
      result.sort((a, b) => {
        const aVal = a[this.sortField];
        const bVal = b[this.sortField];
        const comparison = aVal < bVal ? -1 : aVal > bVal ? 1 : 0;
        return this.sortDirection === 'asc' ? comparison : -comparison;
      });
    }

    return result;
  }

  get totalPages(): number {
    const pageSize = this.config.pageSize || 10;
    return Math.ceil(this.filteredData.length / pageSize);
  }

  get paginatedData(): any[] {
    if (!this.config.showPagination) {
      return this.filteredData;
    }
    const pageSize = this.config.pageSize || 10;
    const start = (this.currentPage - 1) * pageSize;
    return this.filteredData.slice(start, start + pageSize);
  }

  onSearch(): void {
    this.currentPage = 1;
  }

  onSort(field: string): void {
    if (this.sortField === field) {
      this.sortDirection = this.sortDirection === 'asc' ? 'desc' : 'asc';
    } else {
      this.sortField = field;
      this.sortDirection = 'asc';
    }
  }

  goToPage(page: number): void {
    if (page >= 1 && page <= this.totalPages) {
      this.currentPage = page;
    }
  }

  getStatusClass(status: string): string {
    return status?.toLowerCase().replace(/\s+/g, '-') || '';
  }

  getPriorityClass(priority: string): string {
    return priority?.toLowerCase() || '';
  }
}
