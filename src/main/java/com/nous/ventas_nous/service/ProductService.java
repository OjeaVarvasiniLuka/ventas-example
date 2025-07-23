package com.nous.ventas_nous.service;

import java.util.List;

import com.nous.ventas_nous.model.dto.products.ProductCreateDto;
import com.nous.ventas_nous.model.dto.products.ProductResponseDto;
import com.nous.ventas_nous.model.dto.products.ProductUpdateDto;


public interface ProductService {

    public void createProduct(ProductCreateDto productDto);

    public List<ProductResponseDto> getAllProducts();
    
    public ProductResponseDto updateProduct(Long id, ProductUpdateDto productDto);

    public void sellProduct(Long id);
}
