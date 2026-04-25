package com.example.seossr.repository;

import com.example.seossr.entity.Post;
import com.example.seossr.entity.PostStatus;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PostRepository extends JpaRepository<Post, Long> {
    Optional<Post> findBySlugAndStatus(String slug, PostStatus status);
    Optional<Post> findBySlug(String slug);
    Page<Post> findByStatus(PostStatus status, Pageable pageable);
    Page<Post> findByStatusAndTitleContainingIgnoreCase(PostStatus status, String keyword, Pageable pageable);
    Page<Post> findByStatusAndCategory_Slug(PostStatus status, String slug, Pageable pageable);
    Page<Post> findByStatusAndTags_Slug(PostStatus status, String slug, Pageable pageable);
}
