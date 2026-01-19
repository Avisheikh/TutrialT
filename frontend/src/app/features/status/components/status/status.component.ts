import { Component, OnInit, OnDestroy } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { VideoService } from '../../../../core/services/video.service';
import { VideoDto, VideoStatus } from '../../../../shared/models/video.model';
import { interval, Subscription } from 'rxjs';
import { switchMap } from 'rxjs/operators';

/**
 * Component for displaying video processing status
 */
@Component({
  selector: 'app-status',
  standalone: true,
  imports: [CommonModule, FormsModule],
  template: `
    <div class="card">
      <h2>Video Processing Status</h2>
      <div style="margin-bottom: 15px;">
        <label>
          <input type="checkbox" [(ngModel)]="autoRefresh" (change)="toggleAutoRefresh()">
          Auto-refresh every 5 seconds
        </label>
      </div>

      <div *ngIf="loading && videos.length === 0" style="text-align: center; padding: 20px;">
        Loading videos...
      </div>

      <div *ngIf="error" class="card" style="background-color: #f8d7da; color: #721c24;">
        <p>{{ error }}</p>
      </div>

      <div *ngIf="videos.length === 0 && !loading" style="text-align: center; padding: 20px;">
        No videos found. Upload a video to see its status.
      </div>

      <div *ngFor="let video of videos" class="card" style="margin-bottom: 15px;">
        <div style="display: flex; justify-content: space-between; align-items: start;">
          <div style="flex: 1;">
            <h3>{{ video.title }}</h3>
            <p><strong>ID:</strong> {{ video.id }}</p>
            <p><strong>File:</strong> {{ video.fileName }}</p>
            <p><strong>Size:</strong> {{ formatFileSize(video.fileSize) }}</p>
            <p><strong>Status:</strong> 
              <span class="status-badge status-{{ video.status.toLowerCase() }}">
                {{ video.status }}
              </span>
            </p>
            <p><strong>Created:</strong> {{ video.createdAt | date:'medium' }}</p>
            <p *ngIf="video.description"><strong>Description:</strong> {{ video.description }}</p>
          </div>
        </div>
      </div>
    </div>
  `
})
export class StatusComponent implements OnInit, OnDestroy {
  videos: VideoDto[] = [];
  loading = false;
  error: string | null = null;
  autoRefresh = true;
  private refreshSubscription?: Subscription;

  constructor(private videoService: VideoService) {}

  ngOnInit(): void {
    this.loadVideos();
    this.toggleAutoRefresh();
  }

  ngOnDestroy(): void {
    if (this.refreshSubscription) {
      this.refreshSubscription.unsubscribe();
    }
  }

  loadVideos(): void {
    this.loading = true;
    this.error = null;
    this.videoService.getAllVideos().subscribe({
      next: (videos) => {
        this.videos = videos;
        this.loading = false;
      },
      error: (error) => {
        this.error = error.error?.message || 'Failed to load videos';
        this.loading = false;
      }
    });
  }

  toggleAutoRefresh(): void {
    if (this.refreshSubscription) {
      this.refreshSubscription.unsubscribe();
    }

    if (this.autoRefresh) {
      this.refreshSubscription = interval(5000)
        .pipe(switchMap(() => this.videoService.getAllVideos()))
        .subscribe({
          next: (videos) => {
            this.videos = videos;
          },
          error: (error) => {
            console.error('Error refreshing videos:', error);
          }
        });
    }
  }

  formatFileSize(bytes: number): string {
    if (bytes === 0) return '0 Bytes';
    const k = 1024;
    const sizes = ['Bytes', 'KB', 'MB', 'GB'];
    const i = Math.floor(Math.log(bytes) / Math.log(k));
    return Math.round(bytes / Math.pow(k, i) * 100) / 100 + ' ' + sizes[i];
  }
}
