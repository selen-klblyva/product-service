package com.example.productservice.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.math.BigDecimal;

@Data
public class ProductCreateUpdateDto {

        @NotBlank(message = "Name is required")
        private String name;

        @NotNull(message = "Price is required")
        private BigDecimal price;

        @NotBlank(message = "Description is required")
        private String description;

        @NotNull(message = "CategoryId is required")
        private Long merchantId;

        @NotNull(message = "CategoryId is required")
        private Long categoryId;

}

