package com.example.seossr.dto;

import jakarta.validation.constraints.NotBlank;

import java.time.Instant;

public class CommentDtos {
    public record CreateCommentRequest(@NotBlank String content) {}

    public record CommentResponse(Long id, String username, String content, Instant createdAt) {}
}
