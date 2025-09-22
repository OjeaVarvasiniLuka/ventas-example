package com.nous.ventas_nous.service;

import java.util.List;
import java.util.Optional;

import com.nous.ventas_nous.model.dto.customers.CustomerCreateDto;
import com.nous.ventas_nous.model.dto.customers.CustomerResponseDto;
import com.nous.ventas_nous.model.dto.customers.CustomerUpdateDto;

public interface CustomerService {

    public void createCustomer(CustomerCreateDto dto);

    List<CustomerResponseDto> getAllCustomers();

    Optional<CustomerResponseDto> searchCustomer(String dni, String name);

    CustomerResponseDto updateCustomer(Long id, CustomerUpdateDto dto);

    void updateBalance(Long id, double newBalance);

    void deleteCustomer(Long id);


}
