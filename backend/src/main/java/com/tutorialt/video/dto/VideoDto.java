package com.tutorialt.video.dto;

import com.tutorialt.video.model.Video;
import java.time.LocalDateTime;

/**
 * DTO for Video entity
 */
public record VideoDto(
    Long id,
    Long userId,
    String title,
    String description,
    String fileName,
    String filePath,
    Long fileSize,
    String mimeType,
    Integer durationSeconds,
    Video.VideoStatus status,
    String minioObjectName,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {}
