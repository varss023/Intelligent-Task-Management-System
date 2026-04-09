package com.taskmanagement.backend.repository;

import com.taskmanagement.backend.model.Project;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProjectRepository extends JpaRepository<Project, Long> {

    // ✅ GET PROJECTS OF A SPECIFIC USER
    List<Project> findByOwnerId(Long ownerId);
}