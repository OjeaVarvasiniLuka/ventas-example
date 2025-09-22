package com.nous.ventas_nous.model.dto.products;

public class ProductSearchDto {
    private String description;
    private String brand;
    private String size;
    private Double minPrice;
    private Double maxPrice;
    private Double minCost;
    private Double maxCost;

    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
    }
    
    public String getBrand() {
        return brand;
    }
    
    public void setBrand(String brand) {
        this.brand = brand;
    }
    
    public String getSize() {
        return size;
    }
    
    public void setSize(String size) {
        this.size = size;
    }
    
    public Double getMinPrice() {
        return minPrice;
    }
    
    public void setMinPrice(Double minPrice) {
        this.minPrice = minPrice;
    }
    
    public Double getMaxPrice() {
        return maxPrice;
    }
    
    public void setMaxPrice(Double maxPrice) {
        this.maxPrice = maxPrice;
    }
    
    public Double getMinCost() {
        return minCost;
    }
    
    public void setMinCost(Double minCost) {
        this.minCost = minCost;
    }
    
    public Double getMaxCost() {
        return maxCost;
    }
    
    public void setMaxCost(Double maxCost) {
        this.maxCost = maxCost;
    }
    
}

