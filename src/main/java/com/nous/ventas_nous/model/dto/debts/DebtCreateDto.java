package com.nous.ventas_nous.model.dto.debts;

import java.time.LocalDate;

public class DebtCreateDto {
    private LocalDate date;
    private double amount;
    private Long clientId;
    private Long saleId;

    public LocalDate getDate() {
        return date;
    }

    public double getAmount() {
        return amount;
    }

    public Long getClientId() {
        return clientId;
    }

    public Long getSaleId() {
        return saleId;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public void setSaleId(Long saleId) {
        this.saleId = saleId;
    }
}

