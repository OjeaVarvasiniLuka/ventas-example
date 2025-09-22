package com.nous.ventas_nous.model.dto.promotions;

public class PromotionCreateDto {

    private String bank;
    private int percDiscount;
    private String description;

    // Getters y setters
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
