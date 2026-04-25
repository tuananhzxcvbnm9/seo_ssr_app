package com.example.seossr.dto;

import lombok.Builder;

@Builder
public record ApiResponse<T>(boolean success, T data, String message) {
}
