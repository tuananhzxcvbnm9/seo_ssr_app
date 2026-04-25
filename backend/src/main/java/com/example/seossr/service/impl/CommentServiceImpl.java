package com.example.seossr.service.impl;

import com.example.seossr.dto.CommentDtos;
import com.example.seossr.entity.Comment;
import com.example.seossr.exception.ResourceNotFoundException;
import com.example.seossr.repository.CommentRepository;
import com.example.seossr.repository.PostRepository;
import com.example.seossr.repository.UserRepository;
import com.example.seossr.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CommentServiceImpl implements CommentService {
    private final CommentRepository commentRepository;
    private final PostRepository postRepository;
    private final UserRepository userRepository;

    @Override
    public List<CommentDtos.CommentResponse> getCommentsByPost(Long postId) {
        return commentRepository.findByPost_IdAndApprovedTrueOrderByCreatedAtDesc(postId)
                .stream()
                .map(c -> new CommentDtos.CommentResponse(c.getId(), c.getUser().getUsername(), c.getContent(), c.getCreatedAt()))
                .toList();
    }

    @Override
    public CommentDtos.CommentResponse createComment(Long postId, String email, CommentDtos.CreateCommentRequest request) {
        var post = postRepository.findById(postId).orElseThrow(() -> new ResourceNotFoundException("Post not found"));
        var user = userRepository.findByEmail(email).orElseThrow(() -> new ResourceNotFoundException("User not found"));
        Comment comment = Comment.builder()
                .post(post)
                .user(user)
                .content(request.content())
                .approved(true)
                .build();
        comment = commentRepository.save(comment);
        return new CommentDtos.CommentResponse(comment.getId(), user.getUsername(), comment.getContent(), comment.getCreatedAt());
    }
}
