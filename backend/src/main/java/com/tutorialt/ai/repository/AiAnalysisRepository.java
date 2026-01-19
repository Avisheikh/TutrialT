package com.tutorialt.ai.repository;

import com.tutorialt.ai.model.AiAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for AiAnalysis entity
 */
@Repository
public interface AiAnalysisRepository extends JpaRepository<AiAnalysis, Long> {
    List<AiAnalysis> findByVideoId(Long videoId);
}
