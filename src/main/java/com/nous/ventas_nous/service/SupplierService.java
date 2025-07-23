package com.nous.ventas_nous.service;

import java.util.List;

import com.nous.ventas_nous.model.dto.suppliers.SupplierCreateDto;
import com.nous.ventas_nous.model.dto.suppliers.SupplierResponseDto;
import com.nous.ventas_nous.model.dto.suppliers.SupplierUpdateDto;

public interface SupplierService {

    public void createSupplier(SupplierCreateDto supplierDto);

    public List<SupplierResponseDto> getAllSuppliers();

    public List<SupplierResponseDto> searchSuppliers(String name, String alias);

    public SupplierResponseDto updateSupplier(Long id, SupplierUpdateDto dto);

    public void deleteSupplier(Long id);


}
