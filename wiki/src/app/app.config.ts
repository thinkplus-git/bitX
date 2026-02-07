import { ApplicationConfig, APP_INITIALIZER, inject } from '@angular/core';
import { provideRouter } from '@angular/router';
import { provideHttpClient } from '@angular/common/http';

import { routes } from './app.routes';
import { IT4ITService } from './services/system/it4it.service';
import { WorkspaceOrchestratorService } from './services/workspace-orchestrator.service';

/**
 * Initialize IT4IT reference data on app startup
 */
function initializeIT4IT(): () => Promise<void> {
  const it4itService = inject(IT4ITService);
  const orchestratorService = inject(WorkspaceOrchestratorService);

  return () => new Promise<void>((resolve) => {
    // Initialize workspace orchestrator
    orchestratorService.initialize();

    // Load IT4IT reference data (non-blocking)
    it4itService.initialize().subscribe({
      next: () => {
        console.log('IT4IT reference data loaded');
        resolve();
      },
      error: (err) => {
        console.warn('Failed to load IT4IT reference data:', err);
        resolve(); // Don't block app startup on failure
      }
    });
  });
}

export const appConfig: ApplicationConfig = {
  providers: [
    provideRouter(routes),
    provideHttpClient(),
    {
      provide: APP_INITIALIZER,
      useFactory: initializeIT4IT,
      multi: true
    }
  ]
};
