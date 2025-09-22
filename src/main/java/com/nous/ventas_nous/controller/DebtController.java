package com.nous.ventas_nous.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nous.ventas_nous.model.dto.debts.DebtResponseDto;
import com.nous.ventas_nous.service.DebtService;


@RestController
@RequestMapping("/api/debts")
@CrossOrigin("http://localhost:3000")
public class DebtController /*~~(Could not parse as Java)~~>*/{


    @Autowired
    private DebtService service;

    @GetMapping("/list")
    public ResponseEntity<List<DebtResponseDto>> getAllDebts() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DebtResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @GetMapping("/by-client")
    public ResponseEntity<List<DebtResponseDto>> getByClient(@RequestParam String dni) {
        return ResponseEntity.ok(service.getByClientDni(dni));
    }

    @GetMapping("/by-date")
    public ResponseEntity<List<DebtResponseDto>> getByDate(
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
        @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end
    ) {
        return ResponseEntity.ok(service.getByDateRange(start, end));
    }

    @GetMapping("/by-amount")
    public ResponseEntity<List<DebtResponseDto>> getByAmount(@RequestParam double amount) {
        return ResponseEntity.ok(service.getByAmount(amount));
    }
    
}
