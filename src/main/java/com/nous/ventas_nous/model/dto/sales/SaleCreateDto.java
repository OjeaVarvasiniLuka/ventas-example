package com.nous.ventas_nous.model.dto.sales;

import java.util.List;

import com.nous.ventas_nous.model.dto.payments.PaymentCreateDto;

public class SaleCreateDto {
    private String saleType; // "SALED", "COSTPRICE", etc.
    private List<Long> productIds;
    private List<PaymentCreateDto> payments;
    private Long promotionId; // opcional
    private String userName; // solo si es venta al costo
    private Long customerId; // requerido si hay deuda


    public String getSaleType() {
        return saleType;
    }

    public List<Long> getProductIds() {
        return productIds;
    }

    public List<PaymentCreateDto> getPayments() {
        return payments;
    }

    public Long getPromotionId() {
        return promotionId;
    }

    public String getUserName() {
        return userName;
    }

    public void setSaleType(String saleType) {
        this.saleType = saleType;
    }

    public void setProductIds(List<Long> productIds) {
        this.productIds = productIds;
    }

    public void setPayments(List<PaymentCreateDto> payments) {
        this.payments = payments;
    }

    public void setPromotionId(Long promotionId) {
        this.promotionId = promotionId;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public Long getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Long customerId) {
        this.customerId = customerId;
    }
}

