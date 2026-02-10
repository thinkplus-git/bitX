import { Component, OnInit, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Subject, takeUntil, debounceTime, distinctUntilChanged } from 'rxjs';
import { FilterPipe } from '../../pipes/filter.pipe';
import { Workspace, CreateWorkspaceRequest, UpdateWorkspaceRequest, WorkspaceStatus } from '../../models/workspace.model';
import { WorkspaceApiService } from '../../services/workspace-api.service';
import { WorkspaceState } from '../../state/workspace.state';

interface WorkspaceFormData {
  id: string;
  name: string;
  description: string;
}

@Component({
  selector: 'app-workspace-management',
  standalone: true,
  imports: [CommonModule, FormsModule, FilterPipe],
  templateUrl: './workspace-management.component.html',
  styleUrls: ['./workspace-management.component.scss']
})
export class WorkspaceManagementComponent implements OnInit, OnDestroy {
  workspaces: Workspace[] = [];
  filteredWorkspaces: Workspace[] = [];
  isLoading = false;
  error: string | null = null;
  successMessage: string | null = null;

  // View mode
  viewMode: 'card' | 'table' = 'card';

  // Search
  searchQuery = '';
  private searchSubject = new Subject<string>();

  // Filter
  statusFilter: 'ALL' | WorkspaceStatus = 'ALL';

  // Table sorting
  sortColumn: string = 'name';
  sortDirection: 'asc' | 'desc' = 'asc';

  // Modal states
  showCreateModal = false;
  showEditModal = false;
  showDeleteModal = false;

  // Form data
  createForm: WorkspaceFormData = { id: '', name: '', description: '' };
  editForm: WorkspaceFormData = { id: '', name: '', description: '' };
  editingWorkspace: Workspace | null = null;
  deletingWorkspace: Workspace | null = null;

  // Validation
  formErrors: { [key: string]: string } = {};

  private destroy$ = new Subject<void>();

  constructor(
    private workspaceApiService: WorkspaceApiService,
    public workspaceState: WorkspaceState
  ) {}

  ngOnInit(): void {
    this.loadSavedViewMode();
    this.loadWorkspaces();
    this.setupSearch();
  }

  // View mode toggle
  private loadSavedViewMode(): void {
    const saved = localStorage.getItem('workspaceViewMode');
    if (saved === 'card' || saved === 'table') {
      this.viewMode = saved;
    }
  }

  toggleViewMode(): void {
    this.viewMode = this.viewMode === 'card' ? 'table' : 'card';
    localStorage.setItem('workspaceViewMode', this.viewMode);
  }

  setViewMode(mode: 'card' | 'table'): void {
    this.viewMode = mode;
    localStorage.setItem('workspaceViewMode', this.viewMode);
  }

  // Table sorting
  sortBy(column: string): void {
    if (this.sortColumn === column) {
      this.sortDirection = this.sortDirection === 'asc' ? 'desc' : 'asc';
    } else {
      this.sortColumn = column;
      this.sortDirection = 'asc';
    }
    this.applySorting();
  }

  private applySorting(): void {
    this.filteredWorkspaces = [...this.filteredWorkspaces].sort((a, b) => {
      let valA: any = (a as any)[this.sortColumn];
      let valB: any = (b as any)[this.sortColumn];

      // Handle null/undefined
      if (valA == null) valA = '';
      if (valB == null) valB = '';

      // String comparison
      if (typeof valA === 'string') valA = valA.toLowerCase();
      if (typeof valB === 'string') valB = valB.toLowerCase();

      let result = 0;
      if (valA < valB) result = -1;
      if (valA > valB) result = 1;

      return this.sortDirection === 'asc' ? result : -result;
    });
  }

