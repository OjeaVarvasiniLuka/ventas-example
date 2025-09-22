package com.nous.ventas_nous.model.dto.payments;

public class PaymentResponseDto {
    private Long id;
    private String type; // CASH, DEBIT, CREDIT
    private double total;
    private Integer quota; // Solo si es CREDIT

    public PaymentResponseDto() {}

    public PaymentResponseDto(Long id, String type, double total, Integer quota) {
        this.id = id;
        this.type = type;
        this.total = total;
        this.quota = quota;
    }

    // Getters y Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public Integer getQuota() {
        return quota;
    }

    public void setQuota(Integer quota) {
        this.quota = quota;
    }
}
