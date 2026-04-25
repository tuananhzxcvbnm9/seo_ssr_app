package com.example.seossr.controller;

import com.example.seossr.dto.ApiResponse;
import com.example.seossr.dto.PostDtos;
import com.example.seossr.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/posts")
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;

    @GetMapping
    public ApiResponse<Page<PostDtos.PostSummaryResponse>> getPosts(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) String search,
            @RequestParam(required = false) String category,
            @RequestParam(required = false) String tag
    ) {
        var pageable = PageRequest.of(page, size, Sort.by(Sort.Direction.DESC, "createdAt"));
        return ApiResponse.<Page<PostDtos.PostSummaryResponse>>builder()
                .success(true)
                .data(postService.getPublishedPosts(search, category, tag, pageable))
                .build();
    }

    @GetMapping("/{slug}")
    public ApiResponse<PostDtos.PostDetailResponse> getBySlug(@PathVariable String slug) {
        return ApiResponse.<PostDtos.PostDetailResponse>builder().success(true).data(postService.getPublishedPostBySlug(slug)).build();
    }
}
