import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { EntityListComponent, EntityColumn } from '../../entity-list/entity-list.component';
import { EntityDetailComponent, EntityField } from '../../entity-detail/entity-detail.component';
import { StrategyService } from '../../../../services/s2p/strategy.service';

@Component({
  selector: 'app-strategies',
  standalone: true,
  imports: [CommonModule, EntityListComponent, EntityDetailComponent],
  template: `
    <div class="strategies-page">
      @if (selectedItem()) {
        <app-entity-detail
          [entity]="selectedItem()"
          [fields]="detailFields"
          titleField="name"
          listTitle="Strategies"
          icon="🎯"
          iconColor="#3b82f6"
          iconBgColor="#dbeafe"
          [loading]="isLoading()"
          (onBack)="clearSelection()"
          (onEdit)="editItem($event)"
          (onDelete)="deleteItem($event)"
        />
      } @else {
        <app-entity-list
          title="Strategies"
          entityName="Strategy"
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
    .strategies-page {
      padding: 1.5rem;
      max-width: 1400px;
      margin: 0 auto;
    }
  `]
})
export class StrategiesComponent implements OnInit {
  private service = inject(StrategyService);

  items = this.service.items;
  selectedItem = this.service.selectedItem;
  isLoading = this.service.isLoading;

  columns: EntityColumn[] = [
    { key: 'name', label: 'Name', type: 'text' },
    { key: 'status', label: 'Status', type: 'status' },
    { key: 'priority', label: 'Priority', type: 'badge' },
    { key: 'startDate', label: 'Start Date', type: 'date' },
    { key: 'endDate', label: 'End Date', type: 'date' }
  ];

  detailFields: EntityField[] = [
    { key: 'name', label: 'Strategy Name', type: 'text' },
    { key: 'status', label: 'Status', type: 'status' },
    { key: 'priority', label: 'Priority', type: 'badge' },
    { key: 'description', label: 'Description', type: 'textarea', section: 'Details' },
    { key: 'vision', label: 'Vision Statement', type: 'textarea', section: 'Details' },
    { key: 'startDate', label: 'Start Date', type: 'date', section: 'Timeline' },
    { key: 'endDate', label: 'End Date', type: 'date', section: 'Timeline' },
    { key: 'objectives', label: 'Key Objectives', type: 'list', section: 'Goals' }
  ];

  filters = [
    {
      key: 'status',
      label: 'Status',
      options: [
        { value: 'DRAFT', label: 'Draft' },
        { value: 'ACTIVE', label: 'Active' },
        { value: 'COMPLETED', label: 'Completed' },
        { value: 'ARCHIVED', label: 'Archived' }
      ]
    },
    {
      key: 'priority',
      label: 'Priority',
      options: [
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
    console.log('Create new strategy');
  }

  editItem(item: any): void {
    console.log('Edit strategy:', item);
  }

  deleteItem(item: any): void {
    if (confirm('Are you sure you want to delete this strategy?')) {
      this.service.delete(item.id).subscribe();
    }
  }
}
