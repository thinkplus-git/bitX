import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';

@Component({
  selector: 'app-stats-card',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="stats-card" [style.borderLeftColor]="color">
      <div class="stats-icon" [style.backgroundColor]="color + '20'" [style.color]="color">
        {{ icon }}
      </div>
      <div class="stats-content">
        <div class="stats-value">{{ value }}</div>
        <div class="stats-label">{{ label }}</div>
        @if (subtitle) {
          <div class="stats-subtitle">{{ subtitle }}</div>
        }
      </div>
      @if (trend) {
        <div class="stats-trend" [class.positive]="trend > 0" [class.negative]="trend < 0">
          {{ trend > 0 ? '↑' : '↓' }} {{ Math.abs(trend) }}%
        </div>
      }
    </div>
  `,
  styles: [`
    .stats-card {
      background: var(--surface-card, #ffffff);
      border-radius: 8px;
      padding: 1.25rem;
      box-shadow: 0 2px 8px rgba(0,0,0,0.1);
      border-left: 4px solid;
      display: flex;
      align-items: center;
      gap: 1rem;
      transition: transform 0.2s, box-shadow 0.2s;
    }

    .stats-card:hover {
      transform: translateY(-2px);
      box-shadow: 0 4px 12px rgba(0,0,0,0.15);
    }

    .stats-icon {
      width: 48px;
      height: 48px;
      border-radius: 12px;
      display: flex;
      align-items: center;
      justify-content: center;
      font-size: 1.5rem;
      flex-shrink: 0;
    }

    .stats-content {
      flex: 1;
    }

    .stats-value {
      font-size: 1.75rem;
      font-weight: 700;
      color: var(--text-primary, #1f2937);
      line-height: 1;
    }

    .stats-label {
      font-size: 0.9rem;
      color: var(--text-secondary, #6b7280);
      margin-top: 0.25rem;
    }

    .stats-subtitle {
      font-size: 0.8rem;
      color: var(--text-muted, #9ca3af);
      margin-top: 0.25rem;
    }

    .stats-trend {
      font-size: 0.85rem;
      font-weight: 600;
      padding: 0.25rem 0.5rem;
      border-radius: 4px;
    }

    .stats-trend.positive {
      background: #dcfce7;
      color: #166534;
    }

    .stats-trend.negative {
      background: #fee2e2;
      color: #991b1b;
    }
  `]
})
export class StatsCardComponent {
  @Input() icon: string = '📊';
  @Input() value: string | number = 0;
  @Input() label: string = '';
  @Input() subtitle: string = '';
  @Input() color: string = '#054239';
  @Input() trend: number | null = null;

  Math = Math;
}
