package com.nous.ventas_nous.service;

import java.time.LocalDate;
import java.util.List;

import com.nous.ventas_nous.model.dto.debts.DebtCreateDto;
import com.nous.ventas_nous.model.dto.debts.DebtResponseDto;

public interface DebtService {

    void createDebt(DebtCreateDto dto);

    public List<DebtResponseDto> getAll();

    public DebtResponseDto getById(Long id);

    public List<DebtResponseDto> getByClientDni(String dni);

    public List<DebtResponseDto> getByDateRange(LocalDate start, LocalDate end);

    public List<DebtResponseDto> getByAmount(double amount);
    
}
