package com.example.productservice.service;

import com.example.productservice.dao.entity.MerchantEntity;
import com.example.productservice.dao.repository.MerchantRepository;
import com.example.productservice.mapper.MerchantMapper;
import com.example.productservice.model.dto.MerchantDto;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MerchantService {

    private final MerchantRepository merchantRepository;
    private final MerchantMapper merchantMapper;

    public MerchantDto createMerchant(MerchantDto dto) {
        MerchantEntity entity = MerchantEntity.builder()
                .shopName(dto.getShopName())
                .logoUrl(dto.getLogoUrl())
                .contactEmail(dto.getContactEmail())
                .build();

        MerchantEntity saved = merchantRepository.save(entity);

        MerchantDto responseDto = new MerchantDto();
        responseDto.setId(saved.getId());
        responseDto.setShopName(saved.getShopName());
        responseDto.setLogoUrl(saved.getLogoUrl());
        responseDto.setContactEmail(saved.getContactEmail());

        return responseDto;
    }

    public List<MerchantDto> getAllMerchants() {
        return merchantRepository.findAll()
                .stream()
                .map(entity -> {
                    MerchantDto responseDto = new MerchantDto();
                    responseDto.setId(entity.getId());
                    responseDto.setShopName(entity.getShopName());
                    responseDto.setLogoUrl(entity.getLogoUrl());
                    responseDto.setContactEmail(entity.getContactEmail());
                    return responseDto;
                })
                .collect(Collectors.toList());
    }

    public MerchantDto getMerchantById(String id) {
        MerchantEntity entity = merchantRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Merchant not found"));

        MerchantDto responseDto = new MerchantDto();
        responseDto.setId(entity.getId());
        responseDto.setShopName(entity.getShopName());
        responseDto.setLogoUrl(entity.getLogoUrl());
        responseDto.setContactEmail(entity.getContactEmail());
        return responseDto;
    }

    public void deleteMerchant(String id) {
        merchantRepository.deleteById(id);
    }
}
