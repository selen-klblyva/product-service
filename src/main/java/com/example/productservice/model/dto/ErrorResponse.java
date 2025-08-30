package com.example.productservice.model.dto;

import lombok.Builder;

@Builder
public record ErrorResponse(

        String code,
        String error,
        String message,
        java.time.LocalDateTime now, int value) {
}