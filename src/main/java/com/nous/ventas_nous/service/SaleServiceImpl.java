package com.nous.ventas_nous.service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nous.ventas_nous.exception.BalancePaymentException;
import com.nous.ventas_nous.exception.BusinessException;
import com.nous.ventas_nous.exception.ResourceNotFoundException;
import com.nous.ventas_nous.mapper.SaleMapper;
import com.nous.ventas_nous.model.Canceled;
import com.nous.ventas_nous.model.Customer;
import com.nous.ventas_nous.model.Debt;
import com.nous.ventas_nous.model.Payment;
import com.nous.ventas_nous.model.Product;
import com.nous.ventas_nous.model.Promotion;
import com.nous.ventas_nous.model.Returned;
import com.nous.ventas_nous.model.Sale;
import com.nous.ventas_nous.model.Saled;
import com.nous.ventas_nous.model.State;
import com.nous.ventas_nous.model.dto.sales.SaleCreateDto;
import com.nous.ventas_nous.model.dto.sales.SaleResponseDto;
import com.nous.ventas_nous.repository.CustomerRepository;
import com.nous.ventas_nous.repository.DebtRepository;
import com.nous.ventas_nous.repository.PaymentRepository;
import com.nous.ventas_nous.repository.ProductRepository;
import com.nous.ventas_nous.repository.PromotionRepository;
import com.nous.ventas_nous.repository.SaleRepository;

import jakarta.transaction.Transactional;

@Service
public class SaleServiceImpl implements SaleService {

    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private PromotionRepository promotionRepository;
    @Autowired
    private SaleRepository saleRepository;
    @Autowired
    private PaymentRepository paymentRepository;
    @Autowired
    private CustomerRepository customerRepository;
    @Autowired
    private DebtRepository debtRepository;
    @Autowired
    private SaleMapper saleMapper;

