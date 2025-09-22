package com.nous.ventas_nous.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.nous.ventas_nous.model.Product;
import com.nous.ventas_nous.model.State;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long>{
    
    //Busca el producto con el codigo mas alto
    Optional<Product> findTopByOrderByCodeDesc();

    Optional<Product> findByCode(String code);

    @Query(value = "SELECT * FROM products ORDER BY SUBSTRING(code, 1, 1), CAST(SUBSTRING(code, 2) AS INTEGER)", nativeQuery = true)
    List<Product> findAllOrderedByCustomCode();

    @Query("""
        SELECT p FROM Product p
        WHERE LOWER(p.description) LIKE LOWER(CONCAT('%', COALESCE(:description, p.description), '%'))
        AND LOWER(p.brand) LIKE LOWER(CONCAT('%', COALESCE(:brand, p.brand), '%'))
        AND (:size IS NULL OR p.size = :size)
        AND (:priceMin IS NULL OR p.price >= :priceMin)
        AND (:priceMax IS NULL OR p.price <= :priceMax)
        AND (:costMin IS NULL OR p.cost >= :costMin)
        AND (:costMax IS NULL OR p.cost <= :costMax)
        """)
    List<Product> findByFilters(
        @Param("description") String description,
        @Param("brand") String brand,
        @Param("size") String size,
        @Param("priceMin") Double priceMin,
        @Param("priceMax") Double priceMax,
        @Param("costMin") Double costMin,
        @Param("costMax") Double costMax
    );

    // Busca todos los productos cuyo estado sea el indicado
    List<Product> findByState(State state);





}
