package com.nous.ventas_nous.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nous.ventas_nous.exception.BusinessException;
import com.nous.ventas_nous.exception.ResourceNotFoundException;
import com.nous.ventas_nous.mapper.SupplierMapper;
import com.nous.ventas_nous.model.Supplier;
import com.nous.ventas_nous.model.dto.suppliers.SupplierCreateDto;
import com.nous.ventas_nous.model.dto.suppliers.SupplierResponseDto;
import com.nous.ventas_nous.model.dto.suppliers.SupplierUpdateDto;
import com.nous.ventas_nous.repository.SupplierRepository;

@Service
public class SupplierServiceImpl implements SupplierService {

    @Autowired
    private SupplierRepository supplierRepository;

    @Autowired
    private SupplierMapper supplierMapper;

    @Override
    public void createSupplier(SupplierCreateDto supplierDto) {
        if (supplierRepository.existsByCuil(supplierDto.getCuil())) {
            throw new ResourceNotFoundException("Ya existe un proveedor con el CUIL " + supplierDto.getCuil());
        } else {
            supplierRepository.save(supplierMapper.convertToSupplier(supplierDto));
        }
    }

    @Override
    public List<SupplierResponseDto> getAllSuppliers() {
        return supplierRepository.findAll()
                .stream()
                .map(supplierMapper::convertToResponseDto)
                .toList();
    }

    @Override
    public List<SupplierResponseDto> searchSuppliers(String name, String alias) {
        return supplierRepository.findByNameContainingIgnoreCaseAndAliasContainingIgnoreCase(
                name != null ? name : "",
                alias != null ? alias : "")
                .stream()
                .map(supplierMapper::convertToResponseDto)
                .toList();
    }

    @Override
    public SupplierResponseDto updateSupplier(Long id, SupplierUpdateDto dto) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor con ID " + id + " no encontrado"));

        if (supplierRepository.existsByCuilAndIdNot(dto.getCuil(), id)) {
            throw new BusinessException("Ya existe otro proveedor con el CUIL: " + dto.getCuil());
        }
        supplier.setName(dto.getName());
        supplier.setComName(dto.getComName());
        supplier.setAlias(dto.getAlias());
        supplier.setPhone(dto.getPhone());
        supplier.setCuil(dto.getCuil());

        supplierRepository.save(supplier);

        return supplierMapper.convertToResponseDto(supplier);
    }

    @Override
    public void deleteSupplier(Long id) {
        Supplier supplier = supplierRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Proveedor con ID " + id + " no encontrado"));

        if (!supplier.getProducts().isEmpty()) {
            throw new BusinessException("No se puede eliminar el proveedor porque tiene productos asociados.");
        }

        supplierRepository.delete(supplier);
    }

}
