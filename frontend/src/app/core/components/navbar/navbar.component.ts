import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule } from '@angular/router';

/**
 * Navigation bar component
 */
@Component({
  selector: 'app-navbar',
  standalone: true,
  imports: [CommonModule, RouterModule],
  template: `
    <nav style="background-color: #007bff; color: white; padding: 15px 0; margin-bottom: 20px;">
      <div class="container" style="display: flex; justify-content: space-between; align-items: center;">
        <h1 style="margin: 0; font-size: 24px;">TutorialT</h1>
        <div style="display: flex; gap: 20px;">
          <a routerLink="/upload" routerLinkActive="active" 
             style="color: white; text-decoration: none; padding: 8px 16px; border-radius: 4px;"
             [style.background-color]="isActive('/upload') ? 'rgba(255,255,255,0.2)' : 'transparent'">
            Upload
          </a>
          <a routerLink="/status" routerLinkActive="active"
             style="color: white; text-decoration: none; padding: 8px 16px; border-radius: 4px;"
             [style.background-color]="isActive('/status') ? 'rgba(255,255,255,0.2)' : 'transparent'">
            Status
          </a>
          <a routerLink="/preview" routerLinkActive="active"
             style="color: white; text-decoration: none; padding: 8px 16px; border-radius: 4px;"
             [style.background-color]="isActive('/preview') ? 'rgba(255,255,255,0.2)' : 'transparent'">
            Preview
          </a>
        </div>
      </div>
    </nav>
  `
})
export class NavbarComponent {
  isActive(path: string): boolean {
    return window.location.pathname === path;
  }
}
