package com.example.seossr.controller;

import com.example.seossr.dto.ApiResponse;
import com.example.seossr.dto.PostDtos;
import com.example.seossr.service.PostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/admin/posts")
@RequiredArgsConstructor
public class AdminController {
    private final PostService postService;

    @PostMapping
    public ApiResponse<PostDtos.PostDetailResponse> create(@Valid @RequestBody PostDtos.CreateOrUpdatePostRequest request,
                                                            Authentication auth) {
        return ApiResponse.<PostDtos.PostDetailResponse>builder().success(true)
                .data(postService.save(request, null, auth.getName())).build();
    }

    @PutMapping("/{id}")
    public ApiResponse<PostDtos.PostDetailResponse> update(@PathVariable Long id,
                                                            @Valid @RequestBody PostDtos.CreateOrUpdatePostRequest request,
                                                            Authentication auth) {
        return ApiResponse.<PostDtos.PostDetailResponse>builder().success(true)
                .data(postService.save(request, id, auth.getName())).build();
    }
}
