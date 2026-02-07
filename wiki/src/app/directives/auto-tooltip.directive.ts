import {
  Directive,
  Input,
  OnInit,
  OnDestroy,
  ElementRef,
  ApplicationRef,
  ComponentRef,
  createComponent,
  EnvironmentInjector,
  Renderer2,
  inject
} from '@angular/core';
import { Subscription, take } from 'rxjs';
import { Definition } from '../models/tree-node.model';
import { DefinitionService } from '../services/definition.service';
import { AccessibleTooltipComponent } from '../components/accessible-tooltip/accessible-tooltip.component';

/**
 * AutoTooltip Directive
 *
 * Automatically scans content for defined terms/abbreviations and adds
 * accessible tooltips following WCAG guidelines.
 *
 * WCAG Compliance:
 * - 3.1.3 (Unusual Words): Provides definitions for specialized terms
 * - 3.1.4 (Abbreviations): Expands abbreviations with <abbr> elements
 * - H28: Uses <abbr> element with title attribute
 * - G97: First occurrence expansion (tracked per page)
 *
 * Usage:
 * <div appAutoTooltip>Content with terms to scan</div>
 */
@Directive({
  selector: '[appAutoTooltip]',
  standalone: true
})
export class AutoTooltipDirective implements OnInit, OnDestroy {
  /**
   * Whether to enable first-occurrence expansion (WCAG G97)
   * Disabled by default to avoid text duplication
   */
  @Input() expandFirstOccurrence: boolean = false;

  /**
   * Custom CSS class to apply to wrapped terms
   */
  @Input() termClass: string = 'tooltip-term';

  private definitionService = inject(DefinitionService);
  private elementRef = inject(ElementRef);
  private renderer = inject(Renderer2);
  private appRef = inject(ApplicationRef);
  private injector = inject(EnvironmentInjector);

  private definitions: Definition[] = [];
  private subscription = new Subscription();
  private observer: MutationObserver | null = null;
  private activeTooltip: ComponentRef<AccessibleTooltipComponent> | null = null;
  private processedNodes = new WeakSet<Node>();
  private firstOccurrences = new Set<string>();
  private termElements = new Map<string, HTMLElement[]>();
  private hideTimeout: ReturnType<typeof setTimeout> | null = null;
  private isTooltipHovered = false;

  ngOnInit(): void {
    // Load definitions and scan content
    this.loadDefinitionsAndScan();

    // Subscribe to definition changes
    this.subscription.add(
      this.definitionService.onDefinitionsChanged.subscribe(() => {
        this.resetAndRescan();
      })
    );

    // Set up MutationObserver for dynamic content
    this.setupMutationObserver();
  }

  ngOnDestroy(): void {
    this.subscription.unsubscribe();
    this.destroyTooltip();
    this.disconnectObserver();
    this.clearHideTimeout();
  }

  private loadDefinitionsAndScan(): void {
    this.definitionService.getDefinitionsForScanning()
      .pipe(take(1))
      .subscribe(definitions => {
        this.definitions = definitions;
        this.scanContent();
      });
  }

  private resetAndRescan(): void {
    // Remove previously added markup
    this.unwrapTerms();
    this.processedNodes = new WeakSet();
    this.firstOccurrences.clear();
    this.termElements.clear();

    // Reload and rescan
    this.loadDefinitionsAndScan();
  }

  private scanContent(): void {
    if (this.definitions.length === 0) return;

    const element = this.elementRef.nativeElement as HTMLElement;
    this.scanElement(element);
  }

  private scanElement(element: HTMLElement): void {
    // Walk through all text nodes
    const walker = document.createTreeWalker(
      element,
      NodeFilter.SHOW_TEXT,
      {
        acceptNode: (node) => {
          // Skip already processed nodes
          if (this.processedNodes.has(node)) {
            return NodeFilter.FILTER_REJECT;
          }

          // Skip nodes in certain elements
          const parent = node.parentElement;
          if (parent) {
            const tagName = parent.tagName.toLowerCase();
            if (['script', 'style', 'code', 'pre', 'abbr', 'a', 'button', 'input', 'textarea'].includes(tagName)) {
              return NodeFilter.FILTER_REJECT;
            }
            // Skip already wrapped terms
            if (parent.classList.contains(this.termClass)) {
              return NodeFilter.FILTER_REJECT;
            }
          }

          return NodeFilter.FILTER_ACCEPT;
        }
      }
    );

    const textNodes: Text[] = [];
    let node: Node | null;
    while ((node = walker.nextNode())) {
      textNodes.push(node as Text);
    }

    // Process text nodes
    textNodes.forEach(textNode => this.processTextNode(textNode));
  }

