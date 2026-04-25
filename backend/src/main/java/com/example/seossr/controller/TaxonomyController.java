package com.example.seossr.controller;

import com.example.seossr.dto.ApiResponse;
import com.example.seossr.entity.Category;
import com.example.seossr.entity.Tag;
import com.example.seossr.repository.CategoryRepository;
import com.example.seossr.repository.TagRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class TaxonomyController {
    private final CategoryRepository categoryRepository;
    private final TagRepository tagRepository;

    @GetMapping("/api/categories")
    public ApiResponse<List<Category>> categories() {
        return ApiResponse.<List<Category>>builder().success(true).data(categoryRepository.findAll()).build();
    }

    @GetMapping("/api/tags")
    public ApiResponse<List<Tag>> tags() {
        return ApiResponse.<List<Tag>>builder().success(true).data(tagRepository.findAll()).build();
    }
}
