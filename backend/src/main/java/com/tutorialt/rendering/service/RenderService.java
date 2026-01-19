package com.tutorialt.rendering.service;

import com.tutorialt.rendering.model.RenderJob;
import com.tutorialt.rendering.repository.RenderJobRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service for video rendering operations
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class RenderService {

    private final RenderJobRepository renderJobRepository;

    public List<RenderJob> getAllJobs() {
        return renderJobRepository.findAll();
    }

    public List<RenderJob> getJobsByVideoId(Long videoId) {
        return renderJobRepository.findByVideoId(videoId);
    }

    public RenderJob createJob(Long videoId, String outputFormat) {
        RenderJob job = new RenderJob();
        job.setVideoId(videoId);
        job.setOutputFormat(outputFormat);
        job.setStatus(RenderJob.RenderStatus.PENDING);
        return renderJobRepository.save(job);
    }
}
