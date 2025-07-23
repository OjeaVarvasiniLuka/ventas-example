package com.nous.ventas_nous.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nous.ventas_nous.model.Debt;

@Repository
public interface DebtRepository extends JpaRepository<Debt, Long>{
    
}
