package com.tutorialt.voice.service;

import com.tutorialt.voice.model.VoiceRecording;
import com.tutorialt.voice.repository.VoiceRecordingRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service for voice recording management
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class VoiceService {

    private final VoiceRecordingRepository voiceRecordingRepository;

    public List<VoiceRecording> getAllRecordings() {
        return voiceRecordingRepository.findAll();
    }

    public List<VoiceRecording> getRecordingsByUserId(Long userId) {
        return voiceRecordingRepository.findByUserId(userId);
    }

    public VoiceRecording saveRecording(VoiceRecording recording) {
        return voiceRecordingRepository.save(recording);
    }
}
