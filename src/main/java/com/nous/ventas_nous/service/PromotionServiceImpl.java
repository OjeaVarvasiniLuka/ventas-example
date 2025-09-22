package com.nous.ventas_nous.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nous.ventas_nous.exception.ResourceNotFoundException;
import com.nous.ventas_nous.mapper.PromotionMapper;
import com.nous.ventas_nous.model.Promotion;
import com.nous.ventas_nous.model.dto.promotions.PromotionCreateDto;
import com.nous.ventas_nous.model.dto.promotions.PromotionResponseDto;
import com.nous.ventas_nous.model.dto.promotions.PromotionUpdateDto;
import com.nous.ventas_nous.repository.PromotionRepository;

@Service
public class PromotionServiceImpl implements PromotionService {

    @Autowired
    private PromotionRepository promotionRepository;

    @Autowired
    private PromotionMapper promotionMapper;

    @Override
    public void createPromotion(PromotionCreateDto dto) {
        Promotion promotion = promotionMapper.toPromotion(dto);
        promotionRepository.save(promotion);
    }

    @Override
    public List<PromotionResponseDto> getAllPromotions() {
        return promotionRepository.findAll().stream()
                .map(promotionMapper::toResponseDto)
                .toList();
    }

    @Override
    public List<PromotionResponseDto> getPromotionsByBank(String bank) {
        return promotionRepository.findByBankIgnoreCaseContaining(bank).stream()
                .map(promotionMapper::toResponseDto)
                .toList();
    }

    @Override
    public void updatePromotion(Long id, PromotionUpdateDto dto) {
        Promotion promotion = promotionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Promoción con ID " + id + " no encontrada"));

        promotion.setBank(dto.getBank());
        promotion.setPercDiscount(dto.getPercDiscount());
        promotion.setDescription(dto.getDescription());

        promotionRepository.save(promotion);
    }

    @Override
    public void deletePromotion(Long id) {
        Promotion promotion = promotionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Promoción con ID " + id + " no encontrada"));

        promotionRepository.delete(promotion);
    }

}
