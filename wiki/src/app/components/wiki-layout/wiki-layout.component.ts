import { Component, OnInit, OnDestroy, ChangeDetectorRef, NgZone, inject } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';
import { TreeViewComponent } from '../tree-view/tree-view.component';
import { MarkdownViewerComponent } from '../markdown-viewer/markdown-viewer.component';
import { DashboardComponent } from '../dashboard/dashboard.component';
import { SearchBarComponent } from '../search-bar/search-bar.component';
import { TableOfContentsComponent } from '../table-of-contents/table-of-contents.component';
import { PageFooterComponent } from '../page-footer/page-footer.component';
import { DefinitionsPageComponent } from '../definitions-page/definitions-page.component';
import { ThemeToggleComponent } from '../theme-toggle/theme-toggle.component';
import { FactSheetComponent, FactSheetData } from '../fact-sheet/fact-sheet.component';
import { WorkspaceSelectorComponent } from '../workspace-selector/workspace-selector.component';
import { WorkspaceManagementComponent } from '../workspace-management/workspace-management.component';
import { DigitalProductsComponent } from '../it4it/digital-products/digital-products.component';
import { DigitalProductDetailComponent } from '../it4it/digital-product-detail/digital-product-detail.component';
import { IncidentsComponent } from '../it4it/incidents/incidents.component';
import { ProblemsComponent } from '../it4it/problems/problems.component';
import { ChangesComponent } from '../it4it/changes/changes.component';
import { It4itDashboardComponent } from '../it4it/dashboard/it4it-dashboard.component';
import { ValueStreamComponent } from '../it4it/value-stream/value-stream.component';
import { WikiApiService } from '../../services/wiki-api.service';
import { WorkspaceState } from '../../state/workspace.state';
import { WikiService } from '../../services/wiki.service';
import { ThemeService } from '../../services/theme.service';
import { FactSheetService } from '../../services/fact-sheet.service';
import { WorkspaceOrchestratorService } from '../../services/workspace-orchestrator.service';
import { TreeNode, WikiPage, RelatedLink } from '../../models/tree-node.model';
import { Workspace } from '../../models/workspace.model';
import { Subject, takeUntil } from 'rxjs';
import { environment } from '../../../environments/environment';

@Component({
  selector: 'app-wiki-layout',
  standalone: true,
  imports: [
    CommonModule,
    RouterModule,
    TreeViewComponent,
    MarkdownViewerComponent,
    DashboardComponent,
    SearchBarComponent,
    TableOfContentsComponent,
    PageFooterComponent,
    DefinitionsPageComponent,
    ThemeToggleComponent,
    FactSheetComponent,
    WorkspaceSelectorComponent,
    WorkspaceManagementComponent,
    DigitalProductsComponent,
    DigitalProductDetailComponent,
    IncidentsComponent,
    ProblemsComponent,
    ChangesComponent,
    It4itDashboardComponent,
    ValueStreamComponent
  ],
  templateUrl: './wiki-layout.component.html',
  styleUrls: ['./wiki-layout.component.scss']
})
export class WikiLayoutComponent implements OnInit, OnDestroy {
  navigationItems: TreeNode[] = [];
  currentPageTitle: string = '';
  currentPageContent: string = '';
  currentPagePath: string = '';
  sidebarCollapsed: boolean = false;

  // Sidebar resize properties
  sidebarWidth: number = 280;
  readonly minSidebarWidth = 180;
  readonly maxSidebarWidth = 400;
  isResizing: boolean = false;
  private resizeStartX: number = 0;
  private resizeStartWidth: number = 0;

  // Page footer data
  relatedLinks: RelatedLink[] = [];
  previousPage: RelatedLink | null = null;
  nextPage: RelatedLink | null = null;

  // Fact sheet data
  currentFactSheet: FactSheetData | null = null;

  // Flat list of navigable pages for prev/next
  private flatPageList: { title: string; path: string }[] = [];

  // Loading and error states
  isLoadingNavigation: boolean = true;
  isLoadingPage: boolean = false;
  navigationError: string | null = null;
  pageError: string | null = null;
  useApi: boolean = true;

  private destroy$ = new Subject<void>();

  private readonly orchestrator = inject(WorkspaceOrchestratorService);

  constructor(
    private wikiApiService: WikiApiService,
    private wikiService: WikiService,
    private themeService: ThemeService,
    private factSheetService: FactSheetService,
    public workspaceState: WorkspaceState,
    private cdr: ChangeDetectorRef,
    private ngZone: NgZone
  ) {}

