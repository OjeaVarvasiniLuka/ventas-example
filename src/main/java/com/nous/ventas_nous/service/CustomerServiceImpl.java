package com.nous.ventas_nous.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nous.ventas_nous.exception.BusinessException;
import com.nous.ventas_nous.exception.ResourceNotFoundException;
import com.nous.ventas_nous.mapper.CustomerMapper;
import com.nous.ventas_nous.model.Customer;
import com.nous.ventas_nous.model.dto.customers.CustomerCreateDto;
import com.nous.ventas_nous.model.dto.customers.CustomerResponseDto;
import com.nous.ventas_nous.model.dto.customers.CustomerUpdateDto;
import com.nous.ventas_nous.repository.CustomerRepository;

@Service
public class CustomerServiceImpl implements CustomerService {

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private CustomerMapper customerMapper;

    @Override
    public void createCustomer(CustomerCreateDto dto) {
        if (customerRepository.existsByDni(dto.getDni())) {
            throw new BusinessException("Ya existe un cliente con el DNI: " + dto.getDni());
        }

        Customer customer = customerMapper.convertToEntity(dto);
        customerRepository.save(customer);
    }

    @Override
    public List<CustomerResponseDto> getAllCustomers() {
        return customerRepository.findAll()
            .stream()
            .map(customerMapper::convertToResponseDto)
            .toList();
    }

    @Override
    public Optional<CustomerResponseDto> searchCustomer(String dni, String name) {
        if (dni != null && !dni.isBlank()) {
            return customerRepository.findByDni(dni).map(customerMapper::convertToResponseDto);
        } else if (name != null && !name.isBlank()) {
            return customerRepository.findByNameIgnoreCase(name).map(customerMapper::convertToResponseDto);
        }
        return Optional.empty();
    }

    @Override
    public CustomerResponseDto updateCustomer(Long id, CustomerUpdateDto dto) {
        Customer customer = customerRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Cliente con ID " + id + " no encontrado"));

        customer.setName(dto.getName());
        customer.setPhone(dto.getPhone());
        customer.setBalance(dto.getBalance());

        customerRepository.save(customer);
        return customerMapper.convertToResponseDto(customer);
    }

    @Override
    public void updateBalance(Long id, double newBalance) {
        Customer customer = customerRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Cliente con ID " + id + " no encontrado"));

        customer.setBalance(newBalance);
        customerRepository.save(customer);
    }

    @Override
    public void deleteCustomer(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new ResourceNotFoundException("Cliente con ID " + id + " no encontrado");
        }
        customerRepository.deleteById(id);
    }



}