  getSortIcon(column: string): string {
    if (this.sortColumn !== column) return '⇅';
    return this.sortDirection === 'asc' ? '↑' : '↓';
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  private setupSearch(): void {
    this.searchSubject.pipe(
      debounceTime(300),
      distinctUntilChanged(),
      takeUntil(this.destroy$)
    ).subscribe(query => {
      if (query.trim()) {
        this.searchWorkspaces(query);
      } else {
        this.applyFilters();
      }
    });
  }

  loadWorkspaces(): void {
    this.isLoading = true;
    this.error = null;

    this.workspaceApiService.getAllWorkspaces(false).pipe(
      takeUntil(this.destroy$)
    ).subscribe({
      next: (workspaces) => {
        this.workspaces = workspaces;
        this.applyFilters();
        this.isLoading = false;
      },
      error: (err) => {
        this.error = err.message || 'Failed to load workspaces';
        this.isLoading = false;
      }
    });
  }

  onSearchChange(): void {
    this.searchSubject.next(this.searchQuery);
  }

  searchWorkspaces(query: string): void {
    this.isLoading = true;
    this.workspaceApiService.searchWorkspaces(query).pipe(
      takeUntil(this.destroy$)
    ).subscribe({
      next: (results) => {
        this.filteredWorkspaces = this.filterByStatus(results);
        this.isLoading = false;
      },
      error: (err) => {
        this.error = err.message;
        this.isLoading = false;
      }
    });
  }

  onStatusFilterChange(): void {
    this.applyFilters();
  }

  private applyFilters(): void {
    this.filteredWorkspaces = this.filterByStatus(this.workspaces);
    this.applySorting();
  }

  private filterByStatus(workspaces: Workspace[]): Workspace[] {
    if (this.statusFilter === 'ALL') {
      return workspaces;
    }
    return workspaces.filter(w => w.status === this.statusFilter);
  }

  // Create workspace
  openCreateModal(): void {
    this.createForm = { id: '', name: '', description: '' };
    this.formErrors = {};
    this.showCreateModal = true;
  }

  closeCreateModal(): void {
    this.showCreateModal = false;
    this.createForm = { id: '', name: '', description: '' };
    this.formErrors = {};
  }

  validateCreateForm(): boolean {
    this.formErrors = {};

    if (!this.createForm.name.trim()) {
      this.formErrors['name'] = 'Name is required';
    } else if (this.createForm.name.length < 3) {
      this.formErrors['name'] = 'Name must be at least 3 characters';
    }

    if (this.createForm.id && !/^[a-z0-9-]+$/.test(this.createForm.id)) {
      this.formErrors['id'] = 'ID can only contain lowercase letters, numbers, and hyphens';
    }

    return Object.keys(this.formErrors).length === 0;
  }

  createWorkspace(): void {
    if (!this.validateCreateForm()) return;

    this.isLoading = true;
    const request: CreateWorkspaceRequest = {
      name: this.createForm.name.trim(),
      description: this.createForm.description.trim() || undefined
    };

    if (this.createForm.id.trim()) {
      request.id = this.createForm.id.trim();
    }

    this.workspaceApiService.createWorkspace(request).pipe(
      takeUntil(this.destroy$)
    ).subscribe({
      next: (created) => {
        this.workspaces.push(created);
        this.applyFilters();
        this.closeCreateModal();
        this.showSuccess(`Workspace "${created.name}" created successfully`);
        this.isLoading = false;
      },
      error: (err) => {
        this.formErrors['submit'] = err.message || 'Failed to create workspace';
        this.isLoading = false;
      }
    });
  }

  // Edit workspace
  openEditModal(workspace: Workspace): void {
    console.log('Opening edit modal for workspace:', workspace);
    this.editingWorkspace = workspace;
    this.editForm = {
      id: workspace.id,
      name: workspace.name,
      description: workspace.description || ''
    };
    this.formErrors = {};
    this.showEditModal = true;
    console.log('Edit form populated:', this.editForm);
  }

  closeEditModal(): void {
    this.showEditModal = false;
    this.editingWorkspace = null;
    this.editForm = { id: '', name: '', description: '' };
    this.formErrors = {};
  }

  validateEditForm(): boolean {
    this.formErrors = {};

    if (!this.editForm.name.trim()) {
      this.formErrors['name'] = 'Name is required';
    } else if (this.editForm.name.length < 3) {
      this.formErrors['name'] = 'Name must be at least 3 characters';
    }

    return Object.keys(this.formErrors).length === 0;
  }

  updateWorkspace(): void {
    if (!this.editingWorkspace || !this.validateEditForm()) return;

    this.isLoading = true;
    const workspaceId = this.editingWorkspace.id;
    const request: UpdateWorkspaceRequest = {
      name: this.editForm.name.trim(),
      description: this.editForm.description.trim() || undefined
    };

    console.log('Updating workspace:', workspaceId, request);

    this.workspaceApiService.updateWorkspace(workspaceId, request).pipe(
      takeUntil(this.destroy$)
    ).subscribe({
      next: (updated) => {
        console.log('Workspace updated successfully:', updated);
        // Use immutable update to ensure change detection
        this.workspaces = this.workspaces.map(w => w.id === updated.id ? updated : w);
        this.applyFilters();
        this.closeEditModal();
        this.showSuccess(`Workspace "${updated.name}" updated successfully`);
        this.isLoading = false;
      },
      error: (err) => {
        console.error('Failed to update workspace:', err);
        this.formErrors['submit'] = err.message || 'Failed to update workspace';
        this.isLoading = false;
      }
    });
  }

  // Archive/Activate
  toggleStatus(workspace: Workspace): void {
    this.isLoading = true;
    const action = workspace.status === 'ACTIVE' ? 'archive' : 'activate';
    const apiCall = workspace.status === 'ACTIVE'
      ? this.workspaceApiService.archiveWorkspace(workspace.id)
      : this.workspaceApiService.activateWorkspace(workspace.id);

    apiCall.pipe(takeUntil(this.destroy$)).subscribe({
      next: (updated) => {
        // Use immutable update to ensure change detection
        this.workspaces = this.workspaces.map(w => w.id === updated.id ? updated : w);
        this.applyFilters();
        this.showSuccess(`Workspace "${updated.name}" ${action}d successfully`);
        this.isLoading = false;
      },
      error: (err) => {
        this.error = err.message || `Failed to ${action} workspace`;
        this.isLoading = false;
      }
    });
  }

  // Delete
  openDeleteModal(workspace: Workspace): void {
    this.deletingWorkspace = workspace;
    this.showDeleteModal = true;
  }

  closeDeleteModal(): void {
    this.showDeleteModal = false;
    this.deletingWorkspace = null;
  }

  confirmDelete(): void {
    if (!this.deletingWorkspace) return;

    this.isLoading = true;
    const workspaceName = this.deletingWorkspace.name;

    this.workspaceApiService.deleteWorkspace(this.deletingWorkspace.id).pipe(
      takeUntil(this.destroy$)
    ).subscribe({
      next: () => {
        this.workspaces = this.workspaces.filter(w => w.id !== this.deletingWorkspace?.id);
        this.applyFilters();
        this.closeDeleteModal();
        this.showSuccess(`Workspace "${workspaceName}" deleted successfully`);
        this.isLoading = false;
      },
      error: (err) => {
        this.error = err.message || 'Failed to delete workspace';
        this.closeDeleteModal();
        this.isLoading = false;
      }
    });
  }

  // Select workspace as current
  selectWorkspace(workspace: Workspace): void {
    if (workspace.status === 'ACTIVE') {
      this.workspaceState.setCurrentWorkspace(workspace.id);
      this.showSuccess(`Switched to workspace "${workspace.name}"`);
    }
  }

  isCurrentWorkspace(workspace: Workspace): boolean {
    return this.workspaceState.currentWorkspaceId() === workspace.id;
  }

  // Helpers
  private showSuccess(message: string): void {
    this.successMessage = message;
    setTimeout(() => {
      this.successMessage = null;
    }, 3000);
  }

  clearError(): void {
    this.error = null;
  }

  getStatusBadgeClass(status: WorkspaceStatus): string {
    switch (status) {
      case 'ACTIVE': return 'badge-success';
      case 'ARCHIVED': return 'badge-warning';
      case 'SUSPENDED': return 'badge-danger';
      default: return 'badge-default';
    }
  }

  formatDate(dateString?: string): string {
    if (!dateString) return 'N/A';
    return new Date(dateString).toLocaleDateString('en-US', {
      year: 'numeric',
      month: 'short',
      day: 'numeric',
      hour: '2-digit',
      minute: '2-digit'
    });
  }
}
