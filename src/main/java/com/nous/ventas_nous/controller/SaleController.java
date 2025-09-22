package com.nous.ventas_nous.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nous.ventas_nous.exception.BalancePaymentException;
import com.nous.ventas_nous.model.dto.sales.SaleCreateDto;
import com.nous.ventas_nous.model.dto.sales.SaleResponseDto;
import com.nous.ventas_nous.service.SaleService;

@RestController
@RequestMapping("/api/sales")
@CrossOrigin("http://localhost:3000")
public class SaleController {

    @Autowired private SaleService saleService;

    @PostMapping("/create")
    public ResponseEntity<Void> createSale(@RequestBody SaleCreateDto saleDto) {
        saleService.createSale(saleDto);
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @ExceptionHandler(BalancePaymentException.class)
    public ResponseEntity<String> handleBalancePaymentException(BalancePaymentException ex) {
        return ResponseEntity
                .badRequest()
                .body(ex.getMessage());
    }


    @PutMapping("/{id}/return")
    public ResponseEntity<Void> returnSale(@PathVariable Long id, @RequestBody String userDni) {
        saleService.returnSale(id, userDni);
        return ResponseEntity.ok().build();
    }

    @PutMapping("/{id}/cancel")
    public ResponseEntity<Void> cancelSale(@PathVariable Long id) {
        saleService.cancelSale(id);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/list")
    public ResponseEntity<List<SaleResponseDto>> getAllSales() {
        return ResponseEntity.ok(saleService.getAllSales());
    }

    @GetMapping("/list-saled")
    public ResponseEntity<List<SaleResponseDto>> getAllSaled() {
        return ResponseEntity.ok(saleService.getAllSaled());
    }
    
    @GetMapping("/list-today")
    public List<SaleResponseDto> listTodaySales() {
        return saleService.getSalesToday();
    }

    @GetMapping("/{id}")
    public ResponseEntity<SaleResponseDto> getSaleById(@PathVariable Long id) {
        return ResponseEntity.ok(saleService.getSaleById(id));
    }

    @GetMapping("/filter")
    public ResponseEntity<List<SaleResponseDto>> searchSales(
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate date,
        @RequestParam(required = false) Double totalPayed
    ) {
        List<SaleResponseDto> results = saleService.searchSales(date, totalPayed);
        return ResponseEntity.ok(results);
    }

    @GetMapping("/list-filtered")
    public ResponseEntity<List<SaleResponseDto>> getSalesWithFilters(
        @RequestParam(required = false) @DateTimeFormat(pattern = "dd-MM-yyyy") LocalDate date,
        @RequestParam(required = false) Double totalPayed,
        @RequestParam(required = false) Boolean promotion,        // true/false
        @RequestParam(required = false) Boolean pagoCompleto,     // true/false
        @RequestParam(required = false) String metodoPago         // CASH | DEBIT | CREDIT
    ) {
        System.out.println("Fecha recibida: " + date);
        List<SaleResponseDto> sales = saleService.getSalesWithFilters(date, totalPayed, promotion, pagoCompleto, metodoPago);
        return ResponseEntity.ok(sales);
    }


}

