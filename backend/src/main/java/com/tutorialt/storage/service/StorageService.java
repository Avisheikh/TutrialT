package com.tutorialt.storage.service;

import com.tutorialt.storage.model.StorageObject;
import com.tutorialt.storage.repository.StorageObjectRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.time.LocalDateTime;

/**
 * Service for managing storage objects in database
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class StorageService {

    private final StorageObjectRepository storageObjectRepository;
    private final MinioService minioService;

    /**
     * Store file in MinIO and save metadata to database
     */
    @Transactional
    public StorageObject storeFile(MultipartFile file) {
        String objectName = minioService.uploadFile(file);
        
        StorageObject storageObject = new StorageObject();
        storageObject.setBucketName(minioService.getBucketName());
        storageObject.setObjectName(objectName);
        storageObject.setFileSize(file.getSize());
        storageObject.setContentType(file.getContentType());
        storageObject.setCreatedAt(LocalDateTime.now());
        
        return storageObjectRepository.save(storageObject);
    }

    /**
     * Get storage object by object name
     */
    public StorageObject getStorageObject(String objectName) {
        return storageObjectRepository
                .findByBucketNameAndObjectName(minioService.getBucketName(), objectName)
                .orElseThrow(() -> new RuntimeException("Storage object not found: " + objectName));
    }

    /**
     * Delete file from MinIO and database
     */
    @Transactional
    public void deleteFile(String objectName) {
        minioService.deleteFile(objectName);
        storageObjectRepository
                .findByBucketNameAndObjectName(minioService.getBucketName(), objectName)
                .ifPresent(storageObjectRepository::delete);
    }
}
