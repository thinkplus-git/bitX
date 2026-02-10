import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { EntityListComponent, EntityColumn } from '../../entity-list/entity-list.component';
import { EntityDetailComponent, EntityField } from '../../entity-detail/entity-detail.component';
import { IncidentService } from '../../../../services/d2c/incident.service';

@Component({
  selector: 'app-incidents-list',
  standalone: true,
  imports: [CommonModule, EntityListComponent, EntityDetailComponent],
  template: `
    <div class="incidents-page">
      @if (selectedItem()) {
        <app-entity-detail
          [entity]="selectedItem()"
          [fields]="detailFields"
          titleField="title"
          listTitle="Incidents"
          icon="🚨"
          iconColor="#ef4444"
          iconBgColor="#fee2e2"
          [loading]="isLoading()"
          (onBack)="clearSelection()"
          (onEdit)="editItem($event)"
          (onDelete)="deleteItem($event)"
        />
      } @else {
        <app-entity-list
          title="Incidents"
          entityName="Incident"
          [items]="items()"
          [columns]="columns"
          [filters]="filters"
          [loading]="isLoading()"
          (onCreate)="createNew()"
          (onEdit)="editItem($event)"
          (onDelete)="deleteItem($event)"
          (onRowClick)="selectItem($event)"
        />
      }
    </div>
  `,
  styles: [`
    .incidents-page {
      padding: 1.5rem;
      max-width: 1400px;
      margin: 0 auto;
    }
  `]
})
export class IncidentsListComponent implements OnInit {
  private service = inject(IncidentService);

  items = this.service.items;
  selectedItem = this.service.selectedItem;
  isLoading = this.service.isLoading;

  columns: EntityColumn[] = [
    { key: 'incidentNumber', label: 'Number', type: 'text', width: '120px' },
    { key: 'title', label: 'Title', type: 'text' },
    { key: 'status', label: 'Status', type: 'status' },
    { key: 'priority', label: 'Priority', type: 'badge' },
    { key: 'severity', label: 'Severity', type: 'badge' },
    { key: 'reportedAt', label: 'Reported', type: 'date' }
  ];

  detailFields: EntityField[] = [
    { key: 'incidentNumber', label: 'Incident Number', type: 'text' },
    { key: 'title', label: 'Title', type: 'text' },
    { key: 'status', label: 'Status', type: 'status' },
    { key: 'priority', label: 'Priority', type: 'badge' },
    { key: 'severity', label: 'Severity', type: 'badge' },
    { key: 'category', label: 'Category', type: 'text' },
    { key: 'description', label: 'Description', type: 'textarea', section: 'Details' },
    { key: 'impact', label: 'Impact', type: 'textarea', section: 'Details' },
    { key: 'reportedAt', label: 'Reported At', type: 'date', section: 'Timeline' },
    { key: 'resolvedAt', label: 'Resolved At', type: 'date', section: 'Timeline' },
    { key: 'assignee', label: 'Assignee', type: 'text', section: 'Assignment' },
    { key: 'affectedServices', label: 'Affected Services', type: 'list', section: 'Impact' },
    { key: 'resolution', label: 'Resolution', type: 'textarea', section: 'Resolution' },
    { key: 'rootCause', label: 'Root Cause', type: 'textarea', section: 'Resolution' }
  ];

  filters = [
    {
      key: 'status',
      label: 'Status',
      options: [
        { value: 'OPEN', label: 'Open' },
        { value: 'IN_PROGRESS', label: 'In Progress' },
        { value: 'PENDING', label: 'Pending' },
        { value: 'RESOLVED', label: 'Resolved' },
        { value: 'CLOSED', label: 'Closed' }
      ]
    },
    {
      key: 'priority',
      label: 'Priority',
      options: [
        { value: 'CRITICAL', label: 'Critical' },
        { value: 'HIGH', label: 'High' },
        { value: 'MEDIUM', label: 'Medium' },
        { value: 'LOW', label: 'Low' }
      ]
    },
    {
      key: 'severity',
      label: 'Severity',
      options: [
        { value: 'SEV1', label: 'SEV1 - Critical' },
        { value: 'SEV2', label: 'SEV2 - Major' },
        { value: 'SEV3', label: 'SEV3 - Minor' },
        { value: 'SEV4', label: 'SEV4 - Low' }
      ]
    }
  ];

  ngOnInit(): void {
    this.service.loadItems().subscribe();
  }

  selectItem(item: any): void {
    this.service.selectItem(item.id);
  }

  clearSelection(): void {
    this.service.selectItem(null);
  }

  createNew(): void {
    console.log('Create new incident');
  }

  editItem(item: any): void {
    console.log('Edit incident:', item);
  }

  deleteItem(item: any): void {
    if (confirm('Are you sure you want to delete this incident?')) {
      this.service.delete(item.id).subscribe();
    }
  }
}
