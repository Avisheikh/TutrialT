package com.tutorialt.rendering.repository;

import com.tutorialt.rendering.model.RenderJob;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repository for RenderJob entity
 */
@Repository
public interface RenderJobRepository extends JpaRepository<RenderJob, Long> {
    List<RenderJob> findByVideoId(Long videoId);
    List<RenderJob> findByStatus(RenderJob.RenderStatus status);
}
