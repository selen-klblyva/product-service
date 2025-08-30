package com.example.productservice.service;

import com.example.productservice.client.AuthClient;
import com.example.productservice.dao.entity.ProductEntity;
import com.example.productservice.dao.repository.ProductRepository;
import com.example.productservice.exception.AccessDeniedException;
import com.example.productservice.exception.NotFoundException;
import com.example.productservice.mapper.ProductMapper;
import com.example.productservice.model.dto.ProductCreateUpdateDto;
import com.example.productservice.model.dto.ProductDto;
import com.example.productservice.model.dto.UserDto;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;
    private final AuthClient authClient;

    public ProductDto createProduct(ProductCreateUpdateDto dto, String token) {
        // Tokeni başlıq formasında göndəririk "Bearer <token>"
        String bearerToken = "Bearer " + token;

        // validateToken artıq boolean qaytarır, ona görə getBody() lazım deyil
        boolean validResponse = authClient.validateToken(bearerToken);
        if (!validResponse) {
            throw new RuntimeException("Invalid token");
        }

        UserDto merchant = authClient.getUserById(String.valueOf(dto.getMerchantId()));
        if (!"MERCHANT".equalsIgnoreCase(merchant.getRole())) {
            throw new RuntimeException("User is not authorized as MERCHANT");
        }

        ProductEntity entity = new ProductEntity();
        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        entity.setPrice(dto.getPrice());
        entity.setMerchantId(dto.getMerchantId());
        entity.setCategoryId(dto.getCategoryId());

        ProductEntity saved = productRepository.save(entity);

        ProductDto dtoResult = new ProductDto();
        dtoResult.setId(saved.getId());
        dtoResult.setName(saved.getName());
        dtoResult.setDescription(saved.getDescription());
        dtoResult.setPrice(saved.getPrice());
        dtoResult.setMerchantId(saved.getMerchantId());
        dtoResult.setCategoryId(saved.getCategoryId());

        return dtoResult;
    }

    public List<ProductDto> getAllProducts(String name, Long categoryId) {
        List<ProductEntity> products;
        if (name != null && categoryId != null) {
            products = productRepository.findByNameContainingIgnoreCaseAndCategoryId(name, categoryId);
        } else if (name != null) {
            products = productRepository.findByNameContainingIgnoreCase(name);
        } else if (categoryId != null) {
            products = productRepository.findByCategoryId(categoryId);
        } else {
            products = productRepository.findAll();
        }

        return products.stream().map(entity -> {
            ProductDto dto = new ProductDto();
            dto.setId(entity.getId());
            dto.setName(entity.getName());
            dto.setPrice(entity.getPrice());
            dto.setDescription(entity.getDescription());
            dto.setCategoryId(entity.getCategoryId());
            dto.setMerchantId(entity.getMerchantId());
            return dto;
        }).collect(Collectors.toList());
    }


    public List<ProductDto> getAllProductsForAdmin() {
        return productRepository.findAll().stream()
                .map(product -> {
                    ProductDto dto = new ProductDto();
                    dto.setId(product.getId());
                    dto.setName(product.getName());
                    dto.setDescription(product.getDescription());
                    dto.setPrice(product.getPrice());
                    dto.setCategoryId(product.getCategoryId());
                    dto.setMerchantId(product.getMerchantId());
                    return dto;
                })
                .collect(Collectors.toList());
    }

    public ProductDto updateProduct(String id, ProductCreateUpdateDto dto) {
        ProductEntity entity = productRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        entity.setName(dto.getName());
        entity.setDescription(dto.getDescription());
        entity.setPrice(dto.getPrice());
        entity.setCategoryId(dto.getCategoryId());

        UserDto merchant = authClient.getUserById(String.valueOf(dto.getMerchantId()));
        if (!"MERCHANT".equals(merchant.getRole())) {
            throw new RuntimeException("User is not authorized as MERCHANT");
        }
        entity.setMerchantId(dto.getMerchantId());

        ProductEntity saved = productRepository.save(entity);
        return productMapper.toProductDto(saved);
    }

    public void deleteProductByMerchant(String productId, Long merchantId) {
        ProductEntity product = productRepository.findById(productId)
                .orElseThrow(() -> new
                        NotFoundException("Product not found with id: " + productId, "ERR_PRODUCT_NOT_FOUND"));

        if (!product.getMerchantId().equals(merchantId)) {
            log.warn("Merchant {} tried to delete product {} without permission", merchantId, productId);
            throw new AccessDeniedException("You do not have permission to delete this product", "ERR_ACCESS_DENIED");
        }

        productRepository.delete(product);
        log.info("Product with id {} deleted by merchant {}", productId, merchantId);
    }

    public void deleteProductByAdmin(String productId) {
        ProductEntity product = productRepository.findById(productId)
                .orElseThrow(() -> new NotFoundException("Product not found with id: " + productId, "ERR_PRODUCT_NOT_FOUND"));

        productRepository.delete(product);
        log.info("Product with id {} deleted by admin", productId);
    }

    public ProductDto getProductById(String productId) {
        ProductEntity product = productRepository.findById(productId)
                .orElseThrow(() -> new RuntimeException("Product not found"));

        // Manual mapping
        ProductDto dto = new ProductDto();
        dto.setId(product.getId());
        dto.setName(product.getName());
        dto.setPrice(product.getPrice());
        dto.setDescription(product.getDescription());
        dto.setCategoryId(product.getCategoryId());
        dto.setMerchantId(product.getMerchantId());

        return dto;
    }

    public List<ProductDto> getProductIdsByMerchant(Long merchantId) {
        List<ProductEntity> products = productRepository.findByMerchantId(merchantId);

        return products.stream()
                .map(p -> {
                    ProductDto dto = new ProductDto();
                    dto.setId(p.getId());
                    dto.setName(p.getName());
                    dto.setPrice(p.getPrice());
                    // digər lazımi field-lar
                    return dto;
                })
                .collect(Collectors.toList());
    }


   /* public List<Long> getProductIdsByMerchant(Long merchantId) {
        // Merchant-ə aid olan məhsulları götürürük
        List<ProductEntity> products = productRepository.findByMerchantId(merchantId);

        // Məhsulların ID-lərini siyahıya çeviririk
        return products.stream()
                .map(ProductEntity::getId)
                .collect(Collectors.toList());
    }

    */
}


