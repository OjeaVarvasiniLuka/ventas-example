package com.nous.ventas_nous.mapper;

import org.springframework.stereotype.Component;

import com.nous.ventas_nous.model.Customer;
import com.nous.ventas_nous.model.Debt;
import com.nous.ventas_nous.model.Sale;
import com.nous.ventas_nous.model.dto.debts.DebtCreateDto;
import com.nous.ventas_nous.model.dto.debts.DebtResponseDto;

@Component
public class DebtMapper {

    // Convierte DTO a entidad (sin ID, se setea desde el Service)
    public Debt convertToEntity(DebtCreateDto dto, Customer customer, Sale sale) {
        Debt debt = new Debt();
        debt.setDate(dto.getDate());
        debt.setAmount(dto.getAmount());
        debt.setClient(customer);
        debt.setOwedSale(sale); // puede ser null
        return debt;
    }

    public DebtResponseDto toDto(Debt debt) {
        DebtResponseDto dto = new DebtResponseDto();
        dto.setId(debt.getId());
        dto.setDate(debt.getDate());
        dto.setAmount(debt.getAmount());
        dto.setClientName(debt.getClient().getName());
        dto.setClientDni(debt.getClient().getDni());
        dto.setSaleId(debt.getOwedSale() != null ? debt.getOwedSale().getId() : null);
        return dto;
    }

}
