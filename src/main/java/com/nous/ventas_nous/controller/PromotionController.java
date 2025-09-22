package com.nous.ventas_nous.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nous.ventas_nous.model.dto.promotions.PromotionCreateDto;
import com.nous.ventas_nous.model.dto.promotions.PromotionResponseDto;
import com.nous.ventas_nous.model.dto.promotions.PromotionUpdateDto;
import com.nous.ventas_nous.service.PromotionService;

@RestController
@RequestMapping("/api/promotions")
@CrossOrigin("http://localhost:3000")
public class PromotionController {

    @Autowired
    private PromotionService promotionService;

    @PostMapping("/create")
    public ResponseEntity<Void> createPromotion(@RequestBody PromotionCreateDto dto) {
        promotionService.createPromotion(dto);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/list")
    public ResponseEntity<List<PromotionResponseDto>> getAllPromotions() {
        return ResponseEntity.ok(promotionService.getAllPromotions());
    }

    @GetMapping("/search")
    public ResponseEntity<List<PromotionResponseDto>> getPromotionsByBank(@RequestParam String bank) {
        return ResponseEntity.ok(promotionService.getPromotionsByBank(bank));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<Void> updatePromotion(@PathVariable Long id, @RequestBody PromotionUpdateDto dto) {
        promotionService.updatePromotion(id, dto);
        return ResponseEntity.ok().build();
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deletePromotion(@PathVariable Long id) {
        promotionService.deletePromotion(id);
        return ResponseEntity.noContent().build();
    }

}
