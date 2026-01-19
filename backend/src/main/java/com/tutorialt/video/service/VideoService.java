package com.tutorialt.video.service;

import com.tutorialt.exception.ResourceNotFoundException;
import com.tutorialt.storage.model.StorageObject;
import com.tutorialt.storage.service.StorageService;
import com.tutorialt.video.model.Video;
import com.tutorialt.video.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.concurrent.CompletableFuture;

/**
 * Service for video management operations
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class VideoService {

    private final VideoRepository videoRepository;
    private final StorageService storageService;

    public List<Video> getAllVideos() {
        return videoRepository.findAll();
    }

    public Video getVideoById(Long id) {
        return videoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Video not found with id: " + id));
    }

    public List<Video> getVideosByUserId(Long userId) {
        return videoRepository.findByUserId(userId);
    }

    public List<Video> getVideosByStatus(Video.VideoStatus status) {
        return videoRepository.findByStatus(status);
    }

    /**
     * Upload video file and store in MinIO
     */
    @Transactional
    public Video uploadVideo(Long userId, String title, String description, MultipartFile file) {
        log.info("Uploading video for user {}: {}", userId, file.getOriginalFilename());
        
        // Store file in MinIO
        StorageObject storageObject = storageService.storeFile(file);
        
        // Create video entity
        Video video = new Video();
        video.setUserId(userId);
        video.setTitle(title != null ? title : file.getOriginalFilename());
        video.setDescription(description);
        video.setFileName(file.getOriginalFilename());
        video.setFilePath(storageObject.getObjectName());
        video.setFileSize(file.getSize());
        video.setMimeType(file.getContentType());
        video.setStatus(Video.VideoStatus.UPLOADED);
        video.setMinioObjectName(storageObject.getObjectName());
        
        Video savedVideo = videoRepository.save(video);
        log.info("Video uploaded successfully with id: {}", savedVideo.getId());
        
        // Trigger async processing
        processVideoAsync(savedVideo.getId());
        
        return savedVideo;
    }

    /**
     * Async video processing (placeholder for future implementation)
     */
    @Async
    public CompletableFuture<Void> processVideoAsync(Long videoId) {
        log.info("Starting async processing for video: {}", videoId);
        // TODO: Implement video processing pipeline
        return CompletableFuture.completedFuture(null);
    }

    @Transactional
    public Video updateVideo(Long id, Video videoDetails) {
        Video video = getVideoById(id);
        video.setTitle(videoDetails.getTitle());
        video.setDescription(videoDetails.getDescription());
        return videoRepository.save(video);
    }

    @Transactional
    public void deleteVideo(Long id) {
        Video video = getVideoById(id);
        if (video.getMinioObjectName() != null) {
            storageService.deleteFile(video.getMinioObjectName());
        }
        videoRepository.deleteById(id);
    }
}
