import {
  Component,
  Input,
  Output,
  EventEmitter,
  OnDestroy,
  ElementRef,
  HostListener,
  AfterViewInit,
  ChangeDetectorRef,
  ChangeDetectionStrategy
} from '@angular/core';
import { CommonModule } from '@angular/common';
import { Definition } from '../../models/tree-node.model';

/**
 * WCAG-Compliant Accessible Tooltip Component
 *
 * Implements WCAG 2.1 guidelines:
 * - 1.4.13: Content on Hover or Focus (dismissable, hoverable, persistent)
 * - 3.1.3: Unusual Words (provides definitions)
 * - 3.1.4: Abbreviations (expands abbreviations)
 *
 * Features:
 * - role="tooltip" for screen readers
 * - aria-describedby connection
 * - Dismissable via Escape key
 * - Hoverable without closing
 * - Persistent while interacting
 * - Keyboard accessible
 * - Focus management
 */
@Component({
  selector: 'app-accessible-tooltip',
  standalone: true,
  imports: [CommonModule],
  templateUrl: './accessible-tooltip.component.html',
  styleUrls: ['./accessible-tooltip.component.scss'],
  changeDetection: ChangeDetectionStrategy.OnPush
})
export class AccessibleTooltipComponent implements AfterViewInit, OnDestroy {
  @Input() definition!: Definition;
  @Input() triggerId!: string;
  @Input() position: { top: number; left: number } = { top: 0, left: 0 };
  @Input() isFirstOccurrence: boolean = false;

  @Output() dismissed = new EventEmitter<void>();
  @Output() tooltipHovered = new EventEmitter<boolean>();

  tooltipId: string = '';
  isHovered: boolean = false;
  private dismissTimeout: ReturnType<typeof setTimeout> | null = null;

  constructor(
    private elementRef: ElementRef<HTMLElement>,
    private cdr: ChangeDetectorRef
  ) {}

  ngAfterViewInit(): void {
    this.tooltipId = `tooltip-${this.triggerId}`;
    this.positionTooltip();
    this.cdr.detectChanges();
  }

  ngOnDestroy(): void {
    this.clearDismissTimeout();
  }

  /**
   * Handle Escape key to dismiss tooltip (WCAG 1.4.13 - dismissable)
   */
  @HostListener('document:keydown.escape')
  onEscapeKey(): void {
    this.dismiss();
  }

  /**
   * Handle mouse enter on tooltip (WCAG 1.4.13 - hoverable)
   */
  onTooltipMouseEnter(): void {
    this.isHovered = true;
    this.clearDismissTimeout();
    this.tooltipHovered.emit(true);
  }

  /**
   * Handle mouse leave from tooltip
   */
  onTooltipMouseLeave(): void {
    this.isHovered = false;
    this.tooltipHovered.emit(false);
    // Small delay before dismissing to allow moving back to trigger
    this.dismissTimeout = setTimeout(() => {
      this.dismiss();
    }, 100);
  }

  /**
   * Cancel pending dismiss (when mouse moves back to trigger)
   */
  cancelDismiss(): void {
    this.clearDismissTimeout();
  }

  /**
   * Dismiss the tooltip
   */
  dismiss(): void {
    this.dismissed.emit();
  }

  /**
   * Get the full tooltip text combining fullForm and description
   */
  get tooltipText(): string {
    const parts: string[] = [];

    if (this.definition.fullForm) {
      parts.push(this.definition.fullForm);
    }

    if (this.definition.description) {
      parts.push(this.definition.description);
    }

    return parts.join(' - ');
  }

  /**
   * Get display format based on whether it's an abbreviation
   */
  get displayTitle(): string {
    if (this.definition.isAbbreviation && this.definition.fullForm) {
      return `${this.definition.term}: ${this.definition.fullForm}`;
    }
    return this.definition.term;
  }

  /**
   * Position tooltip to avoid viewport overflow
   */
  private positionTooltip(): void {
    const tooltip = this.elementRef.nativeElement.querySelector('.tooltip') as HTMLElement;
    if (!tooltip) return;

    const viewportWidth = window.innerWidth;
    const viewportHeight = window.innerHeight;
    const tooltipRect = tooltip.getBoundingClientRect();

    // Adjust horizontal position if overflowing
    let left = this.position.left;
    if (left + tooltipRect.width > viewportWidth - 16) {
      left = viewportWidth - tooltipRect.width - 16;
    }
    if (left < 16) {
      left = 16;
    }

    // Adjust vertical position if overflowing
    let top = this.position.top;
    if (top + tooltipRect.height > viewportHeight - 16) {
      // Show above the trigger instead
      top = this.position.top - tooltipRect.height - 8;
    }
    if (top < 16) {
      top = 16;
    }

    tooltip.style.left = `${left}px`;
    tooltip.style.top = `${top}px`;
  }

  private clearDismissTimeout(): void {
    if (this.dismissTimeout) {
      clearTimeout(this.dismissTimeout);
      this.dismissTimeout = null;
    }
  }
}
