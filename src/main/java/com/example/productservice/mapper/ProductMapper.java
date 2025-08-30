package com.example.productservice.mapper;

import com.example.productservice.dao.entity.ProductEntity;
import com.example.productservice.model.dto.ProductCreateUpdateDto;
import com.example.productservice.model.dto.ProductDto;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    ProductDto toProductDto(ProductEntity entity);

    ProductEntity toProductEntity(ProductCreateUpdateDto dto);
}

