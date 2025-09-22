package com.nous.ventas_nous.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.nous.ventas_nous.model.dto.products.ProductCreateDto;
import com.nous.ventas_nous.model.dto.products.ProductResponseDto;
import com.nous.ventas_nous.model.dto.products.ProductSearchDto;
import com.nous.ventas_nous.model.dto.products.ProductUpdateDto;
import com.nous.ventas_nous.service.ProductService;







@RestController
@RequestMapping("/api/products")
@CrossOrigin("http://localhost:3000")
public class ProductController {

    @Autowired
    private ProductService productService;

    @PostMapping("/create")
    public ResponseEntity<Void> createProduct(@RequestBody ProductCreateDto productDto) {
        productService.createProduct(productDto);
        return new ResponseEntity<>(HttpStatus.CREATED);
    }

    @GetMapping("/list")
    public ResponseEntity<List<ProductResponseDto>> getAllProducts() {
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @PostMapping("/search")
    public ResponseEntity<List<ProductResponseDto>> searchProducts(@RequestBody ProductSearchDto filters) {
        List<ProductResponseDto> result = productService.searchProducts(filters);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/search/{code}")
    public ResponseEntity<ProductResponseDto> getByCode(@PathVariable String code) {
        ProductResponseDto result = productService.getByCode(code);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/availables")
    public ResponseEntity<List<ProductResponseDto>> getMethodName() {
        return ResponseEntity.ok(productService.getAvailableProducts());
    }
    
    

    @PutMapping("/update/{id}")
    public ResponseEntity<ProductResponseDto> updateProduct(@PathVariable Long id, @RequestBody ProductUpdateDto dto) {
        return ResponseEntity.ok(productService.updateProduct(id, dto));
    }

    @PutMapping("/{id}/sell")
    public ResponseEntity<Void> sellProduct(@PathVariable Long id) {
        productService.sellProduct(id);
        return ResponseEntity.ok().build();
    }

    

}
