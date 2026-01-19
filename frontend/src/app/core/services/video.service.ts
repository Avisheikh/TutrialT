import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ApiService } from './api.service';
import { VideoDto, VideoUploadResponse } from '../../shared/models/video.model';

/**
 * Service for video operations
 */
@Injectable({
  providedIn: 'root'
})
export class VideoService {
  constructor(private apiService: ApiService) {}

  /**
   * Get all videos
   */
  getAllVideos(): Observable<VideoDto[]> {
    return this.apiService.get<VideoDto[]>('/videos');
  }

  /**
   * Get video by ID
   */
  getVideoById(id: number): Observable<VideoDto> {
    return this.apiService.get<VideoDto>(`/videos/${id}`);
  }

  /**
   * Get videos by user ID
   */
  getVideosByUserId(userId: number): Observable<VideoDto[]> {
    return this.apiService.get<VideoDto[]>(`/videos/user/${userId}`);
  }

  /**
   * Get videos by status
   */
  getVideosByStatus(status: string): Observable<VideoDto[]> {
    return this.apiService.get<VideoDto[]>(`/videos/status/${status}`);
  }

  /**
   * Upload video file
   */
  uploadVideo(file: File, userId: number = 1, title?: string, description?: string): Observable<VideoUploadResponse> {
    const formData = new FormData();
    formData.append('file', file);
    formData.append('userId', userId.toString());
    if (title) {
      formData.append('title', title);
    }
    if (description) {
      formData.append('description', description);
    }
    return this.apiService.uploadFile<VideoUploadResponse>('/videos/upload', formData);
  }

  /**
   * Update video
   */
  updateVideo(id: number, video: Partial<VideoDto>): Observable<VideoDto> {
    return this.apiService.put<VideoDto>(`/videos/${id}`, video);
  }

  /**
   * Delete video
   */
  deleteVideo(id: number): Observable<void> {
    return this.apiService.delete<void>(`/videos/${id}`);
  }
}
