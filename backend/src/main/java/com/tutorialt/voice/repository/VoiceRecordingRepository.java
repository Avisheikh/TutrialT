package com.tutorialt.voice.repository;

import com.tutorialt.voice.model.VoiceRecording;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for VoiceRecording entity
 */
@Repository
public interface VoiceRecordingRepository extends JpaRepository<VoiceRecording, Long> {
    List<VoiceRecording> findByUserId(Long userId);
    List<VoiceRecording> findByVideoId(Long videoId);
}
