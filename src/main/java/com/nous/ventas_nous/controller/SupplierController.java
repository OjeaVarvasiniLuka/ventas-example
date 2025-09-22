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

import com.nous.ventas_nous.model.dto.suppliers.SupplierCreateDto;
import com.nous.ventas_nous.model.dto.suppliers.SupplierResponseDto;
import com.nous.ventas_nous.model.dto.suppliers.SupplierUpdateDto;
import com.nous.ventas_nous.service.SupplierService;



@RestController
@RequestMapping("/api/suppliers")
@CrossOrigin("http://localhost:3000")
public class SupplierController {

    @Autowired
    private SupplierService supplierService;

    @PostMapping("/create")
    public ResponseEntity<Void> createSupplier(@RequestBody SupplierCreateDto dto) {
        supplierService.createSupplier(dto);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/list")
    public ResponseEntity<List<SupplierResponseDto>> getAllSuppliers() {
        return ResponseEntity.ok(supplierService.getAllSuppliers());
    }

    @GetMapping("/search")
    public ResponseEntity<List<SupplierResponseDto>> searchSuppliers(@RequestParam(required = false) String name, @RequestParam(required = false) String alias) {
        return ResponseEntity.ok(supplierService.searchSuppliers(name, alias));
    }
    
    @PutMapping("update/{id}")
    public ResponseEntity<SupplierResponseDto> updateSupplier(@PathVariable Long id, @RequestBody SupplierUpdateDto supplier) {
        return ResponseEntity.ok(supplierService.updateSupplier(id, supplier));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteSupplier(@PathVariable Long id) {
        supplierService.deleteSupplier(id);
        return ResponseEntity.noContent().build(); // 204 No Content
    }

    
}
