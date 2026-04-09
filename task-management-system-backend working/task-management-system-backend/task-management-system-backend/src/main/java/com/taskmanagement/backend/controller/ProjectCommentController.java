package com.taskmanagement.backend.controller;

import com.taskmanagement.backend.dto.ProjectCommentRequestDto;
import com.taskmanagement.backend.dto.ProjectCommentResponseDto;
import com.taskmanagement.backend.service.ProjectCommentService;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/project-comments")
public class ProjectCommentController {

    private final ProjectCommentService commentService;

    public ProjectCommentController(ProjectCommentService commentService) {
        this.commentService = commentService;
    }

    @PostMapping("/{projectId}")
    public ProjectCommentResponseDto addComment(
            @PathVariable Long projectId,
            @Valid @RequestBody ProjectCommentRequestDto dto) {
        return commentService.addComment(projectId, dto);
    }

    @GetMapping("/{projectId}")
    public List<ProjectCommentResponseDto> getComments(
            @PathVariable Long projectId) {
        return commentService.getCommentsForProject(projectId);
    }

    @DeleteMapping("/{commentId}")
    public String deleteComment(@PathVariable Long commentId) {
        commentService.deleteComment(commentId);
        return "Comment deleted successfully";
    }
}