    @Override
    @Transactional
    public void createSale(SaleCreateDto dto) {
        // 1. Obtener productos
        List<Product> products = productRepository.findAllById(dto.getProductIds());
        if (products.isEmpty()) {
            throw new ResourceNotFoundException("No se encontraron productos con los IDs proporcionados");
        }

        // Validar que no estén vendidos
        for (Product p : products) {
            if (p.getState() == State.Sold) {
                throw new BusinessException("El producto con código " + p.getCode() + " ya está vendido");
            }
        }

        // 2. Buscar promoción
        Promotion promotion = null;
        if (dto.getPromotionId() != null) {
            promotion = promotionRepository.findById(dto.getPromotionId())
                    .orElseThrow(() -> new ResourceNotFoundException("Promoción no encontrada"));
        }

        // 3. Crear venta
        Sale sale = saleMapper.createSaleFromDto(dto, products, promotion);

        BigDecimal totalVenta = BigDecimal.valueOf(sale.getTotal());
        BigDecimal totalPagadoDTO = dto.getPayments().stream()
                .map(p -> BigDecimal.valueOf(p.getTotal()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        // 4. Manejo de cliente y saldo a favor
        Customer customer = null;
        BigDecimal balanceUsado = BigDecimal.ZERO;
        if (dto.getCustomerId() != null) {
            customer = customerRepository.findById(dto.getCustomerId())
                    .orElseThrow(() -> new ResourceNotFoundException("Cliente con ID " + dto.getCustomerId() + " no encontrado"));

            BigDecimal balance = BigDecimal.valueOf(customer.getBalance());
            BigDecimal montoACobrar = totalVenta.subtract(balance).max(BigDecimal.ZERO);

            // Evitar pago excesivo
            if (totalPagadoDTO.compareTo(montoACobrar) > 0) {
                throw new BalancePaymentException(
                    String.format("El cliente solo debe pagar %.2f debido a su saldo a favor", montoACobrar.doubleValue())
                );
            }

            // Aplicar saldo a favor
            if (balance.compareTo(BigDecimal.ZERO) > 0) {
                balanceUsado = totalVenta.min(balance);
                customer.setBalance(balance.subtract(balanceUsado).doubleValue());
                customerRepository.save(customer);
            }
        }

        // 5. Total pagado real
        BigDecimal totalPagadoReal = totalPagadoDTO.add(balanceUsado);
        sale.setTotalPayed(totalPagadoReal.doubleValue());

        if (totalPagadoReal.compareTo(totalVenta) > 0) {
            throw new BusinessException("El total pagado no puede ser mayor al total de la venta");
        }

        // 6. Registrar deuda si existe
        if (totalPagadoReal.compareTo(totalVenta) < 0) {
            if (customer == null) {
                throw new BusinessException("Debe especificarse un cliente para registrar la deuda");
            }

            BigDecimal deuda = totalVenta.subtract(totalPagadoReal);
            customer.setBalance(customer.getBalance() - deuda.doubleValue());
            customerRepository.save(customer);

            Debt debt = new Debt();
            debt.setDate(LocalDate.now());
            debt.setAmount(deuda.doubleValue());
            debt.setClient(customer);
            debt.setOwedSale(sale);

            saleRepository.save(sale);
            debtRepository.save(debt);
        } else {
            saleRepository.save(sale);
        }

        // 7. Guardar métodos de pago
        List<Payment> payments = saleMapper.createPaymentsFromDto(dto.getPayments(), sale);
        paymentRepository.saveAll(payments);
        sale.setPayMethods(payments);

        // 8. Marcar productos como vendidos
        for (Product product : products) {
            product.setState(State.Sold);
        }
        productRepository.saveAll(products);
    }



    @Override
    @Transactional
    public void returnSale(Long saleId, String userDni) {
        Sale sale = saleRepository.findById(saleId)
            .orElseThrow(() -> new ResourceNotFoundException("Venta con ID " + saleId + " no encontrada"));

        // Solo ventas tipo Saled pueden devolverse
        if (!(sale instanceof Saled)) {
            throw new BusinessException("Solo pueden devolverse ventas del tipo 'Saled'");
        }

        if (sale instanceof Returned || sale instanceof Canceled) {
            throw new BusinessException("La venta ya fue devuelta o cancelada previamente");
        }

        Customer client = customerRepository.findByDni(userDni)
            .orElseThrow(() -> new ResourceNotFoundException("Cliente con DNI " + userDni + " no encontrado"));

        if(userDni.equals(client.getDni())) {
            // Devolver dinero al cliente
            client.setBalance(client.getBalance() + sale.getTotal());
            customerRepository.save(client);

            // Marcar productos como disponibles
            List<Product> products = sale.getProducts();
            for (Product p : products) {
                p.setState(State.Available);
            }
            productRepository.saveAll(products);

            // Eliminar deuda si existe
            debtRepository.findByOwedSale_Id(saleId).ifPresent(debtRepository::delete);

            // Cambiar tipo de venta directamente en BD
            saleRepository.markAsReturned(saleId);
        }
    }

    @Override
    @Transactional
    public void cancelSale(Long saleId) {
        // 1. Buscar venta
        Sale sale = saleRepository.findById(saleId)
            .orElseThrow(() -> new ResourceNotFoundException("Venta con ID " + saleId + " no encontrada"));

        // 2. Validar tipo
        if (!(sale instanceof Saled)) {
            throw new BusinessException("Solo pueden cancelarse ventas del tipo 'Saled'");
        }

        if (sale instanceof Canceled || sale instanceof Returned) {
            throw new BusinessException("La venta ya fue devuelta o cancelada previamente");
        }

        // 3. Marcar productos como disponibles
        List<Product> products = sale.getProducts();
        for (Product p : products) {
            p.setState(State.Available);
        }
        productRepository.saveAll(products);

        

        // 4. Manejo de deuda y balance del cliente
        debtRepository.findByOwedSale_Id(saleId).ifPresent(debt -> {
            Customer customer = debt.getClient();
            if (customer != null) {
                // Revertir balance: si la deuda era -20, se suma 20 para volver a 0
                customer.setBalance(customer.getBalance() + debt.getAmount());
                customerRepository.save(customer);
            }

        // Eliminar deuda
        debtRepository.delete(debt);
    });
        
        // 4. Marcar venta como cancelada (estrategia segura usando native SQL)
        saleRepository.markAsCanceled(saleId);
    }

    @Override
    public List<SaleResponseDto> getAllSales() {
        List<Sale> sales = saleRepository.findAllByOrderByDateDesc();
        List <SaleResponseDto> saleDtos = sales.stream()
            .map(saleMapper::toResponseDto)
            .toList();
        return saleDtos;
    }

    @Override
    public List<SaleResponseDto> getAllSaled() {
        List<Sale> sales = saleRepository.findAllSaled();
        List <SaleResponseDto> saleDtos = sales.stream()
            .map(saleMapper::toResponseDto)
            .toList();
        return saleDtos;
    }

    @Override
    public SaleResponseDto getSaleById(Long id) {
        Sale sale = saleRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Venta con ID " + id + " no encontrada"));

        return saleMapper.toResponseDto(sale);
    }

    @Override
    public List<SaleResponseDto> searchSales(LocalDate date, Double totalPayed) {
        List<Sale> ventas;

        if (date != null && totalPayed != null) {
            ventas = saleRepository.findByDateAndTotalPayed(date, totalPayed);
        } else if (date != null) {
            ventas = saleRepository.findByDate(date);
        } else if (totalPayed != null) {
            ventas = saleRepository.findByTotalPayed(totalPayed);
        } else {
            ventas = saleRepository.findAll();
        }

        return ventas.stream()
            .map(saleMapper::toResponseDto)
            .collect(Collectors.toList());
    }

    @Override
    public List<SaleResponseDto> getSalesWithFilters(LocalDate date, Double totalPayed, Boolean promotion, Boolean pagoCompleto, String metodoPago) {
        // Normalizamos metodoPago si viene con espacios o minúsculas
        String metodo = (metodoPago == null || metodoPago.isBlank()) ? null : metodoPago.trim().toUpperCase();

        List<Sale> sales = saleRepository.findSalesWithFiltersNative(
            date, totalPayed, promotion, pagoCompleto, metodo
        );

        return sales.stream()
            .map(saleMapper::toResponseDto)
            .collect(Collectors.toList());
    }

    @Override
    public List<SaleResponseDto> getSalesToday() {
        LocalDate today = LocalDate.now();
        List<Sale> sales = saleRepository.findAllSaledByDate(today);
        return sales.stream()
                .map(saleMapper::toResponseDto)
                .collect(Collectors.toList());
    }

}

