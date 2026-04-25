package com.example.seossr.service;

import com.example.seossr.dto.CommentDtos;

import java.util.List;

public interface CommentService {
    List<CommentDtos.CommentResponse> getCommentsByPost(Long postId);
    CommentDtos.CommentResponse createComment(Long postId, String email, CommentDtos.CreateCommentRequest request);
}
