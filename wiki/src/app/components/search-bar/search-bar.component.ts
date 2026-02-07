import { Component, EventEmitter, HostListener, OnDestroy, OnInit, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Subject, debounceTime, distinctUntilChanged, takeUntil } from 'rxjs';
import { WikiApiService } from '../../services/wiki-api.service';
import { WikiPage } from '../../models/tree-node.model';

interface SearchResult {
  title: string;
  path: string;
  excerpt: string;
  matchHighlight?: string;
}

@Component({
  selector: 'app-search-bar',
  standalone: true,
  imports: [CommonModule, FormsModule],
  templateUrl: './search-bar.component.html',
  styleUrls: ['./search-bar.component.scss']
})
export class SearchBarComponent implements OnInit, OnDestroy {
  @Output() navigate = new EventEmitter<string>();

  searchQuery: string = '';
  isOpen: boolean = false;
  isLoading: boolean = false;
  results: SearchResult[] = [];
  selectedIndex: number = -1;

  private searchSubject = new Subject<string>();
  private destroy$ = new Subject<void>();

  constructor(private wikiApiService: WikiApiService) {}

  ngOnInit(): void {
    this.searchSubject.pipe(
      debounceTime(300),
      distinctUntilChanged(),
      takeUntil(this.destroy$)
    ).subscribe(query => {
      this.performSearch(query);
    });
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  @HostListener('document:keydown', ['$event'])
  handleKeyboardShortcut(event: KeyboardEvent): void {
    // Handle ⌘K / Ctrl+K to open search
    if ((event.metaKey || event.ctrlKey) && event.key === 'k') {
      event.preventDefault();
      this.openSearch();
    }

    // Handle Escape to close
    if (event.key === 'Escape' && this.isOpen) {
      this.closeSearch();
    }
  }

  onSearchInput(): void {
    if (this.searchQuery.trim().length > 0) {
      this.searchSubject.next(this.searchQuery);
    } else {
      this.results = [];
    }
  }

  onKeyDown(event: KeyboardEvent): void {
    if (!this.isOpen || this.results.length === 0) return;

    switch (event.key) {
      case 'ArrowDown':
        event.preventDefault();
        this.selectedIndex = Math.min(this.selectedIndex + 1, this.results.length - 1);
        break;
      case 'ArrowUp':
        event.preventDefault();
        this.selectedIndex = Math.max(this.selectedIndex - 1, 0);
        break;
      case 'Enter':
        event.preventDefault();
        if (this.selectedIndex >= 0 && this.selectedIndex < this.results.length) {
          this.selectResult(this.results[this.selectedIndex]);
        }
        break;
    }
  }

  openSearch(): void {
    this.isOpen = true;
    this.selectedIndex = -1;
    setTimeout(() => {
      const input = document.querySelector('.search-input') as HTMLInputElement;
      input?.focus();
    }, 100);
  }

  closeSearch(): void {
    this.isOpen = false;
    this.searchQuery = '';
    this.results = [];
    this.selectedIndex = -1;
  }

  selectResult(result: SearchResult): void {
    this.navigate.emit(result.path);
    this.closeSearch();
  }

  onOverlayClick(event: MouseEvent): void {
    if ((event.target as HTMLElement).classList.contains('search-overlay')) {
      this.closeSearch();
    }
  }

  private performSearch(query: string): void {
    if (!query.trim()) {
      this.results = [];
      return;
    }

    this.isLoading = true;
    this.wikiApiService.searchPages(query).pipe(
      takeUntil(this.destroy$)
    ).subscribe({
      next: (pages: WikiPage[]) => {
        this.results = pages.slice(0, 8).map(page => ({
          title: page.title,
          path: page.path,
          excerpt: this.getExcerpt(page.content || '', query),
          matchHighlight: this.highlightMatch(page.title, query)
        }));
        this.isLoading = false;
        this.selectedIndex = this.results.length > 0 ? 0 : -1;
      },
      error: () => {
        this.results = [];
        this.isLoading = false;
      }
    });
  }

  private getExcerpt(content: string, query: string): string {
    const plainText = content.replace(/[#*`\[\]()]/g, '').replace(/\n+/g, ' ');
    const lowerContent = plainText.toLowerCase();
    const lowerQuery = query.toLowerCase();
    const index = lowerContent.indexOf(lowerQuery);

    if (index === -1) {
      return plainText.substring(0, 120) + '...';
    }

    const start = Math.max(0, index - 40);
    const end = Math.min(plainText.length, index + query.length + 80);
    let excerpt = plainText.substring(start, end);

    if (start > 0) excerpt = '...' + excerpt;
    if (end < plainText.length) excerpt = excerpt + '...';

    return excerpt;
  }

  private highlightMatch(text: string, query: string): string {
    if (!query) return text;
    const regex = new RegExp(`(${this.escapeRegex(query)})`, 'gi');
    return text.replace(regex, '<mark>$1</mark>');
  }

  private escapeRegex(string: string): string {
    return string.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
  }

  getShortcutLabel(): string {
    const isMac = navigator.platform.toUpperCase().indexOf('MAC') >= 0;
    return isMac ? '⌘K' : 'Ctrl+K';
  }
}
