package com.example.seossr.controller;

import com.example.seossr.dto.ApiResponse;
import com.example.seossr.dto.CommentDtos;
import com.example.seossr.service.CommentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/comments")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @GetMapping("/post/{postId}")
    public ApiResponse<List<CommentDtos.CommentResponse>> getByPost(@PathVariable Long postId) {
        return ApiResponse.<List<CommentDtos.CommentResponse>>builder().success(true).data(commentService.getCommentsByPost(postId)).build();
    }

    @PostMapping("/post/{postId}")
    public ApiResponse<CommentDtos.CommentResponse> addComment(
            @PathVariable Long postId,
            @Valid @RequestBody CommentDtos.CreateCommentRequest request,
            Authentication authentication
    ) {
        return ApiResponse.<CommentDtos.CommentResponse>builder()
                .success(true)
                .data(commentService.createComment(postId, authentication.getName(), request))
                .build();
    }
}
