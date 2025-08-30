package com.example.productservice.dao.repository;

import com.example.productservice.dao.entity.MerchantEntity;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface MerchantRepository extends MongoRepository<MerchantEntity, String> {
}

