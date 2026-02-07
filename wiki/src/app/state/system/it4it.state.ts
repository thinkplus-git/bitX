import { Injectable, signal, computed } from '@angular/core';
import {
  ValueStream,
  Capability,
  DataObjectSchema,
  ValueStreamStage
} from '../../models/system/it4it.model';

/**
 * IT4IT Reference State Management
 * Global state for IT4IT reference architecture data (read-only system data)
 */
@Injectable({
  providedIn: 'root'
})
export class IT4ITState {
  // Core state signals
  private readonly _valueStreams = signal<ValueStream[]>([]);
  private readonly _capabilities = signal<Capability[]>([]);
  private readonly _dataObjectSchemas = signal<DataObjectSchema[]>([]);
  private readonly _stages = signal<ValueStreamStage[]>([]);
  private readonly _isLoading = signal<boolean>(false);
  private readonly _error = signal<string | null>(null);

  // Public readonly signals
  readonly valueStreams = this._valueStreams.asReadonly();
  readonly capabilities = this._capabilities.asReadonly();
  readonly dataObjectSchemas = this._dataObjectSchemas.asReadonly();
  readonly stages = this._stages.asReadonly();
  readonly isLoading = this._isLoading.asReadonly();
  readonly error = this._error.asReadonly();

  // Computed signals for value streams
  readonly s2pValueStream = computed(() =>
    this._valueStreams().find(vs => vs.abbreviation === 'S2P') || null
  );

  readonly r2dValueStream = computed(() =>
    this._valueStreams().find(vs => vs.abbreviation === 'R2D') || null
  );

  readonly r2fValueStream = computed(() =>
    this._valueStreams().find(vs => vs.abbreviation === 'R2F') || null
  );

  readonly d2cValueStream = computed(() =>
    this._valueStreams().find(vs => vs.abbreviation === 'D2C') || null
  );

  // Computed signals for filtering by value stream
  readonly capabilitiesByValueStream = computed(() => {
    const map = new Map<string, Capability[]>();
    this._capabilities().forEach(cap => {
      if (cap.valueStreamId) {
        const existing = map.get(cap.valueStreamId) || [];
        map.set(cap.valueStreamId, [...existing, cap]);
      }
    });
    return map;
  });

  readonly dataObjectsByValueStream = computed(() => {
    const map = new Map<string, DataObjectSchema[]>();
    this._dataObjectSchemas().forEach(obj => {
      if (obj.valueStreamId) {
        const existing = map.get(obj.valueStreamId) || [];
        map.set(obj.valueStreamId, [...existing, obj]);
      }
    });
    return map;
  });

  readonly stagesByValueStream = computed(() => {
    const map = new Map<string, ValueStreamStage[]>();
    this._stages().forEach(stage => {
      const existing = map.get(stage.valueStreamId) || [];
      map.set(stage.valueStreamId, [...existing, stage]);
    });
    return map;
  });

  // Computed signals for categories
  readonly dataObjectCategories = computed(() => {
    const categories = new Set<string>();
    this._dataObjectSchemas().forEach(obj => {
      if (obj.category) categories.add(obj.category);
    });
    return Array.from(categories).sort();
  });

  readonly capabilityCategories = computed(() => {
    const categories = new Set<string>();
    this._capabilities().forEach(cap => {
      if (cap.category) categories.add(cap.category);
    });
    return Array.from(categories).sort();
  });

  // State check signals
  readonly isInitialized = computed(() =>
    this._valueStreams().length > 0 &&
    this._capabilities().length > 0 &&
    this._dataObjectSchemas().length > 0
  );

  // State mutation methods
  setValueStreams(valueStreams: ValueStream[]): void {
    this._valueStreams.set(valueStreams);
  }

  setCapabilities(capabilities: Capability[]): void {
    this._capabilities.set(capabilities);
  }

  setDataObjectSchemas(schemas: DataObjectSchema[]): void {
    this._dataObjectSchemas.set(schemas);
  }

  setStages(stages: ValueStreamStage[]): void {
    this._stages.set(stages);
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
  getValueStreamById(id: string): ValueStream | undefined {
    return this._valueStreams().find(vs => vs.id === id);
  }

  getValueStreamByAbbreviation(abbreviation: string): ValueStream | undefined {
    return this._valueStreams().find(vs => vs.abbreviation === abbreviation);
  }

  getCapabilityById(id: string): Capability | undefined {
    return this._capabilities().find(cap => cap.id === id);
  }

  getCapabilitiesForValueStream(valueStreamId: string): Capability[] {
    return this._capabilities().filter(cap => cap.valueStreamId === valueStreamId);
  }

  getDataObjectById(id: string): DataObjectSchema | undefined {
    return this._dataObjectSchemas().find(obj => obj.id === id);
  }

  getDataObjectsForValueStream(valueStreamId: string): DataObjectSchema[] {
    return this._dataObjectSchemas().filter(obj => obj.valueStreamId === valueStreamId);
  }

  getStagesForValueStream(valueStreamId: string): ValueStreamStage[] {
    return this._stages()
      .filter(stage => stage.valueStreamId === valueStreamId)
      .sort((a, b) => a.sortOrder - b.sortOrder);
  }

  // Reset state
  reset(): void {
    this._valueStreams.set([]);
    this._capabilities.set([]);
    this._dataObjectSchemas.set([]);
    this._stages.set([]);
    this._isLoading.set(false);
    this._error.set(null);
  }
}
