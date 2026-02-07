import { Injectable } from '@angular/core';
import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Observable, throwError, of } from 'rxjs';
import { catchError, map, tap } from 'rxjs/operators';
import { TreeNode, WikiPage } from '../models/tree-node.model';
import { environment } from '../../environments/environment';

@Injectable({
  providedIn: 'root'
})
export class WikiApiService {
  private apiUrl = environment.apiUrl;
  private navigationCache: TreeNode[] | null = null;
  private pageCache: Map<string, WikiPage> = new Map();

  constructor(private http: HttpClient) {}

  /**
   * Get navigation tree from API
   */
  getNavigationTree(): Observable<TreeNode[]> {
    if (this.navigationCache) {
      return of(this.navigationCache);
    }

    return this.http.get<TreeNode[]>(`${this.apiUrl}/navigation`).pipe(
      tap(tree => {
        this.navigationCache = tree;
      }),
      catchError(this.handleError)
    );
  }

  /**
   * Get page by path from API
   */
  getPage(path: string): Observable<WikiPage | null> {
    if (this.pageCache.has(path)) {
      return of(this.pageCache.get(path)!);
    }

    return this.http.get<WikiPage>(`${this.apiUrl}/pages/${path}`).pipe(
      tap(page => {
        this.pageCache.set(path, page);
      }),
      catchError(error => {
        if (error.status === 404) {
          return of(null);
        }
        return this.handleError(error);
      })
    );
  }

  /**
   * Get all pages from API
   */
  getAllPages(): Observable<WikiPage[]> {
    return this.http.get<WikiPage[]>(`${this.apiUrl}/pages`).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Search pages
   */
  searchPages(query: string): Observable<WikiPage[]> {
    return this.http.get<WikiPage[]>(`${this.apiUrl}/search`, {
      params: { q: query }
    }).pipe(
      catchError(this.handleError)
    );
  }

  /**
   * Create a new page
   */
  createPage(page: WikiPage): Observable<WikiPage> {
    return this.http.post<WikiPage>(`${this.apiUrl}/pages`, page).pipe(
      tap(created => {
        this.pageCache.set(created.path, created);
      }),
      catchError(this.handleError)
    );
  }

  /**
   * Update an existing page
   */
  updatePage(path: string, page: WikiPage): Observable<WikiPage> {
    return this.http.put<WikiPage>(`${this.apiUrl}/pages/${path}`, page).pipe(
      tap(updated => {
        this.pageCache.set(path, updated);
      }),
      catchError(this.handleError)
    );
  }

  /**
   * Delete a page
   */
  deletePage(path: string): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/pages/${path}`).pipe(
      tap(() => {
        this.pageCache.delete(path);
      }),
      catchError(this.handleError)
    );
  }

  /**
   * Check API health
   */
  checkHealth(): Observable<boolean> {
    return this.http.get<any>(`${this.apiUrl}/health`).pipe(
      map(response => response?.status === 'UP'),
      catchError(() => of(false))
    );
  }

  /**
   * Clear caches
   */
  clearCache(): void {
    this.navigationCache = null;
    this.pageCache.clear();
  }

  private handleError(error: HttpErrorResponse): Observable<never> {
    let errorMessage = 'An error occurred';

    if (error.error instanceof ErrorEvent) {
      // Client-side error
      errorMessage = error.error.message;
    } else {
      // Server-side error
      errorMessage = `Error Code: ${error.status}\nMessage: ${error.message}`;
    }

    console.error('WikiApiService Error:', errorMessage);
    return throwError(() => new Error(errorMessage));
  }
}
