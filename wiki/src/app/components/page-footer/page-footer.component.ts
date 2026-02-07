import { Component, EventEmitter, Input, Output } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RelatedLink } from '../../models/tree-node.model';

@Component({
  selector: 'app-page-footer',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './page-footer.component.html',
  styleUrls: ['./page-footer.component.scss']
})
export class PageFooterComponent {
  @Input() relatedLinks: RelatedLink[] = [];
  @Input() previousPage: RelatedLink | null = null;
  @Input() nextPage: RelatedLink | null = null;
  @Input() editUrl: string = '';

  @Output() feedback = new EventEmitter<'helpful' | 'not-helpful'>();
  @Output() navigate = new EventEmitter<string>();

  feedbackGiven: 'helpful' | 'not-helpful' | null = null;

  onFeedback(type: 'helpful' | 'not-helpful'): void {
    this.feedbackGiven = type;
    this.feedback.emit(type);
  }

  onNavigate(path: string): void {
    this.navigate.emit(path);
  }

  onEditClick(): void {
    if (this.editUrl) {
      window.open(this.editUrl, '_blank');
    }
  }
}
