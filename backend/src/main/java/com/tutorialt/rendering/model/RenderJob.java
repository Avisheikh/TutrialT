package com.tutorialt.rendering.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entity representing video rendering jobs
 */
@Entity
@Table(name = "render_jobs")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RenderJob {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "video_id", nullable = false)
    private Long videoId;
    
    @Column(name = "output_format", nullable = false, length = 50)
    private String outputFormat;
    
    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private RenderStatus status = RenderStatus.PENDING;
    
    @Column(name = "output_file_path", length = 500)
    private String outputFilePath;
    
    @Column(name = "progress_percentage")
    private Integer progressPercentage = 0;
    
    @Column(name = "started_at")
    private LocalDateTime startedAt;
    
    @Column(name = "completed_at")
    private LocalDateTime completedAt;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
    
    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
    }
    
    public enum RenderStatus {
        PENDING, PROCESSING, COMPLETED, FAILED
    }
}
