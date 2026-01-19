package com.tutorialt.storage.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

/**
 * Entity representing a file stored in MinIO
 */
@Entity
@Table(name = "storage_objects", uniqueConstraints = {
    @UniqueConstraint(columnNames = {"bucket_name", "object_name"})
})
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StorageObject {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "bucket_name", nullable = false)
    private String bucketName;
    
    @Column(name = "object_name", nullable = false, length = 500)
    private String objectName;
    
    @Column(name = "file_size")
    private Long fileSize;
    
    @Column(name = "content_type")
    private String contentType;
    
    @Column(name = "etag")
    private String etag;
    
    @Column(name = "created_at")
    private LocalDateTime createdAt;
}
