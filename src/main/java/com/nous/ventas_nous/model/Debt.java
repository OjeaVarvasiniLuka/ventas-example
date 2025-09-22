package com.nous.ventas_nous.model;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "debts")
public class Debt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "iddebt")
    private Long id;
    @Column
    private LocalDate date;
    @Column
    private double amount;
    @ManyToOne
    @JoinColumn(name = "client_id")
    private Customer client;
    @OneToOne(optional = true)
    @JoinColumn(name = "sale_id", unique = true)
    private Sale owedSale;

    public Debt(){
        //Constructor vacio
    }

    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }
    
    public void setDate(LocalDate date) {
        this.date = date;
    }
    
    public double getAmount() {
        return amount;
    }
    
    public void setAmount(double amount) {
        this.amount = amount;
    }
    
    public Customer getClient() {
        return client;
    }
    
    public void setClient(Customer client) {
        this.client = client;
    }
    
    public Sale getOwedSale() {
        return owedSale;
    }
    
    public void setOwedSale(Sale owedSale) {
        this.owedSale = owedSale;
    }
    
}
