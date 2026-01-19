/**
 * Video status enum
 */
export enum VideoStatus {
  UPLOADED = 'UPLOADED',
  PROCESSING = 'PROCESSING',
  COMPLETED = 'COMPLETED',
  FAILED = 'FAILED'
}

/**
 * Video DTO model
 */
export interface VideoDto {
  id: number;
  userId: number;
  title: string;
  description?: string;
  fileName: string;
  filePath: string;
  fileSize: number;
  mimeType?: string;
  durationSeconds?: number;
  status: VideoStatus;
  minioObjectName?: string;
  createdAt: string;
  updatedAt: string;
}

/**
 * Video upload response model
 */
export interface VideoUploadResponse {
  id: number;
  title: string;
  fileName: string;
  status: VideoStatus;
  message: string;
  uploadedAt: string;
}
