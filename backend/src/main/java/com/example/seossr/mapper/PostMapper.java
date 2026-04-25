package com.example.seossr.mapper;

import com.example.seossr.dto.PostDtos;
import com.example.seossr.entity.Post;
import org.springframework.stereotype.Component;

@Component
public class PostMapper {
    public PostDtos.PostSummaryResponse toSummary(Post post) {
        return new PostDtos.PostSummaryResponse(
                post.getId(),
                post.getTitle(),
                post.getSlug(),
                post.getExcerpt(),
                post.getThumbnail(),
                post.getThumbnailAlt(),
                post.getCategory().getName(),
                post.getTags().stream().map(t -> t.getName()).toList(),
                post.getAuthor().getUsername(),
                post.getViewCount(),
                post.getCreatedAt()
        );
    }

    public PostDtos.PostDetailResponse toDetail(Post post) {
        return new PostDtos.PostDetailResponse(
                post.getId(),
                post.getTitle(),
                post.getSlug(),
                post.getExcerpt(),
                post.getContent(),
                post.getThumbnail(),
                post.getThumbnailAlt(),
                post.getCategory().getName(),
                post.getCategory().getSlug(),
                post.getTags().stream().map(t -> t.getName()).toList(),
                post.getTags().stream().map(t -> t.getSlug()).toList(),
                post.getAuthor().getUsername(),
                post.getViewCount(),
                post.getCreatedAt(),
                post.getUpdatedAt(),
                new PostDtos.SeoData(
                        post.getSeoTitle(), post.getSeoDescription(), post.getSeoKeywords(),
                        post.getCanonicalUrl(), post.getOgImage(), post.getRobotsDirective()
                )
        );
    }
}