  onWorkspaceChange(workspace: Workspace | null): void {
    console.log('Workspace changed:', workspace?.name);
    // Optionally refresh data when workspace changes
  }

  ngOnInit(): void {
    this.loadSidebarWidth();
    this.loadNavigation();
  }

  // Sidebar resize methods
  private loadSidebarWidth(): void {
    const savedWidth = localStorage.getItem('sidebarWidth');
    if (savedWidth) {
      const width = parseInt(savedWidth, 10);
      if (width >= this.minSidebarWidth && width <= this.maxSidebarWidth) {
        this.sidebarWidth = width;
      }
    }
  }

  private saveSidebarWidth(): void {
    localStorage.setItem('sidebarWidth', this.sidebarWidth.toString());
  }

  onResizeStart(event: MouseEvent): void {
    this.isResizing = true;
    this.resizeStartX = event.clientX;
    this.resizeStartWidth = this.sidebarWidth;
    document.body.style.cursor = 'col-resize';
    document.body.style.userSelect = 'none';

    // Add global listeners
    document.addEventListener('mousemove', this.onResizeMove);
    document.addEventListener('mouseup', this.onResizeEnd);
  }

  private onResizeMove = (event: MouseEvent): void => {
    if (!this.isResizing) return;

    const delta = event.clientX - this.resizeStartX;
    let newWidth = this.resizeStartWidth + delta;

    // Clamp to min/max
    newWidth = Math.max(this.minSidebarWidth, Math.min(this.maxSidebarWidth, newWidth));

    this.ngZone.run(() => {
      this.sidebarWidth = newWidth;
      this.cdr.detectChanges();
    });
  };

  private onResizeEnd = (): void => {
    this.isResizing = false;
    document.body.style.cursor = '';
    document.body.style.userSelect = '';

    // Remove global listeners
    document.removeEventListener('mousemove', this.onResizeMove);
    document.removeEventListener('mouseup', this.onResizeEnd);

    // Save the width
    this.saveSidebarWidth();
  };

  ngOnDestroy(): void {
    this.destroy$.next();
    this.destroy$.complete();
  }

  private loadNavigation(): void {
    this.isLoadingNavigation = true;
    this.navigationError = null;

    // First check if API is available
    this.wikiApiService.checkHealth()
      .pipe(takeUntil(this.destroy$))
      .subscribe({
        next: (isHealthy) => {
          if (isHealthy) {
            this.useApi = true;
            this.loadNavigationFromApi();
          } else {
            console.warn('API not available, falling back to local service');
            this.useApi = false;
            this.loadNavigationFromLocal();
          }
        },
        error: () => {
          console.warn('API health check failed, falling back to local service');
          this.useApi = false;
          this.loadNavigationFromLocal();
        }
      });
  }

  private loadNavigationFromApi(): void {
    this.wikiApiService.getNavigationTree()
      .pipe(takeUntil(this.destroy$))
      .subscribe({
        next: (tree) => {
          this.ngZone.run(() => {
            this.navigationItems = tree;
            this.buildFlatPageList(tree);
            this.isLoadingNavigation = false;
            this.cdr.detectChanges();
            this.loadPage('dashboard');
          });
        },
        error: (error) => {
          console.error('Failed to load navigation from API:', error);
          // Fall back to local service
          this.ngZone.run(() => {
            this.useApi = false;
            this.loadNavigationFromLocal();
          });
        }
      });
  }

  private loadNavigationFromLocal(): void {
    this.ngZone.run(() => {
      this.navigationItems = this.wikiService.getNavigationTree();
      this.buildFlatPageList(this.navigationItems);
      this.isLoadingNavigation = false;
      this.cdr.detectChanges();
      this.loadPage('dashboard');
    });
  }

  private buildFlatPageList(items: TreeNode[]): void {
    this.flatPageList = [];
    this.flattenTree(items);
  }

  private flattenTree(items: TreeNode[]): void {
    for (const item of items) {
      if (item.path) {
        this.flatPageList.push({ title: item.text, path: item.path });
      }
      if (item.children) {
        this.flattenTree(item.children);
      }
    }
  }

  onNavigationItemClick(item: TreeNode): void {
    if (item.path) {
      this.loadPage(item.path);
      this.updateSelection(this.navigationItems, item.id);
    }
  }

  onSearchNavigate(path: string): void {
    this.loadPage(path);
    // Find and select the item in navigation
    const item = this.findItemByPath(this.navigationItems, path);
    if (item) {
      this.updateSelection(this.navigationItems, item.id);
      // Expand parent nodes
      this.expandParentsOfPath(this.navigationItems, path);
    }
  }

