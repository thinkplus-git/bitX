import { Injectable, signal, computed } from '@angular/core';
import { Incident, IncidentStatus, IncidentSeverity, IncidentStats } from '../../models/business/incident.model';

/**
 * Incident State Management
 * Workspace-scoped state for Incidents (D2C value stream)
 */
@Injectable({
  providedIn: 'root'
})
export class IncidentState {
  // Core state signals
  private readonly _incidents = signal<Incident[]>([]);
  private readonly _selectedIncidentId = signal<string | null>(null);
  private readonly _stats = signal<IncidentStats | null>(null);
  private readonly _isLoading = signal<boolean>(false);
  private readonly _error = signal<string | null>(null);
  private readonly _filters = signal<{
    status?: IncidentStatus;
    severity?: IncidentSeverity;
    q?: string;
  }>({});

  // Public readonly signals
  readonly incidents = this._incidents.asReadonly();
  readonly selectedIncidentId = this._selectedIncidentId.asReadonly();
  readonly stats = this._stats.asReadonly();
  readonly isLoading = this._isLoading.asReadonly();
  readonly error = this._error.asReadonly();
  readonly filters = this._filters.asReadonly();

  // Computed signals
  readonly selectedIncident = computed(() => {
    const id = this._selectedIncidentId();
    if (!id) return null;
    return this._incidents().find(i => i.id === id) || null;
  });

  readonly incidentCount = computed(() => this._incidents().length);

  readonly openIncidents = computed(() =>
    this._incidents().filter(i =>
      i.status === IncidentStatus.NEW ||
      i.status === IncidentStatus.IN_PROGRESS
    )
  );

  readonly criticalIncidents = computed(() =>
    this._incidents().filter(i => i.severity === IncidentSeverity.CRITICAL)
  );

  readonly incidentsByStatus = computed(() => {
    const map = new Map<IncidentStatus, Incident[]>();
    Object.values(IncidentStatus).forEach(status => {
      map.set(status, this._incidents().filter(i => i.status === status));
    });
    return map;
  });

  readonly incidentsBySeverity = computed(() => {
    const map = new Map<IncidentSeverity, Incident[]>();
    Object.values(IncidentSeverity).forEach(severity => {
      map.set(severity, this._incidents().filter(i => i.severity === severity));
    });
    return map;
  });

  readonly hasIncidents = computed(() => this._incidents().length > 0);

  readonly hasOpenIncidents = computed(() => this.openIncidents().length > 0);

  readonly hasCriticalIncidents = computed(() => this.criticalIncidents().length > 0);

  // State mutation methods
  setIncidents(incidents: Incident[]): void {
    this._incidents.set(incidents);
  }

  addIncident(incident: Incident): void {
    this._incidents.update(incidents => [...incidents, incident]);
  }

  updateIncident(id: string, updates: Partial<Incident>): void {
    this._incidents.update(incidents =>
      incidents.map(i => i.id === id ? { ...i, ...updates } : i)
    );
  }

  removeIncident(id: string): void {
    this._incidents.update(incidents => incidents.filter(i => i.id !== id));
    if (this._selectedIncidentId() === id) {
      this._selectedIncidentId.set(null);
    }
  }

  setSelectedIncident(id: string | null): void {
    this._selectedIncidentId.set(id);
  }

  setStats(stats: IncidentStats): void {
    this._stats.set(stats);
  }

  setFilters(filters: { status?: IncidentStatus; severity?: IncidentSeverity; q?: string }): void {
    this._filters.set(filters);
  }

  clearFilters(): void {
    this._filters.set({});
  }

  setLoading(loading: boolean): void {
    this._isLoading.set(loading);
  }

  setError(error: string | null): void {
    this._error.set(error);
  }

  clearError(): void {
    this._error.set(null);
  }

  // Lookup methods
  getIncidentById(id: string): Incident | undefined {
    return this._incidents().find(i => i.id === id);
  }

  // Reset state (called on workspace change)
  reset(): void {
    this._incidents.set([]);
    this._selectedIncidentId.set(null);
    this._stats.set(null);
    this._isLoading.set(false);
    this._error.set(null);
    this._filters.set({});
  }
}
