package com.tutorialt.processing.service;

import com.tutorialt.processing.model.ProcessingJob;
import com.tutorialt.processing.repository.ProcessingJobRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * Service for video processing job management
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ProcessingService {

    private final ProcessingJobRepository processingJobRepository;

    public List<ProcessingJob> getAllJobs() {
        return processingJobRepository.findAll();
    }

    public ProcessingJob getJobById(Long id) {
        return processingJobRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Processing job not found: " + id));
    }

    public List<ProcessingJob> getJobsByVideoId(Long videoId) {
        return processingJobRepository.findByVideoId(videoId);
    }

    @Transactional
    public ProcessingJob createJob(Long videoId, String jobType) {
        ProcessingJob job = new ProcessingJob();
        job.setVideoId(videoId);
        job.setJobType(jobType);
        job.setStatus(ProcessingJob.JobStatus.PENDING);
        return processingJobRepository.save(job);
    }

    @Transactional
    public ProcessingJob updateJobStatus(Long id, ProcessingJob.JobStatus status, Integer progress) {
        ProcessingJob job = getJobById(id);
        job.setStatus(status);
        if (progress != null) {
            job.setProgressPercentage(progress);
        }
        return processingJobRepository.save(job);
    }
}
