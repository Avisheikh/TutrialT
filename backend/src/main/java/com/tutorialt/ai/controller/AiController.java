package com.tutorialt.ai.controller;

import com.tutorialt.ai.model.AiAnalysis;
import com.tutorialt.ai.service.AiService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for AI analysis operations
 */
@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiController {

    private final AiService aiService;

    @GetMapping
    public ResponseEntity<List<AiAnalysis>> getAllAnalyses() {
        return ResponseEntity.ok(aiService.getAllAnalyses());
    }

    @GetMapping("/video/{videoId}")
    public ResponseEntity<List<AiAnalysis>> getAnalysesByVideoId(@PathVariable Long videoId) {
        return ResponseEntity.ok(aiService.getAnalysesByVideoId(videoId));
    }
}
