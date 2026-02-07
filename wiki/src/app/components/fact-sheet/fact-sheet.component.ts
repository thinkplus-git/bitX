import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';
import { BadgeComponent } from '../badge/badge.component';

export interface FactSheetMetric {
  label: string;
  value: string | number;
  icon?: string;
  color?: 'teal' | 'blue' | 'green' | 'orange' | 'purple';
}

export interface RequirementTypeSheet {
  id: string;
  type: string;
  title: string;
  description: string;
  status: 'Complete' | 'In Progress' | 'Pending';
  progress: number;
  count: number;
  metrics: FactSheetMetric[];
  keyDeliverables?: string[];
  icon?: string;
}

export interface FactSheetData {
  phase: string;
  title: string;
  status: 'Complete' | 'In Progress' | 'Pending';
  progress: number;
  description: string;
  metrics: FactSheetMetric[];
  keyDeliverables?: string[];
  timeline?: {
    start?: string;
    end?: string;
    duration?: string;
  };
  // Child requirement types for hierarchical display
  requirementTypes?: RequirementTypeSheet[];
}

@Component({
  selector: 'app-fact-sheet',
  standalone: true,
  imports: [CommonModule, BadgeComponent],
  templateUrl: './fact-sheet.component.html',
  styleUrls: ['./fact-sheet.component.scss']
})
export class FactSheetComponent {
  @Input() data!: FactSheetData;
  @Output() typeClick = new EventEmitter<RequirementTypeSheet>();

  expandedTypeId: string | null = null;

  getStatusColor(): 'green' | 'blue' | 'orange' | 'gray' {
    switch (this.data?.status) {
      case 'Complete': return 'green';
      case 'In Progress': return 'blue';
      case 'Pending': return 'orange';
      default: return 'gray';
    }
  }

  getTypeStatusColor(status: string): 'green' | 'blue' | 'orange' | 'gray' {
    switch (status) {
      case 'Complete': return 'green';
      case 'In Progress': return 'blue';
      case 'Pending': return 'orange';
      default: return 'gray';
    }
  }

  getProgressColor(): string {
    if (this.data?.progress >= 100) return '#10b981';
    if (this.data?.progress >= 50) return '#058192';
    if (this.data?.progress > 0) return '#f59e0b';
    return '#9ca3af';
  }

  getTypeProgressColor(progress: number): string {
    if (progress >= 100) return '#10b981';
    if (progress >= 50) return '#058192';
    if (progress > 0) return '#f59e0b';
    return '#9ca3af';
  }

  toggleTypeExpand(type: RequirementTypeSheet): void {
    if (this.expandedTypeId === type.id) {
      this.expandedTypeId = null;
    } else {
      this.expandedTypeId = type.id;
    }
  }

  isTypeExpanded(type: RequirementTypeSheet): boolean {
    return this.expandedTypeId === type.id;
  }

  onTypeClick(type: RequirementTypeSheet): void {
    this.typeClick.emit(type);
  }
}