  private findItemByPath(items: TreeNode[], path: string): TreeNode | null {
    for (const item of items) {
      if (item.path === path) {
        return item;
      }
      if (item.children) {
        const found = this.findItemByPath(item.children, path);
        if (found) return found;
      }
    }
    return null;
  }

  private expandParentsOfPath(items: TreeNode[], targetPath: string): boolean {
    for (const item of items) {
      if (item.path === targetPath) {
        return true;
      }
      if (item.children) {
        const foundInChildren = this.expandParentsOfPath(item.children, targetPath);
        if (foundInChildren) {
          item.expanded = true;
          return true;
        }
      }
    }
    return false;
  }

  private loadPage(path: string): void {
    this.currentPagePath = path;
    this.isLoadingPage = true;
    this.pageError = null;

    // Special pages that don't need API loading
    if (path === 'workspaces' || path === 'admin/workspaces') {
      this.currentPageTitle = 'Workspace Management';
      this.isLoadingPage = false;
      return;
    }

    // IT4IT Dashboard
    if (this.showIt4itDashboard) {
      this.currentPageTitle = 'IT4IT Dashboard';
      this.isLoadingPage = false;
      return;
    }

    // IT4IT Value Stream pages
    if (this.showValueStream) {
      const streamNames: Record<string, string> = {
        's2p': 'Strategy to Portfolio',
        'r2d': 'Requirement to Deploy',
        'r2f': 'Request to Fulfill',
        'd2c': 'Detect to Correct'
      };
      this.currentPageTitle = streamNames[this.currentValueStream] || 'Value Stream';
      this.isLoadingPage = false;
      return;
    }

    // IT4IT Entity pages
    if (this.showDigitalProducts) {
      this.currentPageTitle = 'Digital Products';
      this.isLoadingPage = false;
      return;
    }
    if (this.showIncidents) {
      this.currentPageTitle = 'Incidents';
      this.isLoadingPage = false;
      return;
    }
    if (this.showProblems) {
      this.currentPageTitle = 'Problems';
      this.isLoadingPage = false;
      return;
    }
    if (this.showChanges) {
      this.currentPageTitle = 'Changes';
      this.isLoadingPage = false;
      return;
    }

    if (this.useApi) {
      this.loadPageFromApi(path);
    } else {
      this.loadPageFromLocal(path);
    }
  }

  private loadPageFromApi(path: string): void {
    this.wikiApiService.getPage(path)
      .pipe(takeUntil(this.destroy$))
      .subscribe({
        next: (page) => {
          this.ngZone.run(() => {
            if (page) {
              this.currentPageTitle = page.title;
              this.currentPageContent = page.content || '';
              this.updatePageNavigation(path, page);
            } else {
              this.pageError = 'Page not found';
              this.currentPageTitle = 'Not Found';
              this.currentPageContent = '';
            }
            this.isLoadingPage = false;
            this.cdr.detectChanges();
          });
        },
        error: (error) => {
          console.error('Failed to load page from API:', error);
          // Try local fallback
          this.ngZone.run(() => {
            this.loadPageFromLocal(path);
          });
        }
      });
  }

  private loadPageFromLocal(path: string): void {
    const page = this.wikiService.getPage(path);
    if (page) {
      this.currentPageTitle = page.title;
      this.currentPageContent = page.content || '';
      this.updatePageNavigation(path, page);
    } else {
      this.pageError = 'Page not found';
      this.currentPageTitle = 'Not Found';
      this.currentPageContent = '';
    }
    this.isLoadingPage = false;
  }

  private updatePageNavigation(path: string, page: WikiPage): void {
    // Find current page index
    const currentIndex = this.flatPageList.findIndex(p => p.path === path);

    // Set previous/next pages
    this.previousPage = currentIndex > 0 ? this.flatPageList[currentIndex - 1] : null;
    this.nextPage = currentIndex < this.flatPageList.length - 1 ? this.flatPageList[currentIndex + 1] : null;

    // Load fact sheet if available
    this.currentFactSheet = this.factSheetService.getFactSheet(path);

    // Set related links from page data or generate some defaults
    if (page.relatedPages && page.relatedPages.length > 0) {
      this.relatedLinks = page.relatedPages
        .map(relatedPath => {
          const relatedPage = this.flatPageList.find(p => p.path === relatedPath);
          return relatedPage ? { title: relatedPage.title, path: relatedPage.path } : null;
        })
        .filter((link): link is RelatedLink => link !== null);
    } else {
      // Default: suggest next few pages if available
      this.relatedLinks = [];
      if (this.nextPage) {
        this.relatedLinks.push(this.nextPage);
      }
      const nextNextIndex = currentIndex + 2;
      if (nextNextIndex < this.flatPageList.length) {
        this.relatedLinks.push(this.flatPageList[nextNextIndex]);
      }
    }
  }

