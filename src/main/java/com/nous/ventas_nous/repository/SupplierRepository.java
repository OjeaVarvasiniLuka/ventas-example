package com.nous.ventas_nous.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nous.ventas_nous.model.Supplier;

@Repository
public interface SupplierRepository extends JpaRepository<Supplier, Long>{
    List<Supplier> findByNameContainingIgnoreCaseAndAliasContainingIgnoreCase(String name, String alias);

    boolean existsByCuil(String cuil);

    boolean existsByCuilAndIdNot(String cuil, Long id);

}
