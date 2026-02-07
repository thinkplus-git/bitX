import { Component, Input, OnChanges, SimpleChanges } from '@angular/core';
import { CommonModule } from '@angular/common';
import { DomSanitizer, SafeHtml } from '@angular/platform-browser';
import { marked } from 'marked';
import { AutoTooltipDirective } from '../../directives/auto-tooltip.directive';

@Component({
  selector: 'app-markdown-viewer',
  standalone: true,
  imports: [CommonModule, AutoTooltipDirective],
  templateUrl: './markdown-viewer.component.html',
  styleUrls: ['./markdown-viewer.component.scss']
})
export class MarkdownViewerComponent implements OnChanges {
  @Input() content: string = '';
  @Input() title: string = '';

  renderedContent: SafeHtml = '';

  constructor(private sanitizer: DomSanitizer) {
    // Configure marked options
    marked.setOptions({
      gfm: true,
      breaks: true
    });
  }

  ngOnChanges(changes: SimpleChanges): void {
    if (changes['content']) {
      this.renderMarkdown();
    }
  }

  private renderMarkdown(): void {
    if (this.content) {
      const html = marked.parse(this.content) as string;
      this.renderedContent = this.sanitizer.bypassSecurityTrustHtml(html);
    } else {
      this.renderedContent = '';
    }
  }
}
