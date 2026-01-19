import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { ReactiveFormsModule, FormBuilder, FormGroup, Validators } from '@angular/forms';
import { VideoService } from '../../../../core/services/video.service';
import { HealthService } from '../../../../core/services/health.service';
import { VideoUploadResponse } from '../../../../shared/models/video.model';

/**
 * Component for video upload functionality
 */
@Component({
  selector: 'app-upload',
  standalone: true,
  imports: [CommonModule, ReactiveFormsModule],
  template: `
    <div class="card">
      <h2>Upload Video</h2>
      
      <!-- Health Check Section -->
      <div style="margin-bottom: 20px; padding: 15px; background-color: #f8f9fa; border-radius: 4px;">
        <h3>Backend Connection</h3>
        <p *ngIf="healthStatus === 'checking'">Checking backend connection...</p>
        <p *ngIf="healthStatus === 'ok'" style="color: green;">✓ Backend is connected (Status: {{ healthMessage }})</p>
        <p *ngIf="healthStatus === 'error'" style="color: red;">✗ Backend connection failed: {{ healthMessage }}</p>
        <button class="btn btn-secondary" (click)="checkHealth()" style="margin-top: 10px;">Refresh Health Check</button>
      </div>

      <!-- Upload Form -->
      <form [formGroup]="uploadForm" (ngSubmit)="onSubmit()">
        <div class="form-group">
          <label for="title">Title</label>
          <input type="text" id="title" formControlName="title" placeholder="Enter video title">
        </div>

        <div class="form-group">
          <label for="description">Description</label>
          <textarea id="description" formControlName="description" rows="3" placeholder="Enter video description"></textarea>
        </div>

        <div class="form-group">
          <label for="file">Video File</label>
          <input type="file" id="file" accept="video/*" (change)="onFileSelected($event)">
          <p *ngIf="selectedFile" style="margin-top: 5px; color: #666;">
            Selected: {{ selectedFile.name }} ({{ formatFileSize(selectedFile.size) }})
          </p>
        </div>

        <button type="submit" class="btn btn-primary" [disabled]="!uploadForm.valid || !selectedFile || uploading">
          <span *ngIf="!uploading">Upload Video</span>
          <span *ngIf="uploading">Uploading...</span>
        </button>
      </form>

      <!-- Upload Result -->
      <div *ngIf="uploadResponse" class="card" style="margin-top: 20px; background-color: #d4edda;">
        <h3>Upload Successful!</h3>
        <p><strong>Video ID:</strong> {{ uploadResponse.id }}</p>
        <p><strong>Title:</strong> {{ uploadResponse.title }}</p>
        <p><strong>File Name:</strong> {{ uploadResponse.fileName }}</p>
        <p><strong>Status:</strong> <span class="status-badge status-{{ uploadResponse.status.toLowerCase() }}">{{ uploadResponse.status }}</span></p>
        <p><strong>Message:</strong> {{ uploadResponse.message }}</p>
        <p><strong>Uploaded At:</strong> {{ uploadResponse.uploadedAt | date:'medium' }}</p>
      </div>

      <div *ngIf="uploadError" class="card" style="margin-top: 20px; background-color: #f8d7da; color: #721c24;">
        <h3>Upload Failed</h3>
        <p>{{ uploadError }}</p>
      </div>
    </div>
  `
})
export class UploadComponent {
  uploadForm: FormGroup;
  selectedFile: File | null = null;
  uploading = false;
  uploadResponse: VideoUploadResponse | null = null;
  uploadError: string | null = null;
  healthStatus: 'idle' | 'checking' | 'ok' | 'error' = 'idle';
  healthMessage = '';

  constructor(
    private fb: FormBuilder,
    private videoService: VideoService,
    private healthService: HealthService
  ) {
    this.uploadForm = this.fb.group({
      title: ['', Validators.required],
      description: ['']
    });
    this.checkHealth();
  }

  onFileSelected(event: Event): void {
    const input = event.target as HTMLInputElement;
    if (input.files && input.files.length > 0) {
      this.selectedFile = input.files[0];
    }
  }

  onSubmit(): void {
    if (this.uploadForm.valid && this.selectedFile) {
      this.uploading = true;
      this.uploadResponse = null;
      this.uploadError = null;

      const formValue = this.uploadForm.value;
      this.videoService.uploadVideo(
        this.selectedFile,
        1, // Default userId
        formValue.title,
        formValue.description
      ).subscribe({
        next: (response) => {
          this.uploadResponse = response;
          this.uploading = false;
          this.uploadForm.reset();
          this.selectedFile = null;
        },
        error: (error) => {
          this.uploadError = error.error?.message || 'Failed to upload video';
          this.uploading = false;
        }
      });
    }
  }

  checkHealth(): void {
    this.healthStatus = 'checking';
    this.healthService.checkHealth().subscribe({
      next: (response) => {
        this.healthStatus = 'ok';
        this.healthMessage = response.status;
      },
      error: (error) => {
        this.healthStatus = 'error';
        this.healthMessage = error.message || 'Connection failed';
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
