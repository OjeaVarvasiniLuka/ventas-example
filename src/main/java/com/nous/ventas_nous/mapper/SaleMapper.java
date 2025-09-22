package com.nous.ventas_nous.mapper;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.nous.ventas_nous.exception.BusinessException;
import com.nous.ventas_nous.model.Cash;
import com.nous.ventas_nous.model.CostPrice;
import com.nous.ventas_nous.model.Credit;
import com.nous.ventas_nous.model.Debit;
import com.nous.ventas_nous.model.Payment;
import com.nous.ventas_nous.model.Product;
import com.nous.ventas_nous.model.Promotion;
import com.nous.ventas_nous.model.Sale;
import com.nous.ventas_nous.model.Saled;
import com.nous.ventas_nous.model.dto.payments.PaymentCreateDto;
import com.nous.ventas_nous.model.dto.sales.SaleCreateDto;
import com.nous.ventas_nous.model.dto.sales.SaleResponseDto;

@Component
public class SaleMapper {

    @Autowired
    private ProductMapper productMapper;
    
    @Autowired
    private PaymentMapper paymentMapper;

    public Sale createSaleFromDto(SaleCreateDto dto, List<Product> products, Promotion promotion) {
        Sale sale;

        switch (dto.getSaleType()) {
            case "SALED":
                sale = new Saled();
                break;
            case "COSTPRICE":
                CostPrice costPrice = new CostPrice();
                costPrice.setUserName(dto.getUserName());
                sale = costPrice;
                break;
            default:
                throw new BusinessException("Tipo de venta no válido: " + dto.getSaleType());
        }

        sale.setProducts(products);
        sale.setAppliedProm(promotion);

        double total = 0;
        if (sale instanceof CostPrice) {
            total = products.stream().mapToDouble(Product::getCost).sum();
        } else {
            total = products.stream().mapToDouble(Product::getPrice).sum();
        }

        // Aplicar descuento si hay promoción
        if (promotion != null) {
            total *= (1 - (promotion.getPercDiscount() / 100.0));
        }

        sale.setTotal(total);
        sale.setDate(LocalDate.now());
        return sale;
    }

    public SaleResponseDto toResponseDto(Sale sale) {
        SaleResponseDto dto = new SaleResponseDto();
        dto.setId(sale.getId());
        dto.setSaleType(sale.getClass().getSimpleName().toUpperCase()); // Ej: SALed, Returned
        dto.setTotal(sale.getTotal());
        dto.setTotalPayed(sale.getTotalPayed());
        dto.setDate(sale.getDate());

        if (sale.getAppliedProm() != null) {
            dto.setPromotionId(sale.getAppliedProm().getId());
        }

        dto.setProducts(
            sale.getProducts().stream()
                .map(productMapper::convertToResponseDto)
                .toList()
        );

        dto.setPayments(
            sale.getPayMethods().stream()
                .map(paymentMapper::toResponseDto)
                .toList()
        );

        return dto;
    }

    public List<Payment> createPaymentsFromDto(List<PaymentCreateDto> dtos, Sale sale) {
        List<Payment> payments = new ArrayList<>();

        for (PaymentCreateDto dto : dtos) {
            Payment payment;

            switch (dto.getType().toUpperCase()) {
                case "CASH":
                    payment = new Cash();
                    break;
                case "DEBIT":
                    payment = new Debit();
                    break;
                case "CREDIT":
                    Credit credit = new Credit();
                    credit.setQuota(dto.getQuota() != null ? dto.getQuota() : 1);
                    payment = credit;
                    break;
                default:
                    throw new BusinessException("Tipo de pago no válido: " + dto.getType());
            }

            payment.setTotal(dto.getTotal());
            payment.setSale(sale);
            payments.add(payment);
        }

        return payments;
    }
}
