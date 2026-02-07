import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import {
  ValueStream,
  Capability,
  DataObjectSchema,
  ValueStreamStage,
  IT4ITStats
} from '../../models/system/it4it.model';
import { environment } from '../../../environments/environment';

/**
 * IT4IT Reference API Service
 * Provides read-only access to IT4IT schema definitions (global/system data)
 */
@Injectable({
  providedIn: 'root'
})
export class IT4ITApiService {
  private apiUrl = `${environment.apiUrl}/system/it4it`;

  constructor(private http: HttpClient) {}

  // ==================== VALUE STREAMS ====================

  getAllValueStreams(includeRelationships: boolean = false): Observable<ValueStream[]> {
    let params = new HttpParams();
    if (includeRelationships) {
      params = params.set('includeRelationships', 'true');
    }
    return this.http.get<ValueStream[]>(`${this.apiUrl}/value-streams`, { params }).pipe(
      catchError(this.handleError)
    );
  }

  getValueStreamById(id: string, includeRelationships: boolean = false): Observable<ValueStream> {
    let params = new HttpParams();
    if (includeRelationships) {
      params = params.set('includeRelationships', 'true');
    }
    return this.http.get<ValueStream>(`${this.apiUrl}/value-streams/${id}`, { params }).pipe(
      catchError(this.handleError)
    );
  }

  getValueStreamByAbbreviation(abbreviation: string): Observable<ValueStream> {
    return this.http.get<ValueStream>(`${this.apiUrl}/value-streams/abbreviation/${abbreviation}`).pipe(
      catchError(this.handleError)
    );
  }

  // ==================== CAPABILITIES ====================

  getAllCapabilities(filters?: {
    valueStreamId?: string;
    category?: string;
    q?: string;
  }): Observable<Capability[]> {
    let params = new HttpParams();
    if (filters?.valueStreamId) params = params.set('valueStreamId', filters.valueStreamId);
    if (filters?.category) params = params.set('category', filters.category);
    if (filters?.q) params = params.set('q', filters.q);

    return this.http.get<Capability[]>(`${this.apiUrl}/capabilities`, { params }).pipe(
      catchError(this.handleError)
    );
  }

  getCapabilityById(id: string): Observable<Capability> {
    return this.http.get<Capability>(`${this.apiUrl}/capabilities/${id}`).pipe(
      catchError(this.handleError)
    );
  }

  getCapabilityByName(name: string): Observable<Capability> {
    return this.http.get<Capability>(`${this.apiUrl}/capabilities/name/${encodeURIComponent(name)}`).pipe(
      catchError(this.handleError)
    );
  }

  // ==================== DATA OBJECT SCHEMAS ====================

  getAllDataObjectSchemas(filters?: {
    valueStreamId?: string;
    category?: string;
    q?: string;
  }): Observable<DataObjectSchema[]> {
    let params = new HttpParams();
    if (filters?.valueStreamId) params = params.set('valueStreamId', filters.valueStreamId);
    if (filters?.category) params = params.set('category', filters.category);
    if (filters?.q) params = params.set('q', filters.q);

    return this.http.get<DataObjectSchema[]>(`${this.apiUrl}/data-objects`, { params }).pipe(
      catchError(this.handleError)
    );
  }

  getDataObjectSchemaById(id: string): Observable<DataObjectSchema> {
    return this.http.get<DataObjectSchema>(`${this.apiUrl}/data-objects/${id}`).pipe(
      catchError(this.handleError)
    );
  }

  getDataObjectSchemaByName(name: string): Observable<DataObjectSchema> {
    return this.http.get<DataObjectSchema>(`${this.apiUrl}/data-objects/name/${encodeURIComponent(name)}`).pipe(
      catchError(this.handleError)
    );
  }

  // ==================== VALUE STREAM STAGES ====================

  getAllValueStreamStages(valueStreamId?: string): Observable<ValueStreamStage[]> {
    let params = new HttpParams();
    if (valueStreamId) params = params.set('valueStreamId', valueStreamId);

    return this.http.get<ValueStreamStage[]>(`${this.apiUrl}/stages`, { params }).pipe(
      catchError(this.handleError)
    );
  }

  getValueStreamStageById(id: string): Observable<ValueStreamStage> {
    return this.http.get<ValueStreamStage>(`${this.apiUrl}/stages/${id}`).pipe(
      catchError(this.handleError)
    );
  }

  // ==================== STATISTICS ====================

  getStatistics(): Observable<IT4ITStats> {
    return this.http.get<IT4ITStats>(`${this.apiUrl}/stats`).pipe(
      catchError(this.handleError)
    );
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    let errorMessage = 'An error occurred';

    if (error.error instanceof ErrorEvent) {
      errorMessage = error.error.message;
    } else if (error.error?.error) {
      errorMessage = error.error.error;
    } else {
      errorMessage = `Error Code: ${error.status}\nMessage: ${error.message}`;
    }

    console.error('IT4ITApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
