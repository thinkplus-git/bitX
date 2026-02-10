import { Component, OnInit, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { EntityListComponent, EntityColumn } from '../../entity-list/entity-list.component';
import { EntityDetailComponent, EntityField } from '../../entity-detail/entity-detail.component';
import { ReleaseService } from '../../../../services/r2d/release.service';

@Component({
  selector: 'app-releases-list',
  standalone: true,
  imports: [CommonModule, EntityListComponent, EntityDetailComponent],
  template: `
    <div class="releases-page">
      @if (selectedItem()) {
        <app-entity-detail
          [entity]="selectedItem()"
          [fields]="detailFields"
          titleField="name"
          listTitle="Releases"
          icon="📦"
          iconColor="#22c55e"
          iconBgColor="#dcfce7"
          [loading]="isLoading()"
          (onBack)="clearSelection()"
          (onEdit)="editItem($event)"
          (onDelete)="deleteItem($event)"
        />
      } @else {
        <app-entity-list
          title="Releases"
          entityName="Release"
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
    .releases-page {
      padding: 1.5rem;
      max-width: 1400px;
      margin: 0 auto;
    }
  `]
})
export class ReleasesListComponent implements OnInit {
  private service = inject(ReleaseService);

  items = this.service.items;
  selectedItem = this.service.selectedItem;
  isLoading = this.service.isLoading;

  columns: EntityColumn[] = [
    { key: 'version', label: 'Version', type: 'text', width: '120px' },
    { key: 'name', label: 'Name', type: 'text' },
    { key: 'status', label: 'Status', type: 'status' },
    { key: 'releaseType', label: 'Type', type: 'badge' },
    { key: 'releaseDate', label: 'Release Date', type: 'date' }
  ];

  detailFields: EntityField[] = [
    { key: 'version', label: 'Version', type: 'text' },
    { key: 'name', label: 'Release Name', type: 'text' },
    { key: 'status', label: 'Status', type: 'status' },
    { key: 'releaseType', label: 'Type', type: 'badge' },
    { key: 'description', label: 'Description', type: 'textarea', section: 'Details' },
    { key: 'releaseNotes', label: 'Release Notes', type: 'textarea', section: 'Details' },
    { key: 'releaseDate', label: 'Release Date', type: 'date', section: 'Schedule' },
    { key: 'plannedDate', label: 'Planned Date', type: 'date', section: 'Schedule' },
    { key: 'buildId', label: 'Build ID', type: 'text', section: 'Artifacts' },
    { key: 'artifacts', label: 'Artifacts', type: 'list', section: 'Artifacts' },
    { key: 'features', label: 'Features', type: 'list', section: 'Changes' },
    { key: 'bugFixes', label: 'Bug Fixes', type: 'list', section: 'Changes' }
  ];

  filters = [
    {
      key: 'status',
      label: 'Status',
      options: [
        { value: 'PLANNED', label: 'Planned' },
        { value: 'IN_DEVELOPMENT', label: 'In Development' },
        { value: 'TESTING', label: 'Testing' },
        { value: 'STAGED', label: 'Staged' },
        { value: 'RELEASED', label: 'Released' },
        { value: 'DEPRECATED', label: 'Deprecated' }
      ]
    },
    {
      key: 'releaseType',
      label: 'Type',
      options: [
        { value: 'MAJOR', label: 'Major' },
        { value: 'MINOR', label: 'Minor' },
        { value: 'PATCH', label: 'Patch' },
        { value: 'HOTFIX', label: 'Hotfix' }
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
    console.log('Create new release');
  }

  editItem(item: any): void {
    console.log('Edit release:', item);
  }

  deleteItem(item: any): void {
    if (confirm('Are you sure you want to delete this release?')) {
      this.service.delete(item.id).subscribe();
    }
  }
}
