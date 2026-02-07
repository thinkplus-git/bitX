import { Component, OnInit, Output, EventEmitter, effect } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Workspace } from '../../models/workspace.model';
import { WorkspaceState } from '../../state/workspace.state';
import { WorkspaceApiService } from '../../services/workspace-api.service';

@Component({
  selector: 'app-workspace-selector',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './workspace-selector.component.html',
  styleUrls: ['./workspace-selector.component.scss']
})
export class WorkspaceSelectorComponent implements OnInit {
  @Output() workspaceChange = new EventEmitter<Workspace | null>();

  isDropdownOpen = false;
  isLoading = false;
  error: string | null = null;

  constructor(
    public workspaceState: WorkspaceState,
    private workspaceApiService: WorkspaceApiService
  ) {
    // React to workspace changes
    effect(() => {
      const currentWorkspace = this.workspaceState.currentWorkspace();
      this.workspaceChange.emit(currentWorkspace);
    });
  }

  ngOnInit(): void {
    this.loadWorkspaces();
  }

  loadWorkspaces(): void {
    this.isLoading = true;
    this.error = null;

    this.workspaceApiService.initialize().subscribe({
      next: () => {
        this.isLoading = false;
      },
      error: (err) => {
        this.isLoading = false;
        this.error = err.message;
        console.error('Failed to load workspaces:', err);
      }
    });
  }

  toggleDropdown(): void {
    this.isDropdownOpen = !this.isDropdownOpen;
  }

  closeDropdown(): void {
    this.isDropdownOpen = false;
  }

  selectWorkspace(workspace: Workspace): void {
    this.workspaceState.setCurrentWorkspace(workspace.id);
    this.closeDropdown();
  }

  get currentWorkspace(): Workspace | null {
    return this.workspaceState.currentWorkspace();
  }

  get workspaces(): Workspace[] {
    return this.workspaceState.activeWorkspaces();
  }

  onKeydown(event: KeyboardEvent): void {
    if (event.key === 'Escape') {
      this.closeDropdown();
    } else if (event.key === 'Enter' || event.key === ' ') {
      this.toggleDropdown();
      event.preventDefault();
    }
  }

  onItemKeydown(event: KeyboardEvent, workspace: Workspace): void {
    if (event.key === 'Enter' || event.key === ' ') {
      this.selectWorkspace(workspace);
      event.preventDefault();
    }
  }
}
