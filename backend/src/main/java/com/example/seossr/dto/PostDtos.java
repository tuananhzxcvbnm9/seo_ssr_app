package com.example.seossr.dto;

import com.example.seossr.entity.PostStatus;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.Instant;
import java.util.List;

public class PostDtos {
    public record PostSummaryResponse(
            Long id,
            String title,
            String slug,
            String excerpt,
            String thumbnail,
            String thumbnailAlt,
            String category,
            List<String> tags,
            String author,
            Long viewCount,
            Instant createdAt
    ) {}

    public record PostDetailResponse(
            Long id,
            String title,
            String slug,
            String excerpt,
            String content,
            String thumbnail,
            String thumbnailAlt,
            String category,
            String categorySlug,
            List<String> tags,
            List<String> tagSlugs,
            String author,
            Long viewCount,
            Instant createdAt,
            Instant updatedAt,
            SeoData seo
    ) {}

    public record SeoData(
            String seoTitle,
            String seoDescription,
            String seoKeywords,
            String canonicalUrl,
            String ogImage,
            String robotsDirective
    ) {}

    public record CreateOrUpdatePostRequest(
            @NotBlank String title,
            @NotBlank String slug,
            @Size(max = 500) String excerpt,
            @NotBlank String content,
            String thumbnail,
            String thumbnailAlt,
            @NotNull PostStatus status,
            @NotNull Long categoryId,
            List<Long> tagIds,
            String seoTitle,
            String seoDescription,
            String seoKeywords,
            String canonicalUrl,
            String ogImage,
            String robotsDirective
    ) {}
}
