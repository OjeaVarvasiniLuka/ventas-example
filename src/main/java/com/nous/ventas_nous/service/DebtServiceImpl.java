package com.nous.ventas_nous.service;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nous.ventas_nous.exception.ResourceNotFoundException;
import com.nous.ventas_nous.mapper.DebtMapper;
import com.nous.ventas_nous.model.Customer;
import com.nous.ventas_nous.model.Debt;
import com.nous.ventas_nous.model.Sale;
import com.nous.ventas_nous.model.dto.debts.DebtCreateDto;
import com.nous.ventas_nous.model.dto.debts.DebtResponseDto;
import com.nous.ventas_nous.repository.CustomerRepository;
import com.nous.ventas_nous.repository.DebtRepository;
import com.nous.ventas_nous.repository.SaleRepository;

@Service
public class DebtServiceImpl implements DebtService {

    @Autowired
    private DebtRepository debtRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private SaleRepository saleRepository;

    @Autowired
    private DebtMapper debtMapper;

    @Override
    public void createDebt(DebtCreateDto dto) {
        Customer customer = customerRepository.findById(dto.getClientId())
                .orElseThrow(() -> new ResourceNotFoundException("Cliente con ID " + dto.getClientId() + " no encontrado"));

        Sale sale = null;
        if (dto.getSaleId() != null) {
            sale = saleRepository.findById(dto.getSaleId())
                    .orElseThrow(() -> new ResourceNotFoundException("Venta con ID " + dto.getSaleId() + " no encontrada"));
        }

        Debt debt = debtMapper.convertToEntity(dto, customer, sale);

        debtRepository.save(debt);

        // Restar del balance del cliente
        customer.setBalance(customer.getBalance() - dto.getAmount());
        customerRepository.save(customer);
    }

    @Override
    public List<DebtResponseDto> getAll() {
        return debtRepository.findAll()
            .stream()
            .map(debtMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    public DebtResponseDto getById(Long id) {
        Debt debt = debtRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Deuda con ID " + id + " no encontrada"));
        return debtMapper.toDto(debt);
    }

    @Override
    public List<DebtResponseDto> getByClientDni(String dni) {
        Customer client = customerRepository.findByDni(dni)
            .orElseThrow(() -> new ResourceNotFoundException("Cliente con DNI " + dni + " no encontrado"));

        return debtRepository.findByClient(client)
            .stream()
            .map(debtMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    public List<DebtResponseDto> getByDateRange(LocalDate start, LocalDate end) {
        // Si no se pasa ninguno, se devuelven todas
        if (start == null && end == null) {
            return getAll();
        }

        // Si solo falta una de las fechas, se completa con extremos amplios
        if (start == null) start = LocalDate.of(2000, 1, 1);
        if (end == null) end = LocalDate.now();

        return debtRepository.findByDateBetween(start, end)
            .stream()
            .map(debtMapper::toDto)
            .collect(Collectors.toList());
    }

    @Override
    public List<DebtResponseDto> getByAmount(double amount) {
        return debtRepository.findByAmountGreaterThan(amount)
            .stream()
            .map(debtMapper::toDto)
            .collect(Collectors.toList());
    }
}

