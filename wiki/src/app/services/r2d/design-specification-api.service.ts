import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse, HttpParams } from '@angular/common/http';
import { Observable, throwError } from 'rxjs';
import { catchError } from 'rxjs/operators';
import { DesignSpecification, DesignSpecificationStatus, DesignSpecificationType, DesignSpecificationStats, CreateDesignSpecificationRequest, UpdateDesignSpecificationRequest } from '../../models/r2d/design-specification.model';
import { WorkspaceState } from '../../state/workspace.state';
import { environment } from '../../../environments/environment';

@Injectable({ providedIn: 'root' })
export class DesignSpecificationApiService {
  private baseUrl = environment.apiUrl;

  constructor(private http: HttpClient, private workspaceState: WorkspaceState) {}

  private getApiUrl(): string {
    const workspaceId = this.workspaceState.currentWorkspaceId();
    if (!workspaceId) throw new Error('No workspace selected');
    return `${this.baseUrl}/workspaces/${workspaceId}/r2d/design-specifications`;
  }

  getAll(filters?: { status?: DesignSpecificationStatus; type?: DesignSpecificationType; q?: string }): Observable<DesignSpecification[]> {
    let params = new HttpParams();
    if (filters?.status) params = params.set('status', filters.status);
    if (filters?.type) params = params.set('type', filters.type);
    if (filters?.q) params = params.set('search', filters.q);
    return this.http.get<DesignSpecification[]>(this.getApiUrl(), { params }).pipe(catchError(this.handleError));
  }

  getById(id: string): Observable<DesignSpecification> {
    return this.http.get<DesignSpecification>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  getStatistics(): Observable<DesignSpecificationStats> {
    return this.http.get<DesignSpecificationStats>(`${this.getApiUrl()}/stats`).pipe(catchError(this.handleError));
  }

  create(request: CreateDesignSpecificationRequest): Observable<DesignSpecification> {
    return this.http.post<DesignSpecification>(this.getApiUrl(), request).pipe(catchError(this.handleError));
  }

  update(id: string, request: UpdateDesignSpecificationRequest): Observable<DesignSpecification> {
    return this.http.put<DesignSpecification>(`${this.getApiUrl()}/${id}`, request).pipe(catchError(this.handleError));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.getApiUrl()}/${id}`).pipe(catchError(this.handleError));
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    const errorMessage = error.error?.error || error.error?.message || `Error: ${error.status} - ${error.message}`;
    console.error('DesignSpecificationApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