  onPageNavigate(path: string): void {
    this.onSearchNavigate(path);
  }

  onFeedback(type: 'helpful' | 'not-helpful'): void {
    // In a real app, this would send feedback to an API
    console.log(`Page feedback: ${type} for ${this.currentPagePath}`);
  }

  onSectionClick(sectionId: string): void {
    // Handled by TableOfContentsComponent internally
    console.log(`Section clicked: ${sectionId}`);
  }

  get showDashboard(): boolean {
    return this.currentPagePath === 'dashboard';
  }

  get showGlossary(): boolean {
    return this.currentPagePath === 'glossary' ||
           this.currentPagePath === 'requirements/glossary' ||
           this.currentPagePath.endsWith('/glossary');
  }

  get showWorkspaceManagement(): boolean {
    return this.currentPagePath === 'workspaces' ||
           this.currentPagePath === 'admin/workspaces';
  }

  get showDigitalProducts(): boolean {
    return (this.currentPagePath === 'digital-products' ||
           this.currentPagePath === 'it4it/digital-products' ||
           this.currentPagePath === 'r2d/digital-products') &&
           !this.showProductDetail;
  }

  get showProductDetail(): boolean {
    return this.currentPagePath.startsWith('digital-products/') &&
           this.currentPagePath !== 'digital-products';
  }

  get currentProductId(): string {
    const match = this.currentPagePath.match(/digital-products\/([^/]+)/);
    return match ? match[1] : '';
  }

  get showIncidents(): boolean {
    return this.currentPagePath === 'incidents' ||
           this.currentPagePath === 'it4it/incidents' ||
           this.currentPagePath === 'd2c/incidents';
  }

  get showProblems(): boolean {
    return this.currentPagePath === 'problems' ||
           this.currentPagePath === 'it4it/problems' ||
           this.currentPagePath === 'd2c/problems';
  }

  get showChanges(): boolean {
    return this.currentPagePath === 'changes' ||
           this.currentPagePath === 'it4it/changes' ||
           this.currentPagePath === 'd2c/changes';
  }

  get showIT4ITEntity(): boolean {
    return this.showDigitalProducts || this.showProductDetail ||
           this.showIncidents || this.showProblems || this.showChanges;
  }

  get showIt4itDashboard(): boolean {
    return this.currentPagePath === 'it4it' ||
           this.currentPagePath === 'it4it/dashboard';
  }

  get showValueStream(): boolean {
    return this.currentPagePath.startsWith('it4it/s2p') ||
           this.currentPagePath.startsWith('it4it/r2d') ||
           this.currentPagePath.startsWith('it4it/r2f') ||
           this.currentPagePath.startsWith('it4it/d2c');
  }

  get currentValueStream(): string {
    if (this.currentPagePath.startsWith('it4it/s2p')) return 's2p';
    if (this.currentPagePath.startsWith('it4it/r2d')) return 'r2d';
    if (this.currentPagePath.startsWith('it4it/r2f')) return 'r2f';
    if (this.currentPagePath.startsWith('it4it/d2c')) return 'd2c';
    return '';
  }

  get isLoading(): boolean {
    return this.isLoadingNavigation || this.isLoadingPage;
  }

  get hasError(): boolean {
    return this.navigationError !== null || this.pageError !== null;
  }

  get showTableOfContents(): boolean {
    // Show TOC for regular pages with content, not for dashboard
    return !this.showDashboard && this.currentPageContent.length > 500;
  }

  get showFactSheet(): boolean {
    return this.currentFactSheet !== null && !this.showDashboard && !this.showGlossary;
  }

  private updateSelection(items: TreeNode[], selectedId: string): void {
    items.forEach(item => {
      item.selected = item.id === selectedId;
      if (item.children) {
        this.updateSelection(item.children, selectedId);
      }
    });
  }

  toggleSidebar(): void {
    this.sidebarCollapsed = !this.sidebarCollapsed;
  }

  retryLoad(): void {
    this.wikiApiService.clearCache();
    this.loadNavigation();
  }
}
