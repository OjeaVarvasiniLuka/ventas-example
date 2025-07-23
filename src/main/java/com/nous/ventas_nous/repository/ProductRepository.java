package com.nous.ventas_nous.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nous.ventas_nous.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{
    
    //Busca el producto con el codigo mas alto
    Optional<Product> findTopByOrderByCodeDesc();

}
