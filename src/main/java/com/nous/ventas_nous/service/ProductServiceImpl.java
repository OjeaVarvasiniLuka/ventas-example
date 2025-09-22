package com.nous.ventas_nous.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nous.ventas_nous.exception.BusinessException;
import com.nous.ventas_nous.exception.ResourceNotFoundException;
import com.nous.ventas_nous.mapper.ProductMapper;
import com.nous.ventas_nous.model.Product;
import com.nous.ventas_nous.model.State;
import com.nous.ventas_nous.model.Supplier;
import com.nous.ventas_nous.model.dto.products.ProductCreateDto;
import com.nous.ventas_nous.model.dto.products.ProductResponseDto;
import com.nous.ventas_nous.model.dto.products.ProductSearchDto;
import com.nous.ventas_nous.model.dto.products.ProductUpdateDto;
import com.nous.ventas_nous.repository.ProductRepository;
import com.nous.ventas_nous.repository.SupplierRepository;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ProductServiceImpl implements ProductService{

    @Autowired
    private ProductRepository productRepository;

    @Autowired
    private SupplierRepository supplierRepository;
    @Autowired
    private ProductMapper productMapper;


    @Override
    public void createProduct(ProductCreateDto productDto){
        // Buscar el proveedor por ID
        Supplier supplier = supplierRepository.findById(productDto.getSupplierId()).orElseThrow(() -> new ResourceNotFoundException("Proveedor con ID " + productDto.getSupplierId() + " no encontrado"));
        productRepository.save(productMapper.convertToProduct(productDto, generateCode(),supplier));
    }

    @Override
    public List<ProductResponseDto> getAllProducts(){
        List<ProductResponseDto> dtos = new ArrayList<ProductResponseDto>();
        for(Product p: productRepository.findAllOrderedByCustomCode()){
            dtos.add(productMapper.convertToResponseDto(p));
        }
        return dtos;
    }

    @Override
    public List<ProductResponseDto> searchProducts(ProductSearchDto filters) {
        List<Product> productosFiltrados = productRepository.findByFilters(
            filters.getDescription(),
            filters.getBrand(),
            filters.getSize(),
            filters.getMinPrice(),
            filters.getMaxPrice(),
            filters.getMinCost(),
            filters.getMaxCost()
        );

        return productosFiltrados.stream()
                .map(productMapper::convertToResponseDto)
                .collect(Collectors.toList());
    }


    @Override
    public ProductResponseDto updateProduct(Long id, ProductUpdateDto productDto){
        Product product = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Producto con ID " + id + " no encontrado"));

        product.setBrand(productDto.getBrand());
        product.setDescription(productDto.getDescription());
        product.setSize(productDto.getSize());
        product.setCost(productDto.getCost());
        product.setPrice(productDto.getPrice());
        product.setState(productDto.getState());

        productRepository.save(product);

        ProductResponseDto dto = productMapper.convertToResponseDto(product);

        return dto;
    }

    @Override
    public void sellProduct(Long id) throws BusinessException{
        Product product = productRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Producto con ID " + id + " no encontrado"));
        
        if(product.getState() == State.Sold){
            throw new BusinessException("Product is already sold");
        }else{
            product.setState(State.Sold);
        }
        productRepository.save(product);

    }

    //Genera un codigo alfanumerico comenzando desde el A000 hasta el Z999
    private String generateCode() {
        try {
            Optional<Product> lastProductOpt = productRepository.findTopByOrderByCodeDesc();
            
            if (!lastProductOpt.isPresent()) {
                return "A000";
            }
            
            String lastCode = lastProductOpt.get().getCode();
            
            // Validar formato del código existente
            if (!lastCode.matches("^[A-Z]\\d{3}$")) {
                throw new IllegalStateException("El formato del código existente no es válido");
            }
            
            char letter = lastCode.charAt(0);
            String numberStr = lastCode.substring(1);
            int number = Integer.parseInt(numberStr);
            
            if (number < 999) {
                number++;
            } else {
                letter++;
                number = 0;
                
                // Validar que no se pase de Z
                if (letter > 'Z') {
                    throw new IllegalStateException("Se ha alcanzado el límite de códigos disponibles");
                }
            }
            
            return String.format("%c%03d", letter, number);
        } catch (Exception e) {
            throw new RuntimeException("Error al generar el nuevo código de producto", e);
        }
    }

    @Override
    public ProductResponseDto getByCode(String code) {
        Product product = productRepository.findByCode(code)
            .orElseThrow(() -> new ResourceNotFoundException("Producto con código " + code + " no encontrado"));

        return productMapper.convertToResponseDto(product);
    }

    public List<ProductResponseDto> getAvailableProducts() {
        List<Product> availableProducts = productRepository.findByState(State.Available);
        return availableProducts.stream()
                .map(productMapper::convertToResponseDto)
                .collect(Collectors.toList());
    }


}
