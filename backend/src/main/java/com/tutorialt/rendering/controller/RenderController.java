package com.tutorialt.rendering.controller;

import com.tutorialt.rendering.model.RenderJob;
import com.tutorialt.rendering.service.RenderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for rendering operations
 */
@RestController
@RequestMapping("/api/rendering")
@RequiredArgsConstructor
public class RenderController {

    private final RenderService renderService;

    @GetMapping
    public ResponseEntity<List<RenderJob>> getAllJobs() {
        return ResponseEntity.ok(renderService.getAllJobs());
    }

    @GetMapping("/video/{videoId}")
    public ResponseEntity<List<RenderJob>> getJobsByVideoId(@PathVariable Long videoId) {
        return ResponseEntity.ok(renderService.getJobsByVideoId(videoId));
    }

    @PostMapping
    public ResponseEntity<RenderJob> createJob(
            @RequestParam Long videoId,
            @RequestParam String outputFormat) {
        return ResponseEntity.ok(renderService.createJob(videoId, outputFormat));
    }
}
