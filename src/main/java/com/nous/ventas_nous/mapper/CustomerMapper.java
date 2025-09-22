package com.nous.ventas_nous.mapper;

import org.springframework.stereotype.Component;

import com.nous.ventas_nous.model.Customer;
import com.nous.ventas_nous.model.dto.customers.CustomerCreateDto;
import com.nous.ventas_nous.model.dto.customers.CustomerResponseDto;

@Component
public class CustomerMapper {

    public Customer convertToEntity(CustomerCreateDto dto) {
        Customer customer = new Customer();
        customer.setDni(dto.getDni());
        customer.setName(dto.getName());
        customer.setPhone(dto.getPhone());
        customer.setBalance(dto.getBalance());
        return customer;
    }

    public CustomerResponseDto convertToResponseDto(Customer customer) {
        CustomerResponseDto dto = new CustomerResponseDto();
        dto.setId(customer.getId());
        dto.setDni(customer.getDni());
        dto.setName(customer.getName());
        dto.setPhone(customer.getPhone());
        dto.setBalance(customer.getBalance());
        return dto;
    }
}
