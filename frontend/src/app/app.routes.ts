import { Routes } from '@angular/router';

/**
 * Application routes configuration
 */
export const routes: Routes = [
  {
    path: '',
    redirectTo: '/upload',
    pathMatch: 'full'
  },
  {
    path: 'upload',
    loadComponent: () => import('./features/upload/components/upload/upload.component').then(m => m.UploadComponent)
  },
  {
    path: 'status',
    loadComponent: () => import('./features/status/components/status/status.component').then(m => m.StatusComponent)
  },
  {
    path: 'preview',
    loadComponent: () => import('./features/preview/components/preview/preview.component').then(m => m.PreviewComponent)
  }
];
