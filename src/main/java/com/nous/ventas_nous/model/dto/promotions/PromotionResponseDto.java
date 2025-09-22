package com.nous.ventas_nous.model.dto.promotions;

public class PromotionResponseDto {

    private Long id;
    private String bank;
    private int percDiscount;
    private String description;

    // Getters y setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getBank() {
        return bank;
    }

    public void setBank(String bank) {
        this.bank = bank;
    }

    public int getPercDiscount() {
        return percDiscount;
    }

    public void setPercDiscount(int percDiscount) {
        this.percDiscount = percDiscount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description){
        this.description = description;
    }
}
