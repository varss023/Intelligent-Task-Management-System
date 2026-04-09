package com.taskmanagement.backend.repository;

import com.taskmanagement.backend.model.ProjectComment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectCommentRepository
        extends JpaRepository<ProjectComment, Long> {

    List<ProjectComment> findByProjectId(Long projectId);
}
