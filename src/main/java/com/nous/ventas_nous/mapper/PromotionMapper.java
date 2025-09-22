package com.nous.ventas_nous.mapper;

import org.springframework.stereotype.Component;

import com.nous.ventas_nous.model.Promotion;
import com.nous.ventas_nous.model.dto.promotions.PromotionCreateDto;
import com.nous.ventas_nous.model.dto.promotions.PromotionResponseDto;

@Component
public class PromotionMapper {

    public Promotion toPromotion(PromotionCreateDto dto) {
        Promotion promotion = new Promotion();
        promotion.setBank(dto.getBank());
        promotion.setPercDiscount(dto.getPercDiscount());
        promotion.setDescription(dto.getDescription());
        return promotion;
    }

    public PromotionResponseDto toResponseDto(Promotion promotion) {
        PromotionResponseDto dto = new PromotionResponseDto();
        dto.setId(promotion.getId());
        dto.setBank(promotion.getBank());
        dto.setPercDiscount(promotion.getPercDiscount());
        dto.setDescription(promotion.getDescription());
        return dto;
    }

}
