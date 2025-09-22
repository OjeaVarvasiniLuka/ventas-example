package com.nous.ventas_nous.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.nous.ventas_nous.model.Sale;

@Repository
public interface SaleRepository extends JpaRepository<Sale, Long>{
    @Modifying
    @Query(value = "UPDATE sales SET sale_type = 'RETURNED' WHERE idsale = :id", nativeQuery = true)
    void markAsReturned(@Param("id") Long id);

    @Modifying
    @Query(value = "UPDATE sales SET sale_type = 'CANCELED' WHERE idsale = :id", nativeQuery = true)
    void markAsCanceled(@Param("id") Long id);

    List<Sale> findAllByOrderByDateDesc();

    List<Sale> findByDate(LocalDate date);

    List<Sale> findByTotalPayed(Double totalPayed);

    List<Sale> findByDateAndTotalPayed(LocalDate date, Double totalPayed);

    @Query(value = """
        SELECT DISTINCT s.*
        FROM sales s
        WHERE s.date = COALESCE(:date, s.date)
        AND (:totalPayed IS NULL OR s.total_payed = :totalPayed)
        AND (:promotion IS NULL 
            OR (:promotion = TRUE  AND s.promotion_id IS NOT NULL)
            OR (:promotion = FALSE AND s.promotion_id IS NULL))
        AND (:pagoCompleto IS NULL 
            OR (:pagoCompleto = TRUE  AND s.total_payed >= s.total)
            OR (:pagoCompleto = FALSE AND s.total_payed < s.total))
        AND (:metodoPago IS NULL 
            OR EXISTS (
                    SELECT 1 
                    FROM payment pay
                    WHERE pay.sale_id = s.idsale
                    AND pay.payment_type = :metodoPago
            ))
        ORDER BY s.date DESC, s.idsale DESC
        """, nativeQuery = true)
    List<Sale> findSalesWithFiltersNative(
        @Param("date") LocalDate date,
        @Param("totalPayed") Double totalPayed,
        @Param("promotion") Boolean promotion,
        @Param("pagoCompleto") Boolean pagoCompleto,
        @Param("metodoPago") String metodoPago
    );

    @Query("SELECT s FROM Sale s WHERE TYPE(s) = Saled")
    List<Sale> findAllSaled();

    @Query("SELECT s FROM Sale s WHERE s.date = :date AND TYPE(s) = Saled")
    List<Sale> findAllSaledByDate(@Param("date") LocalDate date);


}
