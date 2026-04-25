package com.example.seossr.service;

import com.example.seossr.dto.PostDtos;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PostService {
    Page<PostDtos.PostSummaryResponse> getPublishedPosts(String search, String category, String tag, Pageable pageable);
    PostDtos.PostDetailResponse getPublishedPostBySlug(String slug);
    PostDtos.PostDetailResponse save(PostDtos.CreateOrUpdatePostRequest request, Long postId, String authorEmail);
}
