import {
  Component,
  Input,
  OnChanges,
  OnDestroy,
  OnInit,
  SimpleChanges,
  Output,
  EventEmitter,
  AfterViewInit
} from '@angular/core';
import { CommonModule } from '@angular/common';
import { TableOfContentsItem } from '../../models/tree-node.model';

@Component({
  selector: 'app-table-of-contents',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './table-of-contents.component.html',
  styleUrls: ['./table-of-contents.component.scss']
})
export class TableOfContentsComponent implements OnInit, OnChanges, OnDestroy, AfterViewInit {
  @Input() content: string = '';
  @Output() sectionClick = new EventEmitter<string>();

  items: TableOfContentsItem[] = [];
  activeId: string = '';

  private observer: IntersectionObserver | null = null;
  private headingElements: Map<string, Element> = new Map();

  ngOnInit(): void {
    this.setupIntersectionObserver();
  }

  ngAfterViewInit(): void {
    this.observeHeadings();
  }

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['content']) {
      this.parseHeadings();
      setTimeout(() => this.observeHeadings(), 100);
    }
  }

  ngOnDestroy(): void {
    this.observer?.disconnect();
  }

  onItemClick(item: TableOfContentsItem): void {
    this.sectionClick.emit(item.id);
    this.scrollToSection(item.id);
  }

  private parseHeadings(): void {
    this.items = [];

    // Parse headings from markdown content
    const headingRegex = /^(#{2,3})\s+(.+)$/gm;
    let match;

    while ((match = headingRegex.exec(this.content)) !== null) {
      const level = match[1].length;
      const text = match[2].trim();
      const id = this.generateId(text);

      this.items.push({
        id,
        text,
        level,
        active: false
      });
    }

    // Set first item as active by default
    if (this.items.length > 0) {
      this.items[0].active = true;
      this.activeId = this.items[0].id;
    }
  }

  private generateId(text: string): string {
    return text
      .toLowerCase()
      .replace(/[^\w\s-]/g, '')
      .replace(/\s+/g, '-')
      .replace(/-+/g, '-')
      .trim();
  }

  private setupIntersectionObserver(): void {
    const options: IntersectionObserverInit = {
      root: null,
      rootMargin: '-80px 0px -70% 0px',
      threshold: 0
    };

    this.observer = new IntersectionObserver((entries) => {
      entries.forEach(entry => {
        if (entry.isIntersecting) {
          const id = entry.target.id;
          this.setActiveItem(id);
        }
      });
    }, options);
  }

  private observeHeadings(): void {
    this.headingElements.clear();

    // Find all h2 and h3 elements in the markdown viewer
    const contentArea = document.querySelector('.markdown-content');
    if (!contentArea) return;

    const headings = contentArea.querySelectorAll('h2, h3');
    headings.forEach(heading => {
      const id = heading.id || this.generateId(heading.textContent || '');
      if (!heading.id) {
        heading.id = id;
      }
      this.headingElements.set(id, heading);
      this.observer?.observe(heading);
    });
  }

  private setActiveItem(id: string): void {
    this.activeId = id;
    this.items.forEach(item => {
      item.active = item.id === id;
    });
  }

  private scrollToSection(id: string): void {
    const element = document.getElementById(id);
    if (element) {
      const headerOffset = 80;
      const elementPosition = element.getBoundingClientRect().top;
      const offsetPosition = elementPosition + window.pageYOffset - headerOffset;

      window.scrollTo({
        top: offsetPosition,
        behavior: 'smooth'
      });
    }
  }

  getItemClass(item: TableOfContentsItem): string {
    const classes = ['toc-item'];
    if (item.level === 3) classes.push('toc-item-nested');
    if (item.id === this.activeId) classes.push('toc-item-active');
    return classes.join(' ');
  }
}
