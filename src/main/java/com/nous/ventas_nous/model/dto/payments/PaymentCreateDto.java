package com.nous.ventas_nous.model.dto.payments;

public class PaymentCreateDto {
    private String type; // "CASH", "DEBIT", "CREDIT"
    private double total;
    private Integer quota; // solo para CREDIT

    public String getType() {
        return type;
    }
    public double getTotal(){
        return total;
    }
    public Integer getQuota() {
        return quota;
    }
    public void setType(String type) {
        this.type = type;
    }
    public void setTotal(double total) {
        this.total = total;
    }
    public void setQuota(Integer quota) {
        this.quota = quota;
    }
}

