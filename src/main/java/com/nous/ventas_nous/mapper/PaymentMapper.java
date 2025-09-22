package com.nous.ventas_nous.mapper;

import org.springframework.stereotype.Component;

import com.nous.ventas_nous.exception.BusinessException;
import com.nous.ventas_nous.model.Cash;
import com.nous.ventas_nous.model.Credit;
import com.nous.ventas_nous.model.Debit;
import com.nous.ventas_nous.model.Payment;
import com.nous.ventas_nous.model.dto.payments.PaymentCreateDto;
import com.nous.ventas_nous.model.dto.payments.PaymentResponseDto;

@Component
public class PaymentMapper {
    public Payment convertToEntity(PaymentCreateDto dto) {
        return switch (dto.getType().toUpperCase()) {
            case "CASH" -> {
                Cash cash = new Cash();
                yield setCommonFields(cash, dto);
            }
            case "DEBIT" -> {
                Debit debit = new Debit();
                yield setCommonFields(debit, dto);
            }
            case "CREDIT" -> {
                Credit credit = new Credit();
                credit.setQuota(dto.getQuota());
                yield setCommonFields(credit, dto);
            }
            default -> throw new BusinessException("Tipo de pago no válido: " + dto.getType());
        };
    }

    public PaymentResponseDto toResponseDto(Payment payment) {
        PaymentResponseDto dto = new PaymentResponseDto();
        dto.setId(payment.getId());
        dto.setTotal(payment.getTotal());
        dto.setType(payment.getClass().getSimpleName().toUpperCase());

        if (payment instanceof Credit credit) {
            dto.setQuota(credit.getQuota());
        }

        return dto;
    }


    private Payment setCommonFields(Payment payment, PaymentCreateDto dto) {
        payment.setTotal(dto.getTotal());
        return payment;
    }
}
