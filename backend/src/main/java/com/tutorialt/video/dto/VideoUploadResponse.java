package com.tutorialt.video.dto;

import com.tutorialt.video.model.Video;
import java.time.LocalDateTime;

/**
 * Response DTO for video upload
 */
public record VideoUploadResponse(
    Long id,
    String title,
    String fileName,
    Video.VideoStatus status,
    String message,
    LocalDateTime uploadedAt
) {}
