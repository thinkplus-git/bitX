import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { EntityListComponent, EntityColumn } from '../../entity-list/entity-list.component';
import { EntityDetailComponent, EntityField } from '../../entity-detail/entity-detail.component';
import { RequirementService } from '../../../../services/r2d/requirement.service';

@Component({
  selector: 'app-requirements-list',
  standalone: true,
  imports: [CommonModule, EntityListComponent, EntityDetailComponent],
  template: `
    <div class="requirements-page">
      @if (selectedItem()) {
        <app-entity-detail
          [entity]="selectedItem()"
          [fields]="detailFields"
          titleField="title"
          listTitle="Requirements"
          icon="📋"
          iconColor="#22c55e"
          iconBgColor="#dcfce7"
          [loading]="isLoading()"
          (onBack)="clearSelection()"
          (onEdit)="editItem($event)"
          (onDelete)="deleteItem($event)"
        />
      } @else {
        <app-entity-list
          title="Requirements"
          entityName="Requirement"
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
    .requirements-page {
      padding: 1.5rem;
      max-width: 1400px;
      margin: 0 auto;
    }
  `]
})
export class RequirementsListComponent implements OnInit {
  private service = inject(RequirementService);

  items = this.service.items;
  selectedItem = this.service.selectedItem;
  isLoading = this.service.isLoading;

  columns: EntityColumn[] = [
    { key: 'requirementId', label: 'ID', type: 'text', width: '120px' },
    { key: 'title', label: 'Title', type: 'text' },
    { key: 'type', label: 'Type', type: 'badge' },
    { key: 'status', label: 'Status', type: 'status' },
    { key: 'priority', label: 'Priority', type: 'badge' }
  ];

  detailFields: EntityField[] = [
    { key: 'requirementId', label: 'Requirement ID', type: 'text' },
    { key: 'title', label: 'Title', type: 'text' },
    { key: 'type', label: 'Type', type: 'badge' },
    { key: 'status', label: 'Status', type: 'status' },
    { key: 'priority', label: 'Priority', type: 'badge' },
    { key: 'description', label: 'Description', type: 'textarea', section: 'Details' },
    { key: 'acceptanceCriteria', label: 'Acceptance Criteria', type: 'textarea', section: 'Details' },
    { key: 'source', label: 'Source', type: 'text', section: 'Traceability' },
    { key: 'rationale', label: 'Rationale', type: 'textarea', section: 'Traceability' },
    { key: 'dependencies', label: 'Dependencies', type: 'list', section: 'Relationships' },
    { key: 'relatedRequirements', label: 'Related Requirements', type: 'list', section: 'Relationships' }
  ];

  filters = [
    {
      key: 'status',
      label: 'Status',
      options: [
        { value: 'DRAFT', label: 'Draft' },
        { value: 'PROPOSED', label: 'Proposed' },
        { value: 'APPROVED', label: 'Approved' },
        { value: 'IMPLEMENTED', label: 'Implemented' },
        { value: 'VERIFIED', label: 'Verified' },
        { value: 'REJECTED', label: 'Rejected' }
      ]
    },
    {
      key: 'type',
      label: 'Type',
      options: [
        { value: 'FUNCTIONAL', label: 'Functional' },
        { value: 'NON_FUNCTIONAL', label: 'Non-Functional' },
        { value: 'BUSINESS', label: 'Business' },
        { value: 'TECHNICAL', label: 'Technical' }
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
    console.log('Create new requirement');
  }

  editItem(item: any): void {
    console.log('Edit requirement:', item);
  }

  deleteItem(item: any): void {
    if (confirm('Are you sure you want to delete this requirement?')) {
      this.service.delete(item.id).subscribe();
    }
  }
}
