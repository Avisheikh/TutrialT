import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { VideoService } from '../../../../core/services/video.service';
import { VideoDto } from '../../../../shared/models/video.model';

/**
 * Component for previewing uploaded videos
 */
@Component({
  selector: 'app-preview',
  standalone: true,
  imports: [CommonModule],
  template: `
    <div class="card">
      <h2>Video Preview</h2>

      <div *ngIf="loading" style="text-align: center; padding: 20px;">
        Loading videos...
      </div>

      <div *ngIf="error" class="card" style="background-color: #f8d7da; color: #721c24;">
        <p>{{ error }}</p>
      </div>

      <div *ngIf="videos.length === 0 && !loading" style="text-align: center; padding: 20px;">
        No videos available for preview. Upload a video first.
      </div>

      <div *ngFor="let video of videos" class="card" style="margin-bottom: 20px;">
        <h3>{{ video.title }}</h3>
        <p><strong>File:</strong> {{ video.fileName }}</p>
        <p><strong>Status:</strong> 
          <span class="status-badge status-{{ video.status.toLowerCase() }}">
            {{ video.status }}
          </span>
        </p>
        <p *ngIf="video.description"><strong>Description:</strong> {{ video.description }}</p>
        <p><strong>Size:</strong> {{ formatFileSize(video.fileSize) }}</p>
        <p><strong>Uploaded:</strong> {{ video.createdAt | date:'medium' }}</p>
        
        <div *ngIf="video.status === 'COMPLETED'" style="margin-top: 15px; padding: 15px; background-color: #d4edda; border-radius: 4px;">
          <p style="color: #155724;">✓ Video processing completed. Ready for playback.</p>
        </div>
        <div *ngIf="video.status === 'PROCESSING'" style="margin-top: 15px; padding: 15px; background-color: #fff3cd; border-radius: 4px;">
          <p style="color: #856404;">⏳ Video is being processed. Please wait...</p>
        </div>
        <div *ngIf="video.status === 'UPLOADED'" style="margin-top: 15px; padding: 15px; background-color: #d1ecf1; border-radius: 4px;">
          <p style="color: #0c5460;">📤 Video uploaded. Processing will start soon.</p>
        </div>
      </div>
    </div>
  `
})
export class PreviewComponent implements OnInit {
  videos: VideoDto[] = [];
  loading = false;
  error: string | null = null;

  constructor(private videoService: VideoService) {}

  ngOnInit(): void {
    this.loadVideos();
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

  formatFileSize(bytes: number): string {
    if (bytes === 0) return '0 Bytes';
    const k = 1024;
    const sizes = ['Bytes', 'KB', 'MB', 'GB'];
    const i = Math.floor(Math.log(bytes) / Math.log(k));
    return Math.round(bytes / Math.pow(k, i) * 100) / 100 + ' ' + sizes[i];
  }
}
