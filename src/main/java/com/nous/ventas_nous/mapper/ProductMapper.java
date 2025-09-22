package com.nous.ventas_nous.mapper;

import org.springframework.stereotype.Component;

import com.nous.ventas_nous.model.Product;
import com.nous.ventas_nous.model.Supplier;
import com.nous.ventas_nous.model.dto.products.ProductCreateDto;
import com.nous.ventas_nous.model.dto.products.ProductResponseDto;

@Component
public class ProductMapper {

    //Convierte un ProductCreateDto en un Product
    public Product convertToProduct(ProductCreateDto productDto, String code, Supplier supplier) {
        Product product = new Product();
        product.setCode(code);
        product.setDescription(productDto.getDescription());
        product.setBrand(productDto.getBrand());
        product.setSize(productDto.getSize());
        product.setCost(productDto.getCost());
        product.setPrice(productDto.getPrice());
        product.setSupplier(supplier);
        product.setState(productDto.getState());
        
        return product;
    }

    public ProductResponseDto convertToResponseDto(Product product){
        ProductResponseDto dto = new ProductResponseDto();
        dto.setId(product.getId());
        dto.setCode(product.getCode());
        dto.setBrand(product.getBrand());
        dto.setDescription(product.getDescription());
        dto.setSize(product.getSize());
        dto.setCost(product.getCost());
        dto.setPrice(product.getPrice());
        dto.setSupplierName(product.getSupplier() != null ? product.getSupplier().getName() : null);
        dto.setState(product.getState());
        
        return dto;
    }
}
