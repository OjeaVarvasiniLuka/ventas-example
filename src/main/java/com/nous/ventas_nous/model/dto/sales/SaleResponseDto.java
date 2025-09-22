package com.nous.ventas_nous.model.dto.sales;

import java.time.LocalDate;
import java.util.List;

import com.nous.ventas_nous.model.dto.payments.PaymentResponseDto;
import com.nous.ventas_nous.model.dto.products.ProductResponseDto;

public class SaleResponseDto {
    private Long id;
    private String saleType;
    private double total;
    private double totalPayed;
    private Long promotionId;
    private List<ProductResponseDto> products;
    private List<PaymentResponseDto> payments;
    private LocalDate date;

    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getSaleType() {
        return saleType;
    }
    
    public void setSaleType(String saleType) {
        this.saleType = saleType;
    }
    
    public double getTotal() {
        return total;
    }
    
    public void setTotal(double total) {
        this.total = total;
    }
    
    public double getTotalPayed() {
        return totalPayed;
    }
    
    public void setTotalPayed(double totalPayed) {
        this.totalPayed = totalPayed;
    }
    
    public Long getPromotionId() {
        return promotionId;
    }
    
    public void setPromotionId(Long promotionId) {
        this.promotionId = promotionId;
    }
    
    public List<ProductResponseDto> getProducts() {
        return products;
    }
    
    public void setProducts(List<ProductResponseDto> products) {
        this.products = products;
    }
    
    public List<PaymentResponseDto> getPayments() {
        return payments;
    }
    
    public void setPayments(List<PaymentResponseDto> payments) {
        this.payments = payments;
    }
    
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}

