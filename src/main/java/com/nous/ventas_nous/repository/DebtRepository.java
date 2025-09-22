package com.nous.ventas_nous.repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nous.ventas_nous.model.Customer;
import com.nous.ventas_nous.model.Debt;

@Repository
public interface DebtRepository extends JpaRepository<Debt, Long>{
    
    List<Debt> findByClient(Customer client);
    List<Debt> findByDateBetween(LocalDate start, LocalDate end);
    List<Debt> findByAmountGreaterThan(Double amount);
    Optional<Debt> findByOwedSale_Id(Long saleId);


}
