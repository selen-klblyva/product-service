package com.example.productservice.controller;

import com.example.productservice.model.dto.ProductCreateUpdateDto;
import com.example.productservice.model.dto.ProductDto;
import com.example.productservice.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/merchant/{merchantId}")
    public ResponseEntity<List<ProductDto>> getProductIdsByMerchant(@PathVariable Long merchantId) {
        List<ProductDto> products = productService.getProductIdsByMerchant(merchantId);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/{productId}")
    public ResponseEntity<ProductDto> getProductById(@PathVariable String productId) {
        ProductDto product = productService.getProductById(productId);
        return ResponseEntity.ok(product);
    }

    @GetMapping
    public ResponseEntity<List<ProductDto>> getAllProducts(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Long categoryId) {
        List<ProductDto> products = productService.getAllProducts(name, categoryId);
        return ResponseEntity.ok(products);
    }

    @GetMapping("/admin")
    public ResponseEntity<List<ProductDto>> getAllProductsForAdmin() {
        List<ProductDto> products = productService.getAllProductsForAdmin();
        return ResponseEntity.ok(products);
    }

    @PostMapping("/merchant")
    public ResponseEntity<ProductDto> createProduct(
            @RequestHeader("Authorization") String token,
            @Valid @RequestBody ProductCreateUpdateDto dto) {

        ProductDto createdProduct = productService.createProduct(dto, token);
        return ResponseEntity.ok(createdProduct);
    }


    @PutMapping("/merchant/{id}")
    public ResponseEntity<ProductDto> updateProduct(
            @PathVariable String id,
            @RequestBody ProductCreateUpdateDto dto) {
        ProductDto updated = productService.updateProduct(id, dto);
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/merchant/{productId}")
    public ResponseEntity<Void> deleteProductByMerchant(
            @PathVariable String productId,
            @RequestParam Long merchantId) {
        productService.deleteProductByMerchant(productId, merchantId);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/admin/{productId}")
    public ResponseEntity<Void> deleteProductByAdmin(@PathVariable String productId) {
        productService.deleteProductByAdmin(String.valueOf(productId));
        return ResponseEntity.noContent().build();
    }

}



