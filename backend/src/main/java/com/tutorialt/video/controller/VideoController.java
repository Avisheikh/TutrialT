package com.tutorialt.video.controller;

import com.tutorialt.video.dto.VideoDto;
import com.tutorialt.video.dto.VideoUploadResponse;
import com.tutorialt.video.model.Video;
import com.tutorialt.video.service.VideoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;
import java.util.stream.Collectors;

/**
 * REST controller for video management and upload
 */
@RestController
@RequestMapping("/api/videos")
@RequiredArgsConstructor
public class VideoController {

    private final VideoService videoService;

    @GetMapping
    public ResponseEntity<List<VideoDto>> getAllVideos() {
        List<VideoDto> videos = videoService.getAllVideos().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(videos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<VideoDto> getVideoById(@PathVariable Long id) {
        Video video = videoService.getVideoById(id);
        return ResponseEntity.ok(toDto(video));
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<VideoDto>> getVideosByUserId(@PathVariable Long userId) {
        List<VideoDto> videos = videoService.getVideosByUserId(userId).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(videos);
    }

    @GetMapping("/status/{status}")
    public ResponseEntity<List<VideoDto>> getVideosByStatus(@PathVariable String status) {
        Video.VideoStatus videoStatus = Video.VideoStatus.valueOf(status.toUpperCase());
        List<VideoDto> videos = videoService.getVideosByStatus(videoStatus).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
        return ResponseEntity.ok(videos);
    }

    @PostMapping("/upload")
    public ResponseEntity<VideoUploadResponse> uploadVideo(
            @RequestParam("file") MultipartFile file,
            @RequestParam(value = "userId", defaultValue = "1") Long userId,
            @RequestParam(value = "title", required = false) String title,
            @RequestParam(value = "description", required = false) String description) {
        
        Video video = videoService.uploadVideo(userId, title, description, file);
        
        VideoUploadResponse response = new VideoUploadResponse(
                video.getId(),
                video.getTitle(),
                video.getFileName(),
                video.getStatus(),
                "Video uploaded successfully",
                video.getCreatedAt()
        );
        
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VideoDto> updateVideo(@PathVariable Long id, @RequestBody Video video) {
        Video updatedVideo = videoService.updateVideo(id, video);
        return ResponseEntity.ok(toDto(updatedVideo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVideo(@PathVariable Long id) {
        videoService.deleteVideo(id);
        return ResponseEntity.noContent().build();
    }

    private VideoDto toDto(Video video) {
        return new VideoDto(
                video.getId(),
                video.getUserId(),
                video.getTitle(),
                video.getDescription(),
                video.getFileName(),
                video.getFilePath(),
                video.getFileSize(),
                video.getMimeType(),
                video.getDurationSeconds(),
                video.getStatus(),
                video.getMinioObjectName(),
                video.getCreatedAt(),
                video.getUpdatedAt()
        );
    }
}
