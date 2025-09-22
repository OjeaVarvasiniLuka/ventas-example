package com.nous.ventas_nous.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.nous.ventas_nous.exception.ResourceNotFoundException;
import com.nous.ventas_nous.model.dto.customers.CustomerBalanceDto;
import com.nous.ventas_nous.model.dto.customers.CustomerCreateDto;
import com.nous.ventas_nous.model.dto.customers.CustomerResponseDto;
import com.nous.ventas_nous.model.dto.customers.CustomerUpdateDto;
import com.nous.ventas_nous.service.CustomerService;

@RestController
@RequestMapping("/api/customers")
@CrossOrigin("http://localhost:3000")
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping("/create")
    public ResponseEntity<Void> createCustomer(@RequestBody CustomerCreateDto dto) {
        customerService.createCustomer(dto);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/list")
    public ResponseEntity<List<CustomerResponseDto>> getAllCustomers() {
        return ResponseEntity.ok(customerService.getAllCustomers());
    }

    @GetMapping("/search")
    public ResponseEntity<?> searchCustomer(
            @RequestParam(required = false) String dni,
            @RequestParam(required = false) String name) {

        return customerService.searchCustomer(dni, name)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new ResourceNotFoundException("No se encontró un cliente con los criterios dados"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<CustomerResponseDto> updateCustomer(
            @PathVariable Long id,
            @RequestBody CustomerUpdateDto dto) {
        return ResponseEntity.ok(customerService.updateCustomer(id, dto));
    }

    @PutMapping("update/{id}/balance")
    public ResponseEntity<Void> updateBalance(
            @PathVariable Long id,
            @RequestBody CustomerBalanceDto dto) {
        customerService.updateBalance(id, dto.getBalance());
        return ResponseEntity.ok().build();
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Long id) {
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }


}
