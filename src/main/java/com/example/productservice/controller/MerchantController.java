package com.example.productservice.controller;

import com.example.productservice.model.dto.MerchantDto;
import com.example.productservice.service.MerchantService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/merchants")
@RequiredArgsConstructor
public class MerchantController {

    private final MerchantService merchantService;

    @PostMapping
    public ResponseEntity<MerchantDto> createMerchant(@RequestBody MerchantDto dto) {
        MerchantDto created = merchantService.createMerchant(dto);
        return ResponseEntity.ok(created);
    }

    @GetMapping
    public ResponseEntity<List<MerchantDto>> getAllMerchants() {
        List<MerchantDto> merchants = merchantService.getAllMerchants();
        return ResponseEntity.ok(merchants);
    }

    @GetMapping("/{id}")
    public ResponseEntity<MerchantDto> getMerchantById(@PathVariable String id) {
        MerchantDto merchant = merchantService.getMerchantById(id);
        return ResponseEntity.ok(merchant);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMerchant(@PathVariable String id) {
        merchantService.deleteMerchant(id);
        return ResponseEntity.noContent().build();
    }
}


