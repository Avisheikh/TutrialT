package com.tutorialt.ai.service;

import com.tutorialt.ai.model.AiAnalysis;
import com.tutorialt.ai.repository.AiAnalysisRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service for AI analysis operations
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class AiService {

    private final AiAnalysisRepository aiAnalysisRepository;

    public List<AiAnalysis> getAllAnalyses() {
        return aiAnalysisRepository.findAll();
    }

    public List<AiAnalysis> getAnalysesByVideoId(Long videoId) {
        return aiAnalysisRepository.findByVideoId(videoId);
    }

    public AiAnalysis saveAnalysis(AiAnalysis analysis) {
        return aiAnalysisRepository.save(analysis);
    }
}
