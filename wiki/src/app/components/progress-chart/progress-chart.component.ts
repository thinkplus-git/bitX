import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';

export interface ProgressData {
  label: string;
  value: number;
  total: number;
  color: string;
  status: 'complete' | 'in-progress' | 'pending';
}

@Component({
  selector: 'app-progress-chart',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="progress-chart">
      <h3 class="chart-title">{{ title }}</h3>
      <div class="progress-items">
        @for (item of data; track item.label) {
          <div class="progress-item">
            <div class="progress-header">
              <span class="progress-label">{{ item.label }}</span>
              <span class="progress-value" [class]="item.status">
                {{ getPercentage(item) }}%
                @if (item.status === 'complete') {
                  <span class="status-icon">✓</span>
                } @else if (item.status === 'in-progress') {
                  <span class="status-icon">⟳</span>
                } @else {
                  <span class="status-icon">○</span>
                }
              </span>
            </div>
            <div class="progress-bar-container">
              <div
                class="progress-bar"
                [style.width.%]="getPercentage(item)"
                [style.backgroundColor]="item.color"
              ></div>
            </div>
            <div class="progress-detail">
              {{ item.value }} / {{ item.total }} artifacts
            </div>
          </div>
        }
      </div>
    </div>
  `,
  styles: [`
    .progress-chart {
      background: var(--surface-card, #ffffff);
      border-radius: 8px;
      padding: 1.5rem;
      box-shadow: 0 2px 8px rgba(0,0,0,0.1);
    }

    .chart-title {
      margin: 0 0 1.5rem 0;
      font-size: 1.1rem;
      font-weight: 600;
      color: var(--text-primary, #054239);
    }

    .progress-items {
      display: flex;
      flex-direction: column;
      gap: 1.25rem;
    }

    .progress-item {
      display: flex;
      flex-direction: column;
      gap: 0.5rem;
    }

    .progress-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
    }

    .progress-label {
      font-weight: 500;
      color: var(--text-primary, #333);
    }

    .progress-value {
      font-weight: 600;
      font-size: 0.9rem;
      display: flex;
      align-items: center;
      gap: 0.5rem;
    }

    .progress-value.complete {
      color: #22c55e;
    }

    .progress-value.in-progress {
      color: #f59e0b;
    }

    .progress-value.pending {
      color: #9ca3af;
    }

    .status-icon {
      font-size: 1rem;
    }

    .progress-bar-container {
      width: 100%;
      height: 12px;
      background: var(--surface-ground, #e5e7eb);
      border-radius: 6px;
      overflow: hidden;
    }

    .progress-bar {
      height: 100%;
      border-radius: 6px;
      transition: width 0.5s ease-out;
    }

    .progress-detail {
      font-size: 0.8rem;
      color: var(--text-secondary, #6b7280);
    }
  `]
})
export class ProgressChartComponent {
  @Input() title: string = 'Progress';
  @Input() data: ProgressData[] = [];

  getPercentage(item: ProgressData): number {
    if (item.total === 0) return 0;
    return Math.round((item.value / item.total) * 100);
  }
}
