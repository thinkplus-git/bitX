import { Component, Input } from '@angular/core';
import { CommonModule } from '@angular/common';

export type BadgeType = 'success' | 'warning' | 'error' | 'info' | 'default';
export type BadgeColor = 'green' | 'blue' | 'orange' | 'gray' | 'red';

@Component({
  selector: 'app-badge',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './badge.component.html',
  styleUrls: ['./badge.component.scss']
})
export class BadgeComponent {
  @Input() text: string = '';
  @Input() color: BadgeColor = 'gray';
  @Input() type: BadgeType = 'default';
  @Input() size: 'sm' | 'md' = 'sm';

  get badgeClass(): string {
    const colorClass = this.getColorFromType();
    return `badge badge-${colorClass} badge-${this.size}`;
  }

  private getColorFromType(): string {
    // If color is explicitly set and not default gray, use it
    if (this.color !== 'gray') {
      return this.color;
    }

    // Map type to color
    switch (this.type) {
      case 'success': return 'green';
      case 'warning': return 'orange';
      case 'error': return 'red';
      case 'info': return 'blue';
      case 'default':
      default: return 'gray';
    }
  }
}
