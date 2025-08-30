package com.example.productservice.mapper;

import com.example.productservice.dao.entity.MerchantEntity;
import com.example.productservice.model.dto.MerchantDto;

import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface MerchantMapper {

    MerchantEntity toMerchantEntity(MerchantDto dto);

    MerchantDto toMerchantDto(MerchantEntity entity);
}


