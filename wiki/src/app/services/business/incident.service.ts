import { Injectable, inject } from '@angular/core';
import { Observable, tap, catchError, of, map } from 'rxjs';
import { IncidentApiService } from './incident-api.service';
import { IncidentState } from '../../state/business/incident.state';
import {
  Incident,
  IncidentStatus,
  IncidentSeverity,
  IncidentStats,
  CreateIncidentRequest,
  UpdateIncidentRequest
} from '../../models/business/incident.model';

/**
 * Incident Facade Service
 * Orchestrates API calls and state updates for Incidents
 */
@Injectable({
  providedIn: 'root'
})
export class IncidentService {
  private readonly api = inject(IncidentApiService);
  private readonly state = inject(IncidentState);

  /**
   * Load all incidents with optional filters
   */
  loadIncidents(filters?: { status?: IncidentStatus; severity?: IncidentSeverity; q?: string }): Observable<Incident[]> {
    this.state.setLoading(true);
    this.state.clearError();

    if (filters) {
      this.state.setFilters(filters);
    }

    return this.api.getAllIncidents(filters).pipe(
      tap(incidents => {
        this.state.setIncidents(incidents);
        this.state.setLoading(false);
      }),
      catchError(error => {
        this.state.setError(error.message);
        this.state.setLoading(false);
        return of([]);
      })
    );
  }

  /**
   * Get incident by ID
   */
  getIncidentById(id: string): Observable<Incident | null> {
    return this.api.getIncidentById(id).pipe(
      tap(incident => {
        if (incident) {
          this.state.setSelectedIncident(incident.id);
        }
      }),
      catchError(() => of(null))
    );
  }

  /**
   * Load statistics
   */
  loadStatistics(): Observable<IncidentStats | null> {
    return this.api.getStatistics().pipe(
      tap(stats => {
        if (stats) {
          this.state.setStats(stats);
        }
      }),
      catchError(() => of(null))
    );
  }

  /**
   * Create a new incident
   */
  createIncident(request: CreateIncidentRequest): Observable<Incident | null> {
    this.state.setLoading(true);
    this.state.clearError();

    return this.api.createIncident(request).pipe(
      tap(incident => {
        this.state.addIncident(incident);
        this.state.setSelectedIncident(incident.id);
        this.state.setLoading(false);
      }),
      catchError(error => {
        this.state.setError(error.message);
        this.state.setLoading(false);
        return of(null);
      })
    );
  }

  /**
   * Update an existing incident
   */
  updateIncident(id: string, request: UpdateIncidentRequest): Observable<Incident | null> {
    this.state.setLoading(true);
    this.state.clearError();

    return this.api.updateIncident(id, request).pipe(
      tap(incident => {
        this.state.updateIncident(id, incident);
        this.state.setLoading(false);
      }),
      catchError(error => {
        this.state.setError(error.message);
        this.state.setLoading(false);
        return of(null);
      })
    );
  }

  /**
   * Delete an incident
   */
  deleteIncident(id: string): Observable<boolean> {
    this.state.setLoading(true);
    this.state.clearError();

    return this.api.deleteIncident(id).pipe(
      tap(() => {
        this.state.removeIncident(id);
        this.state.setLoading(false);
      }),
      catchError(error => {
        this.state.setError(error.message);
        this.state.setLoading(false);
        return of(undefined);
      }),
      map(() => true)
    );
  }

  /**
   * Select an incident
   */
  selectIncident(id: string | null): void {
    this.state.setSelectedIncident(id);
  }

  /**
   * Apply filters
   */
  applyFilters(filters: { status?: IncidentStatus; severity?: IncidentSeverity; q?: string }): void {
    this.state.setFilters(filters);
    this.loadIncidents(filters).subscribe();
  }

  /**
   * Clear filters
   */
  clearFilters(): void {
    this.state.clearFilters();
    this.loadIncidents().subscribe();
  }

  /**
   * Reset state (called on workspace change)
   */
  reset(): void {
    this.state.reset();
  }
}