  private processTextNode(textNode: Text): void {
    const text = textNode.textContent;
    if (!text || text.trim().length === 0) return;

    this.processedNodes.add(textNode);

    // Find all term matches in this text node
    const matches = this.findMatches(text);
    if (matches.length === 0) return;

    // Create fragment with wrapped terms
    const fragment = document.createDocumentFragment();
    let lastIndex = 0;

    // Sort matches by position
    matches.sort((a, b) => a.start - b.start);

    for (const match of matches) {
      // Add text before match
      if (match.start > lastIndex) {
        fragment.appendChild(document.createTextNode(text.substring(lastIndex, match.start)));
      }

      // Create wrapped term element
      const termElement = this.createTermElement(match.text, match.definition);
      fragment.appendChild(termElement);

      lastIndex = match.end;
    }

    // Add remaining text
    if (lastIndex < text.length) {
      fragment.appendChild(document.createTextNode(text.substring(lastIndex)));
    }

    // Replace text node with fragment
    const parent = textNode.parentNode;
    if (parent) {
      parent.replaceChild(fragment, textNode);
    }
  }

  private findMatches(text: string): Array<{ start: number; end: number; text: string; definition: Definition }> {
    const matches: Array<{ start: number; end: number; text: string; definition: Definition }> = [];
    const usedRanges: Array<{ start: number; end: number }> = [];

    // Definitions are already sorted by term length (longest first)
    for (const definition of this.definitions) {
      const term = definition.term;
      const flags = definition.caseSensitive ? 'g' : 'gi';
      const escapedTerm = term.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
      const regex = new RegExp(`\\b${escapedTerm}\\b`, flags);

      let match: RegExpExecArray | null;
      while ((match = regex.exec(text)) !== null) {
        const start = match.index;
        const end = start + match[0].length;

        // Check if this range overlaps with any already used range
        const overlaps = usedRanges.some(range =>
          (start >= range.start && start < range.end) ||
          (end > range.start && end <= range.end) ||
          (start <= range.start && end >= range.end)
        );

        if (!overlaps) {
          matches.push({
            start,
            end,
            text: match[0],
            definition
          });
          usedRanges.push({ start, end });
        }
      }
    }

    return matches;
  }

  private createTermElement(matchedText: string, definition: Definition): HTMLElement {
    const isFirstOccurrence = !this.firstOccurrences.has(definition.id);
    if (isFirstOccurrence) {
      this.firstOccurrences.add(definition.id);
    }

    // Use <abbr> for abbreviations (WCAG H28), <span> for other terms
    const tagName = definition.isAbbreviation ? 'abbr' : 'span';
    const element = this.renderer.createElement(tagName) as HTMLElement;

    // Generate unique ID for aria-describedby
    const triggerId = `term-${definition.id}-${Date.now()}-${Math.random().toString(36).substr(2, 9)}`;
    element.id = triggerId;

    // Add classes
    this.renderer.addClass(element, this.termClass);
    if (isFirstOccurrence && this.expandFirstOccurrence) {
      this.renderer.addClass(element, 'first-occurrence');
    }

    // Set attributes
    element.setAttribute('tabindex', '0');
    element.setAttribute('role', 'button');
    element.setAttribute('aria-haspopup', 'true');
    element.setAttribute('data-definition-id', definition.id);

    // Set title attribute for basic tooltip (WCAG H28)
    if (definition.isAbbreviation && definition.fullForm) {
      element.title = definition.fullForm;
    } else if (definition.description) {
      element.title = definition.description;
    }

    // Always keep the original matched text (no expansion to avoid duplication)
    element.textContent = matchedText;

    // Add event listeners
    this.renderer.listen(element, 'mouseenter', (event) => this.showTooltip(event, definition, triggerId, isFirstOccurrence));
    this.renderer.listen(element, 'mouseleave', () => this.scheduleHideTooltip());
    this.renderer.listen(element, 'focus', (event) => this.showTooltip(event, definition, triggerId, isFirstOccurrence));
    this.renderer.listen(element, 'blur', () => this.hideTooltip());
    this.renderer.listen(element, 'click', (event) => this.toggleTooltip(event, definition, triggerId, isFirstOccurrence));

    // Track elements for cleanup
    if (!this.termElements.has(definition.id)) {
      this.termElements.set(definition.id, []);
    }
    this.termElements.get(definition.id)!.push(element);

    return element;
  }

