package com.nous.ventas_nous.service;

import java.time.LocalDate;
import java.util.List;

import com.nous.ventas_nous.model.dto.sales.SaleCreateDto;
import com.nous.ventas_nous.model.dto.sales.SaleResponseDto;

public interface SaleService {

    public void createSale(SaleCreateDto saleDto);

    void returnSale(Long saleId, String userDni);

    public void cancelSale(Long saleId);

    public List<SaleResponseDto> getAllSales();

    public SaleResponseDto getSaleById(Long id);

    public List<SaleResponseDto> searchSales(LocalDate date, Double totalPayed);

    public List<SaleResponseDto> getSalesWithFilters(LocalDate date, Double totalPayed, Boolean promotion, Boolean pagoCompleto, String metodoPago);

    public List<SaleResponseDto> getAllSaled();

    List<SaleResponseDto> getSalesToday();
}
