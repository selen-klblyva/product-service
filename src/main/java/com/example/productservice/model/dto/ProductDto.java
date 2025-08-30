package com.example.productservice.model.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductDto {

    private String id;
    private String name;
    private BigDecimal price;
    private String description;
    private Long categoryId;
    private Long merchantId;
}
