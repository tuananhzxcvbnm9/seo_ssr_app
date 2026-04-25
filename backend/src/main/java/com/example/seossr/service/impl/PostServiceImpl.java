package com.example.seossr.service.impl;

import com.example.seossr.dto.PostDtos;
import com.example.seossr.entity.Post;
import com.example.seossr.entity.PostStatus;
import com.example.seossr.exception.ResourceNotFoundException;
import com.example.seossr.mapper.PostMapper;
import com.example.seossr.repository.*;
import com.example.seossr.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.HashSet;

@Service
@RequiredArgsConstructor
public class PostServiceImpl implements PostService {
    private final PostRepository postRepository;
    private final UserRepository userRepository;
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;
    private final PostMapper postMapper;

    @Override
    public Page<PostDtos.PostSummaryResponse> getPublishedPosts(String search, String category, String tag, Pageable pageable) {
        Page<Post> posts;
        if (search != null && !search.isBlank()) {
            posts = postRepository.findByStatusAndTitleContainingIgnoreCase(PostStatus.PUBLISHED, search, pageable);
        } else if (category != null && !category.isBlank()) {
            posts = postRepository.findByStatusAndCategory_Slug(PostStatus.PUBLISHED, category, pageable);
        } else if (tag != null && !tag.isBlank()) {
            posts = postRepository.findByStatusAndTags_Slug(PostStatus.PUBLISHED, tag, pageable);
        } else {
            posts = postRepository.findByStatus(PostStatus.PUBLISHED, pageable);
        }
        return posts.map(postMapper::toSummary);
    }

    @Override
    public PostDtos.PostDetailResponse getPublishedPostBySlug(String slug) {
        Post post = postRepository.findBySlugAndStatus(slug, PostStatus.PUBLISHED)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found"));
        post.setViewCount(post.getViewCount() + 1);
        postRepository.save(post);
        return postMapper.toDetail(post);
    }

    @Override
    public PostDtos.PostDetailResponse save(PostDtos.CreateOrUpdatePostRequest request, Long postId, String authorEmail) {
        Post post = postId == null ? new Post() : postRepository.findById(postId)
                .orElseThrow(() -> new ResourceNotFoundException("Post not found"));
        post.setTitle(request.title());
        post.setSlug(request.slug());
        post.setExcerpt(request.excerpt());
        post.setContent(request.content());
        post.setThumbnail(request.thumbnail());
        post.setThumbnailAlt(request.thumbnailAlt());
        post.setStatus(request.status());
        post.setCategory(categoryRepository.findById(request.categoryId())
                .orElseThrow(() -> new ResourceNotFoundException("Category not found")));
        post.setTags(new HashSet<>(tagRepository.findByIdIn(request.tagIds() == null ? java.util.List.of() : request.tagIds())));
        post.setSeoTitle(request.seoTitle());
        post.setSeoDescription(request.seoDescription());
        post.setSeoKeywords(request.seoKeywords());
        post.setCanonicalUrl(request.canonicalUrl());
        post.setOgImage(request.ogImage());
        post.setRobotsDirective(request.robotsDirective());
        if (post.getAuthor() == null) {
            post.setAuthor(userRepository.findByEmail(authorEmail)
                    .orElseThrow(() -> new ResourceNotFoundException("Author not found")));
        }
        return postMapper.toDetail(postRepository.save(post));
    }
}
