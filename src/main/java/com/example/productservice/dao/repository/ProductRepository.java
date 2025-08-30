package com.example.productservice.dao.repository;

import com.example.productservice.dao.entity.ProductEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ProductRepository extends MongoRepository<ProductEntity, String> {
    List<ProductEntity> findByNameContainingIgnoreCaseAndCategoryId(String name, long categoryId);

    List<ProductEntity> findByNameContainingIgnoreCase(String name);

    List<ProductEntity> findByCategoryId(Long categoryId);

    List<ProductEntity> findByMerchantId(Long merchantId);
}


