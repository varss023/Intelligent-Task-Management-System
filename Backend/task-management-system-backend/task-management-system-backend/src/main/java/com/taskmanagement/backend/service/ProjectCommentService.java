package com.taskmanagement.backend.service;

import com.taskmanagement.backend.dto.ProjectCommentRequestDto;
import com.taskmanagement.backend.dto.ProjectCommentResponseDto;
import com.taskmanagement.backend.exception.*;
import com.taskmanagement.backend.model.Project;
import com.taskmanagement.backend.model.ProjectComment;
import com.taskmanagement.backend.model.User;
import com.taskmanagement.backend.repository.ProjectCommentRepository;
import com.taskmanagement.backend.repository.ProjectRepository;
import com.taskmanagement.backend.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ProjectCommentService {

    private final ProjectCommentRepository commentRepository;
    private final ProjectRepository projectRepository;
    private final UserRepository userRepository;
    private final AuthService authService;

    public ProjectCommentService(ProjectCommentRepository commentRepository,
                                 ProjectRepository projectRepository,
                                 UserRepository userRepository,
                                 AuthService authService) {
        this.commentRepository = commentRepository;
        this.projectRepository = projectRepository;
        this.userRepository = userRepository;
        this.authService = authService;
    }

    public ProjectCommentResponseDto addComment(Long projectId,
                                                ProjectCommentRequestDto dto) {

        Long userId = authService.getLoggedInUserId();

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        if (!project.getOwner().getId().equals(userId)) {
            throw new UnauthorizedException("Access denied");
        }

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        ProjectComment comment = new ProjectComment();
        comment.setMessage(dto.getMessage());
        comment.setProject(project);
        comment.setUser(user);
        comment.setCreatedAt(LocalDateTime.now());

        ProjectComment saved = commentRepository.save(comment);

        return new ProjectCommentResponseDto(
                saved.getId(),
                saved.getMessage(),
                project.getId(),
                user.getId(),
                saved.getCreatedAt()
        );
    }

    public List<ProjectCommentResponseDto> getCommentsForProject(Long projectId) {

        Long userId = authService.getLoggedInUserId();

        Project project = projectRepository.findById(projectId)
                .orElseThrow(() -> new ResourceNotFoundException("Project not found"));

        if (!project.getOwner().getId().equals(userId)) {
            throw new UnauthorizedException("Access denied");
        }

        return commentRepository.findByProjectId(projectId)
                .stream()
                .map(c -> new ProjectCommentResponseDto(
                        c.getId(),
                        c.getMessage(),
                        c.getProject().getId(),
                        c.getUser().getId(),
                        c.getCreatedAt()
                ))
                .toList();
    }

    public void deleteComment(Long commentId) {

        ProjectComment comment = commentRepository.findById(commentId)
                .orElseThrow(() -> new ResourceNotFoundException("Comment not found"));

        commentRepository.delete(comment);
    }
}