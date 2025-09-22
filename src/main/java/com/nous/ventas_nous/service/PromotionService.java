package com.nous.ventas_nous.service;

import java.util.List;

import com.nous.ventas_nous.model.dto.promotions.PromotionCreateDto;
import com.nous.ventas_nous.model.dto.promotions.PromotionResponseDto;
import com.nous.ventas_nous.model.dto.promotions.PromotionUpdateDto;

public interface PromotionService {

    public void createPromotion(PromotionCreateDto dto);

    public List<PromotionResponseDto> getAllPromotions();

    public List<PromotionResponseDto> getPromotionsByBank(String bank);

    public void updatePromotion(Long id, PromotionUpdateDto dto);

    public void deletePromotion(Long id);

}
