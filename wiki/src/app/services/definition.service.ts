import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError, of, BehaviorSubject } from 'rxjs';
import { catchError, tap, shareReplay } from 'rxjs/operators';
import { Definition, DefinitionStats } from '../models/tree-node.model';
import { environment } from '../../environments/environment';

/**
 * Service for managing definitions/abbreviations.
 * Provides CRUD operations and caching for the glossary system.
 * Used by both the management UI and the auto-tooltip directive.
 */
@Injectable({
  providedIn: 'root'
})
export class DefinitionService {
  private apiUrl = `${environment.apiUrl}/definitions`;

  // Cache for scanning definitions (longest-first order)
  private scanningCache$: Observable<Definition[]> | null = null;

  // BehaviorSubject to notify components when definitions change
  private definitionsChanged$ = new BehaviorSubject<void>(undefined);

  constructor(private http: HttpClient) {}

  /**
   * Observable that emits when definitions are added, updated, or deleted.
   * Components can subscribe to this to refresh their data.
   */
  get onDefinitionsChanged(): Observable<void> {
    return this.definitionsChanged$.asObservable();
  }

  /**
   * Get all definitions ordered by term.
   */
  getAllDefinitions(): Observable<Definition[]> {
    return this.http.get<Definition[]>(this.apiUrl).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Get all definitions ordered by term length (longest first).
   * Used for text scanning with longest-match-first strategy.
   * Results are cached and shared across subscribers.
   */
  getDefinitionsForScanning(): Observable<Definition[]> {
    if (!this.scanningCache$) {
      this.scanningCache$ = this.http.get<Definition[]>(`${this.apiUrl}/scanning`).pipe(
        shareReplay(1),
        catchError(this.handleError)
      );
    }
    return this.scanningCache$;
  }

  /**
   * Get a specific definition by ID.
   */
  getDefinitionById(id: string): Observable<Definition | null> {
    return this.http.get<Definition>(`${this.apiUrl}/${id}`).pipe(
      catchError(error => {
        if (error.status === 404) {
          return of(null);
        }
        return this.handleError(error);
      })
    );
  }

  /**
   * Get a definition by term (case-insensitive).
   */
  getDefinitionByTerm(term: string): Observable<Definition | null> {
    return this.http.get<Definition>(`${this.apiUrl}/term/${encodeURIComponent(term)}`).pipe(
      catchError(error => {
        if (error.status === 404) {
          return of(null);
        }
        return this.handleError(error);
      })
    );
  }

  /**
   * Search definitions by query (searches term, fullForm, description).
   */
  searchDefinitions(query: string): Observable<Definition[]> {
    if (!query || query.trim() === '') {
      return of([]);
    }
    return this.http.get<Definition[]>(`${this.apiUrl}/search`, {
      params: { q: query }
    }).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Get definitions by category.
   */
  getDefinitionsByCategory(category: string): Observable<Definition[]> {
    return this.http.get<Definition[]>(`${this.apiUrl}/category/${encodeURIComponent(category)}`).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Get only abbreviations.
   */
  getAbbreviations(): Observable<Definition[]> {
    return this.http.get<Definition[]>(`${this.apiUrl}/abbreviations`).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Get all unique categories.
   */
  getAllCategories(): Observable<string[]> {
    return this.http.get<string[]>(`${this.apiUrl}/categories`).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Get statistics (total count).
   */
  getStatistics(): Observable<DefinitionStats> {
    return this.http.get<DefinitionStats>(`${this.apiUrl}/stats`).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Create a new definition.
   */
  createDefinition(definition: Partial<Definition>): Observable<Definition> {
    return this.http.post<Definition>(this.apiUrl, definition).pipe(
      tap(() => this.invalidateCache()),
      catchError(this.handleError)
    );
  }

  /**
   * Update an existing definition.
   */
  updateDefinition(id: string, definition: Partial<Definition>): Observable<Definition> {
    return this.http.put<Definition>(`${this.apiUrl}/${id}`, definition).pipe(
      tap(() => this.invalidateCache()),
      catchError(this.handleError)
    );
  }

  /**
   * Delete a definition.
   */
  deleteDefinition(id: string): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`).pipe(
      tap(() => this.invalidateCache()),
      catchError(this.handleError)
    );
  }

  /**
   * Clear the scanning cache and notify subscribers.
   * Called after any create/update/delete operation.
   */
  invalidateCache(): void {
    this.scanningCache$ = null;
    this.definitionsChanged$.next();
  }

  /**
   * Build a regex pattern for matching terms in text.
   * Uses word boundaries and handles case sensitivity.
   */
  buildTermPattern(definitions: Definition[]): RegExp | null {
    if (!definitions || definitions.length === 0) {
      return null;
    }

    // Escape special regex characters in terms
    const escapedTerms = definitions.map(d => {
      const escaped = d.term.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
      return `(${escaped})`;
    });

    // Create pattern with word boundaries
    // Definitions are already sorted by term length (longest first)
    const pattern = `\\b(${escapedTerms.join('|')})\\b`;

    return new RegExp(pattern, 'gi');
  }

  /**
   * Find the matching definition for a term.
   * Used after regex match to get the full definition.
   */
  findDefinitionForTerm(term: string, definitions: Definition[]): Definition | undefined {
    return definitions.find(d => {
      if (d.caseSensitive) {
        return d.term === term;
      }
      return d.term.toLowerCase() === term.toLowerCase();
    });
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    let errorMessage = 'An error occurred';

    if (error.error instanceof ErrorEvent) {
      // Client-side error
      errorMessage = error.error.message;
    } else if (error.error?.error) {
      // Server-side error with message
      errorMessage = error.error.error;
    } else {
      // Server-side error
      errorMessage = `Error Code: ${error.status}\nMessage: ${error.message}`;
    }

    console.error('DefinitionService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
