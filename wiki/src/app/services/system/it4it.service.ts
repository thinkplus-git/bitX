import { Injectable, inject } from '@angular/core';
import { Observable, tap, catchError, forkJoin, of, map } from 'rxjs';
import { IT4ITApiService } from './it4it-api.service';
import { IT4ITState } from '../../state/system/it4it.state';
import {
  ValueStream,
  Capability,
  DataObjectSchema,
  ValueStreamStage,
  IT4ITStats
} from '../../models/system/it4it.model';

/**
 * IT4IT Facade Service
 * Orchestrates API calls and state updates for IT4IT reference data
 */
@Injectable({
  providedIn: 'root'
})
export class IT4ITService {
  private readonly api = inject(IT4ITApiService);
  private readonly state = inject(IT4ITState);

  /**
   * Initialize IT4IT reference data
   * Loads all value streams, capabilities, data objects, and stages
   */
  initialize(): Observable<boolean> {
    if (this.state.isInitialized()) {
      return of(true);
    }

    this.state.setLoading(true);
    this.state.clearError();

    return forkJoin({
      valueStreams: this.api.getAllValueStreams(true),
      capabilities: this.api.getAllCapabilities(),
      dataObjects: this.api.getAllDataObjectSchemas(),
      stages: this.api.getAllValueStreamStages()
    }).pipe(
      tap(({ valueStreams, capabilities, dataObjects, stages }) => {
        this.state.setValueStreams(valueStreams);
        this.state.setCapabilities(capabilities);
        this.state.setDataObjectSchemas(dataObjects);
        this.state.setStages(stages);
        this.state.setLoading(false);
      }),
      map(() => true),
      catchError(error => {
        this.state.setError(error.message);
        this.state.setLoading(false);
        return of(false);
      })
    );
  }

  /**
   * Get all value streams with optional relationships
   */
  loadValueStreams(includeRelationships = false): Observable<ValueStream[]> {
    this.state.setLoading(true);
    return this.api.getAllValueStreams(includeRelationships).pipe(
      tap(valueStreams => {
        this.state.setValueStreams(valueStreams);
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
   * Get value stream by ID
   */
  getValueStreamById(id: string, includeRelationships = false): Observable<ValueStream | null> {
    return this.api.getValueStreamById(id, includeRelationships).pipe(
      catchError(() => of(null))
    );
  }

  /**
   * Get value stream by abbreviation (S2P, R2D, R2F, D2C)
   */
  getValueStreamByAbbreviation(abbreviation: string): Observable<ValueStream | null> {
    return this.api.getValueStreamByAbbreviation(abbreviation).pipe(
      catchError(() => of(null))
    );
  }

  /**
   * Load all capabilities with optional filters
   */
  loadCapabilities(filters?: { valueStreamId?: string; category?: string; q?: string }): Observable<Capability[]> {
    this.state.setLoading(true);
    return this.api.getAllCapabilities(filters).pipe(
      tap(capabilities => {
        this.state.setCapabilities(capabilities);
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
   * Get capability by ID
   */
  getCapabilityById(id: string): Observable<Capability | null> {
    return this.api.getCapabilityById(id).pipe(
      catchError(() => of(null))
    );
  }

  /**
   * Get capability by name
   */
  getCapabilityByName(name: string): Observable<Capability | null> {
    return this.api.getCapabilityByName(name).pipe(
      catchError(() => of(null))
    );
  }

  /**
   * Load all data object schemas with optional filters
   */
  loadDataObjectSchemas(filters?: { valueStreamId?: string; category?: string; q?: string }): Observable<DataObjectSchema[]> {
    this.state.setLoading(true);
    return this.api.getAllDataObjectSchemas(filters).pipe(
      tap(schemas => {
        this.state.setDataObjectSchemas(schemas);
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
   * Get data object schema by ID
   */
  getDataObjectSchemaById(id: string): Observable<DataObjectSchema | null> {
    return this.api.getDataObjectSchemaById(id).pipe(
      catchError(() => of(null))
    );
  }

  /**
   * Get data object schema by name
   */
  getDataObjectSchemaByName(name: string): Observable<DataObjectSchema | null> {
    return this.api.getDataObjectSchemaByName(name).pipe(
      catchError(() => of(null))
    );
  }

  /**
   * Load all value stream stages
   */
  loadStages(valueStreamId?: string): Observable<ValueStreamStage[]> {
    this.state.setLoading(true);
    return this.api.getAllValueStreamStages(valueStreamId).pipe(
      tap(stages => {
        this.state.setStages(stages);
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
   * Get statistics
   */
  getStatistics(): Observable<IT4ITStats | null> {
    return this.api.getStatistics().pipe(
      catchError(() => of(null))
    );
  }

  /**
   * Reset state
   */
  reset(): void {
    this.state.reset();
  }
}
