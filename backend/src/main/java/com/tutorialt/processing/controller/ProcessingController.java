package com.tutorialt.processing.controller;

import com.tutorialt.processing.model.ProcessingJob;
import com.tutorialt.processing.service.ProcessingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for processing job management
 */
@RestController
@RequestMapping("/api/processing")
@RequiredArgsConstructor
public class ProcessingController {

    private final ProcessingService processingService;

    @GetMapping
    public ResponseEntity<List<ProcessingJob>> getAllJobs() {
        return ResponseEntity.ok(processingService.getAllJobs());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProcessingJob> getJobById(@PathVariable Long id) {
        return ResponseEntity.ok(processingService.getJobById(id));
    }

    @GetMapping("/video/{videoId}")
    public ResponseEntity<List<ProcessingJob>> getJobsByVideoId(@PathVariable Long videoId) {
        return ResponseEntity.ok(processingService.getJobsByVideoId(videoId));
    }

    @PostMapping
    public ResponseEntity<ProcessingJob> createJob(
            @RequestParam Long videoId,
            @RequestParam String jobType) {
        return ResponseEntity.ok(processingService.createJob(videoId, jobType));
    }
}
