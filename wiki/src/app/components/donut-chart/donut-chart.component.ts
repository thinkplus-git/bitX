import { Component, Input, OnChanges } from '@angular/core';
import { CommonModule } from '@angular/common';

export interface DonutSegment {
  label: string;
  value: number;
  color: string;
}

@Component({
  selector: 'app-donut-chart',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="donut-chart-container">
      <h3 class="chart-title">{{ title }}</h3>
      <div class="chart-wrapper">
        <svg viewBox="0 0 200 200" class="donut-svg">
          @for (segment of computedSegments; track segment.label; let i = $index) {
            <circle
              class="donut-segment"
              cx="100"
              cy="100"
              [attr.r]="radius"
              fill="transparent"
              [attr.stroke]="segment.color"
              [attr.stroke-width]="strokeWidth"
              [attr.stroke-dasharray]="segment.dashArray"
              [attr.stroke-dashoffset]="segment.dashOffset"
              [attr.transform]="'rotate(-90 100 100)'"
            />
          }
          <!-- Background circle -->
          <circle
            class="donut-background"
            cx="100"
            cy="100"
            [attr.r]="radius"
            fill="transparent"
            stroke="#e5e7eb"
            [attr.stroke-width]="strokeWidth"
          />
        </svg>
        <div class="donut-center">
          <span class="donut-percentage">{{ totalPercentage }}%</span>
          <span class="donut-label">Complete</span>
        </div>
      </div>
      <div class="legend">
        @for (segment of segments; track segment.label) {
          <div class="legend-item">
            <span class="legend-color" [style.backgroundColor]="segment.color"></span>
            <span class="legend-label">{{ segment.label }}</span>
            <span class="legend-value">{{ segment.value }}%</span>
          </div>
        }
      </div>
    </div>
  `,
  styles: [`
    .donut-chart-container {
      background: var(--surface-card, #ffffff);
      border-radius: 8px;
      padding: 1.5rem;
      box-shadow: 0 2px 8px rgba(0,0,0,0.1);
    }

    .chart-title {
      margin: 0 0 1rem 0;
      font-size: 1.1rem;
      font-weight: 600;
      color: var(--text-primary, #054239);
      text-align: center;
    }

    .chart-wrapper {
      position: relative;
      width: 180px;
      height: 180px;
      margin: 0 auto;
    }

    .donut-svg {
      width: 100%;
      height: 100%;
      transform: rotate(-90deg);
    }

    .donut-background {
      opacity: 0.3;
    }

    .donut-segment {
      transition: stroke-dasharray 0.5s ease-out;
    }

    .donut-center {
      position: absolute;
      top: 50%;
      left: 50%;
      transform: translate(-50%, -50%);
      text-align: center;
    }

    .donut-percentage {
      display: block;
      font-size: 2rem;
      font-weight: 700;
      color: var(--text-primary, #054239);
    }

    .donut-label {
      display: block;
      font-size: 0.85rem;
      color: var(--text-secondary, #6b7280);
    }

    .legend {
      margin-top: 1.5rem;
      display: flex;
      flex-direction: column;
      gap: 0.5rem;
    }

    .legend-item {
      display: flex;
      align-items: center;
      gap: 0.5rem;
      font-size: 0.85rem;
    }

    .legend-color {
      width: 12px;
      height: 12px;
      border-radius: 3px;
      flex-shrink: 0;
    }

    .legend-label {
      flex: 1;
      color: var(--text-secondary, #6b7280);
    }

    .legend-value {
      font-weight: 600;
      color: var(--text-primary, #333);
    }
  `]
})
export class DonutChartComponent implements OnChanges {
  @Input() title: string = 'Progress';
  @Input() segments: DonutSegment[] = [];

  radius = 70;
  strokeWidth = 20;
  circumference = 2 * Math.PI * this.radius;
  computedSegments: any[] = [];
  totalPercentage = 0;

  ngOnChanges(): void {
    this.calculateSegments();
  }

  private calculateSegments(): void {
    const total = this.segments.reduce((sum, s) => sum + s.value, 0);
    this.totalPercentage = Math.round(total / this.segments.length);

    let offset = 0;
    this.computedSegments = this.segments.map(segment => {
      const segmentLength = (segment.value / 100) * this.circumference;
      const dashArray = `${segmentLength} ${this.circumference}`;
      const dashOffset = -offset;
      offset += segmentLength;

      return {
        ...segment,
        dashArray,
        dashOffset
      };
    });
  }
}
