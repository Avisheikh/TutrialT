package com.tutorialt.voice.controller;

import com.tutorialt.voice.model.VoiceRecording;
import com.tutorialt.voice.service.VoiceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST controller for voice recording operations
 */
@RestController
@RequestMapping("/api/voice")
@RequiredArgsConstructor
public class VoiceController {

    private final VoiceService voiceService;

    @GetMapping
    public ResponseEntity<List<VoiceRecording>> getAllRecordings() {
        return ResponseEntity.ok(voiceService.getAllRecordings());
    }

    @GetMapping("/user/{userId}")
    public ResponseEntity<List<VoiceRecording>> getRecordingsByUserId(@PathVariable Long userId) {
        return ResponseEntity.ok(voiceService.getRecordingsByUserId(userId));
    }
}
