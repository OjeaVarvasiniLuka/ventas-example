package com.nous.ventas_nous.mapper;


import org.springframework.stereotype.Component;

import com.nous.ventas_nous.model.Supplier;
import com.nous.ventas_nous.model.dto.suppliers.SupplierCreateDto;
import com.nous.ventas_nous.model.dto.suppliers.SupplierResponseDto;

@Component
public class SupplierMapper {


    public Supplier convertToSupplier(SupplierCreateDto supplierDto) {
        Supplier supplier = new Supplier();
        supplier.setName(supplierDto.getName());
        supplier.setComName(supplierDto.getComName());
        supplier.setAlias(supplierDto.getAlias());
        supplier.setPhone(supplierDto.getPhone());
        supplier.setCuil(supplierDto.getCuil());
        return supplier;
    }

    public SupplierResponseDto convertToResponseDto(Supplier supplier) {
    return new SupplierResponseDto(
        supplier.getId(),
        supplier.getName(),
        supplier.getComName(),
        supplier.getAlias(),
        supplier.getPhone(),
        supplier.getCuil()
    );
}

}