  private showTooltip(
    event: MouseEvent | FocusEvent,
    definition: Definition,
    triggerId: string,
    isFirstOccurrence: boolean
  ): void {
    this.clearHideTimeout();

    // If showing the same tooltip, just cancel hide
    if (this.activeTooltip?.instance.triggerId === triggerId) {
      return;
    }

    // Destroy existing tooltip
    this.destroyTooltip();

    // Calculate position
    const target = event.target as HTMLElement;
    const rect = target.getBoundingClientRect();
    const position = {
      top: rect.bottom + window.scrollY + 8,
      left: rect.left + window.scrollX
    };

    // Create tooltip component
    const tooltipRef = createComponent(AccessibleTooltipComponent, {
      environmentInjector: this.injector
    });

    // Set inputs
    tooltipRef.instance.definition = definition;
    tooltipRef.instance.triggerId = triggerId;
    tooltipRef.instance.position = position;
    tooltipRef.instance.isFirstOccurrence = isFirstOccurrence;

    // Subscribe to outputs
    tooltipRef.instance.dismissed.subscribe(() => this.hideTooltip());
    tooltipRef.instance.tooltipHovered.subscribe((hovered: boolean) => {
      this.isTooltipHovered = hovered;
      if (!hovered) {
        this.scheduleHideTooltip();
      } else {
        this.clearHideTimeout();
      }
    });

    // Attach to DOM
    this.appRef.attachView(tooltipRef.hostView);
    const tooltipElement = tooltipRef.location.nativeElement;
    document.body.appendChild(tooltipElement);

    // Set aria-describedby on trigger
    target.setAttribute('aria-describedby', `tooltip-${triggerId}`);

    this.activeTooltip = tooltipRef;
  }

  private toggleTooltip(
    event: MouseEvent,
    definition: Definition,
    triggerId: string,
    isFirstOccurrence: boolean
  ): void {
    event.preventDefault();
    if (this.activeTooltip?.instance.triggerId === triggerId) {
      this.hideTooltip();
    } else {
      this.showTooltip(event, definition, triggerId, isFirstOccurrence);
    }
  }

  private scheduleHideTooltip(): void {
    this.clearHideTimeout();
    // Increased delay for better usability - gives user time to move to tooltip
    this.hideTimeout = setTimeout(() => {
      if (!this.isTooltipHovered) {
        this.hideTooltip();
      }
    }, 300);
  }

  private hideTooltip(): void {
    this.clearHideTimeout();
    this.destroyTooltip();
  }

  private destroyTooltip(): void {
    if (this.activeTooltip) {
      // Remove aria-describedby from trigger
      const triggerId = this.activeTooltip.instance.triggerId;
      const trigger = document.getElementById(triggerId);
      if (trigger) {
        trigger.removeAttribute('aria-describedby');
      }

      // Destroy component
      this.appRef.detachView(this.activeTooltip.hostView);
      this.activeTooltip.destroy();
      this.activeTooltip = null;
    }
    this.isTooltipHovered = false;
  }

  private clearHideTimeout(): void {
    if (this.hideTimeout) {
      clearTimeout(this.hideTimeout);
      this.hideTimeout = null;
    }
  }

  private unwrapTerms(): void {
    this.termElements.forEach((elements) => {
      elements.forEach(element => {
        const parent = element.parentNode;
        if (parent) {
          // Replace element with its text content
          const textNode = document.createTextNode(element.textContent || '');
          parent.replaceChild(textNode, element);
        }
      });
    });
    this.termElements.clear();
  }

  private setupMutationObserver(): void {
    this.observer = new MutationObserver((mutations) => {
      let shouldRescan = false;

      for (const mutation of mutations) {
        if (mutation.type === 'childList') {
          // Check for new nodes that aren't our wrapped terms
          for (const node of Array.from(mutation.addedNodes)) {
            if (node.nodeType === Node.ELEMENT_NODE) {
              const element = node as HTMLElement;
              if (!element.classList.contains(this.termClass)) {
                shouldRescan = true;
                break;
              }
            } else if (node.nodeType === Node.TEXT_NODE && !this.processedNodes.has(node)) {
              shouldRescan = true;
              break;
            }
          }
        }

        if (shouldRescan) break;
      }

      if (shouldRescan) {
        // Debounce rescanning
        setTimeout(() => this.scanContent(), 100);
      }
    });

    this.observer.observe(this.elementRef.nativeElement, {
      childList: true,
      subtree: true
    });
  }

  private disconnectObserver(): void {
    if (this.observer) {
      this.observer.disconnect();
      this.observer = null;
    }
  }
}
