package com.tutorialt.storage.repository;

import com.tutorialt.storage.model.StorageObject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Repository for StorageObject entity
 */
@Repository
public interface StorageObjectRepository extends JpaRepository<StorageObject, Long> {
    Optional<StorageObject> findByBucketNameAndObjectName(String bucketName, String objectName);
}
