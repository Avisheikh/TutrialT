package com.tutorialt.processing.repository;

import com.tutorialt.processing.model.ProcessingJob;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for ProcessingJob entity
 */
@Repository
public interface ProcessingJobRepository extends JpaRepository<ProcessingJob, Long> {
    List<ProcessingJob> findByVideoId(Long videoId);
    List<ProcessingJob> findByStatus(ProcessingJob.JobStatus status);
}
