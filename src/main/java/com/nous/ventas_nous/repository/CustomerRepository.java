package com.nous.ventas_nous.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.nous.ventas_nous.model.Customer;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, Long> {

}
