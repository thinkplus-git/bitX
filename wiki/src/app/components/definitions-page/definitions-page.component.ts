import { Component, OnInit, OnDestroy, ElementRef, ViewChild, AfterViewInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule, ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { Subject, debounceTime, takeUntil } from 'rxjs';
import { Definition } from '../../models/tree-node.model';
import { DefinitionService } from '../../services/definition.service';
import { BadgeComponent } from '../badge/badge.component';

type SortField = 'term' | 'fullForm' | 'category' | 'isAbbreviation';
type SortDirection = 'asc' | 'desc';

interface SortState {
  field: SortField;
  direction: SortDirection;
}

interface LetterGroup {
  letter: string;
  definitions: Definition[];
}

@Component({
  selector: 'app-definitions-page',
  standalone: true,
  imports: [CommonModule, FormsModule, ReactiveFormsModule, BadgeComponent],
  templateUrl: './definitions-page.component.html',
  styleUrls: ['./definitions-page.component.scss']
})
export class DefinitionsPageComponent implements OnInit, OnDestroy, AfterViewInit {
  @ViewChild('letterSlider') letterSlider!: ElementRef<HTMLElement>;
  @ViewChild('contentArea') contentArea!: ElementRef<HTMLElement>;

  definitions: Definition[] = [];
  filteredDefinitions: Definition[] = [];
  groupedDefinitions: LetterGroup[] = [];
  categories: string[] = [];

  // Alphabet navigation
  alphabet: string[] = 'ABCDEFGHIJKLMNOPQRSTUVWXYZ'.split('');
  activeLetter = '';
  availableLetters: Set<string> = new Set();

  // Search and filter
  searchQuery = '';
  selectedCategory = '';

  // Sorting
  sortState: SortState = { field: 'term', direction: 'asc' };

  // Form
  definitionForm!: FormGroup;
  isEditing = false;
  editingId: string | null = null;
  showForm = false;

  // UI State
  isLoading = true;
  isSaving = false;
  error: string | null = null;
  successMessage: string | null = null;

  // Confirmation dialog
  showDeleteConfirm = false;
  deletingDefinition: Definition | null = null;

  private destroy$ = new Subject<void>();
  private search$ = new Subject<string>();

  constructor(
    private definitionService: DefinitionService,
    private fb: FormBuilder
  ) {
    this.initForm();
  }

  ngOnInit(): void {
    this.loadDefinitions();
    this.loadCategories();

    // Debounce search
    this.search$
      .pipe(debounceTime(300), takeUntil(this.destroy$))
      .subscribe(() => this.filterDefinitions());
  }

  ngAfterViewInit(): void {
    // Set up intersection observer for letter sections
    setTimeout(() => this.setupIntersectionObserver(), 500);
  }

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  private initForm(): void {
    this.definitionForm = this.fb.group({
      term: ['', [Validators.required, Validators.minLength(1), Validators.maxLength(100)]],
      fullForm: ['', [Validators.maxLength(255)]],
      description: ['', [Validators.required, Validators.minLength(10), Validators.maxLength(1000)]],
      category: ['', [Validators.maxLength(50)]],
      isAbbreviation: [true],
      caseSensitive: [false]
    });
  }

  loadDefinitions(): void {
    this.isLoading = true;
    this.error = null;

    this.definitionService.getAllDefinitions()
      .pipe(takeUntil(this.destroy$))
      .subscribe({
        next: (definitions) => {
          this.definitions = definitions;
          this.filterDefinitions();
          this.isLoading = false;
        },
        error: (err) => {
          this.error = 'Failed to load definitions. Please try again.';
          this.isLoading = false;
          console.error('Error loading definitions:', err);
        }
      });
  }

  loadCategories(): void {
    this.definitionService.getAllCategories()
      .pipe(takeUntil(this.destroy$))
      .subscribe({
        next: (categories) => {
          this.categories = categories;
        },
        error: (err) => {
          console.error('Error loading categories:', err);
        }
      });
  }

  onSearchChange(): void {
    this.search$.next(this.searchQuery);
  }

  onCategoryChange(): void {
    this.filterDefinitions();
  }

  filterDefinitions(): void {
    let result = [...this.definitions];

    // Filter by search query
    if (this.searchQuery.trim()) {
      const query = this.searchQuery.toLowerCase();
      result = result.filter(d =>
        d.term.toLowerCase().includes(query) ||
        d.fullForm?.toLowerCase().includes(query) ||
        d.description.toLowerCase().includes(query)
      );
    }

    // Filter by category
    if (this.selectedCategory) {
      result = result.filter(d => d.category === this.selectedCategory);
    }

    // Sort
    result = this.sortDefinitions(result);

    this.filteredDefinitions = result;

    // Group by letter
    this.groupByLetter(result);

    // Update available letters
    this.updateAvailableLetters(result);
  }

  private groupByLetter(definitions: Definition[]): void {
    const groups = new Map<string, Definition[]>();

    definitions.forEach(def => {
      const firstChar = def.term.charAt(0).toUpperCase();
      const letter = /[A-Z]/.test(firstChar) ? firstChar : '#';

      if (!groups.has(letter)) {
        groups.set(letter, []);
      }
      groups.get(letter)!.push(def);
    });

    // Convert to array and sort by letter
    this.groupedDefinitions = Array.from(groups.entries())
      .sort((a, b) => {
        if (a[0] === '#') return 1;
        if (b[0] === '#') return -1;
        return a[0].localeCompare(b[0]);
      })
      .map(([letter, defs]) => ({ letter, definitions: defs }));
  }

  private updateAvailableLetters(definitions: Definition[]): void {
    this.availableLetters = new Set(
      definitions.map(d => {
        const firstChar = d.term.charAt(0).toUpperCase();
        return /[A-Z]/.test(firstChar) ? firstChar : '#';
      })
    );
  }

  scrollToLetter(letter: string): void {
    this.activeLetter = letter;
    const element = document.getElementById(`letter-${letter}`);
    if (element) {
      element.scrollIntoView({ behavior: 'smooth', block: 'start' });
    }
  }

  isLetterAvailable(letter: string): boolean {
    return this.availableLetters.has(letter);
  }

  private setupIntersectionObserver(): void {
    const options = {
      root: null,
      rootMargin: '-100px 0px -70% 0px',
      threshold: 0
    };

    const observer = new IntersectionObserver((entries) => {
      entries.forEach(entry => {
        if (entry.isIntersecting) {
          const letter = entry.target.getAttribute('data-letter');
          if (letter) {
            this.activeLetter = letter;
            this.scrollLetterIntoView(letter);
          }
        }
      });
    }, options);

    // Observe all letter sections
    this.groupedDefinitions.forEach(group => {
      const element = document.getElementById(`letter-${group.letter}`);
      if (element) {
        observer.observe(element);
      }
    });
  }

  private scrollLetterIntoView(letter: string): void {
    if (this.letterSlider?.nativeElement) {
      const letterButton = this.letterSlider.nativeElement.querySelector(`[data-letter-btn="${letter}"]`);
      if (letterButton) {
        letterButton.scrollIntoView({ behavior: 'smooth', block: 'nearest', inline: 'center' });
      }
    }
  }

  scrollSlider(direction: 'left' | 'right'): void {
    if (this.letterSlider?.nativeElement) {
      const scrollAmount = 200;
      const container = this.letterSlider.nativeElement;
      container.scrollBy({
        left: direction === 'left' ? -scrollAmount : scrollAmount,
        behavior: 'smooth'
      });
    }
  }

  sortDefinitions(definitions: Definition[]): Definition[] {
    return definitions.sort((a, b) => {
      let compare = 0;

      switch (this.sortState.field) {
        case 'term':
          compare = a.term.toLowerCase().localeCompare(b.term.toLowerCase());
          break;
        case 'fullForm':
          compare = (a.fullForm || '').toLowerCase().localeCompare((b.fullForm || '').toLowerCase());
          break;
        case 'category':
          compare = (a.category || '').toLowerCase().localeCompare((b.category || '').toLowerCase());
          break;
        case 'isAbbreviation':
          compare = (a.isAbbreviation === b.isAbbreviation) ? 0 : (a.isAbbreviation ? -1 : 1);
          break;
      }

      return this.sortState.direction === 'asc' ? compare : -compare;
    });
  }

  onSort(field: SortField): void {
    if (this.sortState.field === field) {
      this.sortState.direction = this.sortState.direction === 'asc' ? 'desc' : 'asc';
    } else {
      this.sortState = { field, direction: 'asc' };
    }
    this.filterDefinitions();
  }

  getSortIcon(field: SortField): string {
    if (this.sortState.field !== field) return 'sort';
    return this.sortState.direction === 'asc' ? 'sort-asc' : 'sort-desc';
  }

  // Form operations
  openAddForm(): void {
    this.isEditing = false;
    this.editingId = null;
    this.definitionForm.reset({
      term: '',
      fullForm: '',
      description: '',
      category: '',
      isAbbreviation: true,
      caseSensitive: false
    });
    this.showForm = true;
    this.clearMessages();
  }

  openEditForm(definition: Definition): void {
    this.isEditing = true;
    this.editingId = definition.id;
    this.definitionForm.patchValue({
      term: definition.term,
      fullForm: definition.fullForm || '',
      description: definition.description,
      category: definition.category || '',
      isAbbreviation: definition.isAbbreviation,
      caseSensitive: definition.caseSensitive
    });
    this.showForm = true;
    this.clearMessages();
  }

  closeForm(): void {
    this.showForm = false;
    this.editingId = null;
    this.isEditing = false;
    this.definitionForm.reset();
    this.clearMessages();
  }

  saveDefinition(): void {
    if (this.definitionForm.invalid) {
      this.definitionForm.markAllAsTouched();
      return;
    }

    this.isSaving = true;
    this.clearMessages();

    const formValue = this.definitionForm.value;
    const definition: Partial<Definition> = {
      term: formValue.term.trim(),
      fullForm: formValue.fullForm?.trim() || undefined,
      description: formValue.description.trim(),
      category: formValue.category?.trim() || undefined,
      isAbbreviation: formValue.isAbbreviation,
      caseSensitive: formValue.caseSensitive
    };

    const operation = this.isEditing && this.editingId
      ? this.definitionService.updateDefinition(this.editingId, definition)
      : this.definitionService.createDefinition(definition);

    operation.pipe(takeUntil(this.destroy$)).subscribe({
      next: () => {
        this.successMessage = this.isEditing
          ? 'Definition updated successfully!'
          : 'Definition created successfully!';
        this.isSaving = false;
        this.closeForm();
        this.loadDefinitions();
        this.loadCategories();
      },
      error: (err) => {
        this.error = err.message || 'Failed to save definition. Please try again.';
        this.isSaving = false;
      }
    });
  }

  // Delete operations
  confirmDelete(definition: Definition): void {
    this.deletingDefinition = definition;
    this.showDeleteConfirm = true;
    this.clearMessages();
  }

  cancelDelete(): void {
    this.deletingDefinition = null;
    this.showDeleteConfirm = false;
  }

  deleteDefinition(): void {
    if (!this.deletingDefinition) return;

    const id = this.deletingDefinition.id;
    this.isSaving = true;

    this.definitionService.deleteDefinition(id)
      .pipe(takeUntil(this.destroy$))
      .subscribe({
        next: () => {
          this.successMessage = 'Definition deleted successfully!';
          this.isSaving = false;
          this.cancelDelete();
          this.loadDefinitions();
          this.loadCategories();
        },
        error: (err) => {
          this.error = err.message || 'Failed to delete definition. Please try again.';
          this.isSaving = false;
          this.cancelDelete();
        }
      });
  }

  clearMessages(): void {
    this.error = null;
    this.successMessage = null;
  }

  // Helpers
  getFieldError(fieldName: string): string {
    const control = this.definitionForm.get(fieldName);
    if (!control || !control.errors || !control.touched) return '';

    if (control.errors['required']) return `${this.capitalize(fieldName)} is required`;
    if (control.errors['minlength']) {
      return `${this.capitalize(fieldName)} must be at least ${control.errors['minlength'].requiredLength} characters`;
    }
    if (control.errors['maxlength']) {
      return `${this.capitalize(fieldName)} cannot exceed ${control.errors['maxlength'].requiredLength} characters`;
    }
    return '';
  }

  private capitalize(str: string): string {
    return str.charAt(0).toUpperCase() + str.slice(1);
  }

  trackById(index: number, item: Definition): string {
    return item.id;
  }
}
