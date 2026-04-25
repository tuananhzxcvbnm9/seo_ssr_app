package com.example.seossr.repository;

import com.example.seossr.entity.Comment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CommentRepository extends JpaRepository<Comment, Long> {
    List<Comment> findByPost_IdAndApprovedTrueOrderByCreatedAtDesc(Long postId);
}
