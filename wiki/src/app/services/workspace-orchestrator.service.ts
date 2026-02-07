import { Injectable, inject, effect } from '@angular/core';
import { WorkspaceState } from '../state/workspace.state';
import { DigitalProductState } from '../state/business/digital-product.state';
import { IncidentState } from '../state/business/incident.state';
import { ProblemState } from '../state/business/problem.state';
import { ChangeState } from '../state/business/change.state';
import { DigitalProductService } from './business/digital-product.service';
import { IncidentService } from './business/incident.service';
import { ProblemService } from './business/problem.service';
import { ChangeService } from './business/change.service';

/**
 * Workspace Orchestrator Service
 * Manages workspace-scoped state lifecycle.
 * Clears all business state when workspace changes and optionally preloads data.
 */
@Injectable({
  providedIn: 'root'
})
export class WorkspaceOrchestratorService {
  private readonly workspaceState = inject(WorkspaceState);

  // Business states
  private readonly digitalProductState = inject(DigitalProductState);
  private readonly incidentState = inject(IncidentState);
  private readonly problemState = inject(ProblemState);
  private readonly changeState = inject(ChangeState);

  // Business services (for data loading)
  private readonly digitalProductService = inject(DigitalProductService);
  private readonly incidentService = inject(IncidentService);
  private readonly problemService = inject(ProblemService);
  private readonly changeService = inject(ChangeService);

  private previousWorkspaceId: string | null = null;
  private initialized = false;

  constructor() {
    // Set up effect to watch workspace changes
    effect(() => {
      const currentWorkspaceId = this.workspaceState.currentWorkspaceId();

      if (this.initialized && currentWorkspaceId !== this.previousWorkspaceId) {
        this.onWorkspaceChange(currentWorkspaceId);
      }

      this.previousWorkspaceId = currentWorkspaceId;
    });
  }

  /**
   * Initialize the orchestrator
   * Call this during app initialization
   */
  initialize(): void {
    this.initialized = true;
    this.previousWorkspaceId = this.workspaceState.currentWorkspaceId();
  }

  /**
   * Handle workspace change
   * Resets all business state and optionally loads new data
   */
  private onWorkspaceChange(newWorkspaceId: string | null): void {
    // Reset all business state
    this.resetAllBusinessState();

    // If new workspace selected, preload data
    if (newWorkspaceId) {
      this.preloadWorkspaceData();
    }
  }

  /**
   * Reset all workspace-scoped business state
   */
  resetAllBusinessState(): void {
    this.digitalProductState.reset();
    this.incidentState.reset();
    this.problemState.reset();
    this.changeState.reset();
  }

  /**
   * Preload data for the current workspace
   * This is optional - components can load their own data on demand
   */
  preloadWorkspaceData(): void {
    // Optionally preload commonly needed data
    // Components can also load data on demand
    // Uncomment the following to enable preloading:

    // this.digitalProductService.loadProducts().subscribe();
    // this.incidentService.loadIncidents().subscribe();
    // this.problemService.loadProblems().subscribe();
    // this.changeService.loadChanges().subscribe();
  }

  /**
   * Force reload all business data for current workspace
   */
  reloadAllData(): void {
    if (!this.workspaceState.currentWorkspaceId()) {
      return;
    }

    this.digitalProductService.loadProducts().subscribe();
    this.incidentService.loadIncidents().subscribe();
    this.problemService.loadProblems().subscribe();
    this.changeService.loadChanges().subscribe();
  }

  /**
   * Get aggregated loading status across all business states
   */
  isAnyLoading(): boolean {
    return (
      this.digitalProductState.isLoading() ||
      this.incidentState.isLoading() ||
      this.problemState.isLoading() ||
      this.changeState.isLoading()
    );
  }

  /**
   * Get all errors from business states
   */
  getAllErrors(): string[] {
    const errors: string[] = [];

    const dpError = this.digitalProductState.error();
    const incError = this.incidentState.error();
    const probError = this.problemState.error();
    const chgError = this.changeState.error();

    if (dpError) errors.push(`Digital Product: ${dpError}`);
    if (incError) errors.push(`Incident: ${incError}`);
    if (probError) errors.push(`Problem: ${probError}`);
    if (chgError) errors.push(`Change: ${chgError}`);

    return errors;
  }

  /**
   * Clear all errors from business states
   */
  clearAllErrors(): void {
    this.digitalProductState.clearError();
    this.incidentState.clearError();
    this.problemState.clearError();
    this.changeState.clearError();
  }
}
