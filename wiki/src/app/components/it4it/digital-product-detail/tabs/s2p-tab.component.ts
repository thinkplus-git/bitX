import { Component, Input, Output, EventEmitter } from '@angular/core';
import { CommonModule } from '@angular/common';
import { S2PArtifacts } from '../../../../models/product-health.model';

@Component({
  selector: 'app-s2p-tab',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="tab-content">
      <div class="section">
        <div class="section-header">
          <h3>Strategies</h3>
          <button class="add-btn" (click)="onCreate('strategy')">+ Add Strategy</button>
        </div>
        @if (artifacts?.strategies?.length) {
          <div class="artifact-list">
            @for (item of artifacts!.strategies; track item.id) {
              <div class="artifact-card">
                <span class="artifact-id">{{ item.id }}</span>
                <span class="artifact-name">{{ item.name }}</span>
              </div>
            }
          </div>
        } @else {
          <div class="empty-state">
            <p>No strategies linked to this product.</p>
            <button class="link-btn" (click)="onCreate('strategy')">Add your first strategy</button>
          </div>
        }
      </div>

      <div class="section">
        <div class="section-header">
          <h3>Initiatives</h3>
          <button class="add-btn" (click)="onCreate('initiative')">+ Add Initiative</button>
        </div>
        @if (artifacts?.initiatives?.length) {
          <div class="artifact-list">
            @for (item of artifacts!.initiatives; track item.id) {
              <div class="artifact-card">
                <span class="artifact-id">{{ item.id }}</span>
                <span class="artifact-name">{{ item.name }}</span>
              </div>
            }
          </div>
        } @else {
          <div class="empty-state">
            <p>No initiatives linked to this product.</p>
            <button class="link-btn" (click)="onCreate('initiative')">Add your first initiative</button>
          </div>
        }
      </div>

      <div class="section">
        <div class="section-header">
          <h3>Demands</h3>
          <button class="add-btn" (click)="onCreate('demand')">+ Add Demand</button>
        </div>
        @if (artifacts?.demands?.length) {
          <div class="artifact-list">
            @for (item of artifacts!.demands; track item.id) {
              <div class="artifact-card">
                <span class="artifact-id">{{ item.id }}</span>
                <span class="artifact-name">{{ item.name }}</span>
              </div>
            }
          </div>
        } @else {
          <div class="empty-state">
            <p>No demands linked to this product.</p>
            <button class="link-btn" (click)="onCreate('demand')">Add your first demand</button>
          </div>
        }
      </div>

      <div class="section">
        <div class="section-header">
          <h3>Policies</h3>
          <button class="add-btn" (click)="onCreate('policy')">+ Add Policy</button>
        </div>
        @if (artifacts?.policies?.length) {
          <div class="artifact-list">
            @for (item of artifacts!.policies; track item.id) {
              <div class="artifact-card">
                <span class="artifact-id">{{ item.id }}</span>
                <span class="artifact-name">{{ item.name }}</span>
              </div>
            }
          </div>
        } @else {
          <div class="empty-state">
            <p>No policies linked to this product.</p>
            <button class="link-btn" (click)="onCreate('policy')">Add your first policy</button>
          </div>
        }
      </div>
    </div>
  `,
  styles: [`
    .tab-content {
      display: flex;
      flex-direction: column;
      gap: 1.5rem;
    }

    .section {
      border: 1px solid var(--border-color, #e0e0e0);
      border-radius: 8px;
      overflow: hidden;
    }

    .section-header {
      display: flex;
      justify-content: space-between;
      align-items: center;
      padding: 0.75rem 1rem;
      background: var(--bg-secondary, #f5f5f5);
      border-bottom: 1px solid var(--border-color, #e0e0e0);
    }

    .section-header h3 {
      margin: 0;
      font-size: 1rem;
      font-weight: 600;
    }

    .add-btn {
      padding: 0.375rem 0.75rem;
      font-size: 0.75rem;
      background: var(--primary-color, #1976d2);
      color: white;
      border: none;
      border-radius: 4px;
      cursor: pointer;
    }

    .add-btn:hover {
      background: var(--primary-hover, #1565c0);
    }

    .artifact-list {
      padding: 0.5rem;
    }

    .artifact-card {
      display: flex;
      align-items: center;
      gap: 0.75rem;
      padding: 0.75rem;
      border-radius: 4px;
    }

    .artifact-card:hover {
      background: var(--hover-bg, #f5f5f5);
    }

    .artifact-id {
      font-family: monospace;
      font-size: 0.75rem;
      color: var(--text-muted, #666);
    }

    .artifact-name {
      font-weight: 500;
    }

    .empty-state {
      padding: 2rem;
      text-align: center;
      color: var(--text-muted, #666);
    }

    .empty-state p {
      margin: 0 0 1rem 0;
    }

    .link-btn {
      padding: 0.5rem 1rem;
      background: none;
      border: 1px solid var(--primary-color, #1976d2);
      color: var(--primary-color, #1976d2);
      border-radius: 4px;
      cursor: pointer;
    }

    .link-btn:hover {
      background: var(--primary-light, #e3f2fd);
    }
  `]
})
export class S2pTabComponent {
  @Input() productId: string = '';
  @Input() artifacts: S2PArtifacts | null = null;
  @Output() createArtifact = new EventEmitter<string>();

  onCreate(type: string): void {
    this.createArtifact.emit(type);
  }
}
