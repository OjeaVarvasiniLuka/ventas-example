package com.nous.ventas_nous.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "promotions")
public class Promotion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idpromotion")
    private Long id;
    @Column
    private String bank;
    @Column(name = "perc_discount")
    private int percDiscount;
    @Column(name = "description")
    private String description;

    public Promotion(){
        //Constructor vacio
    }

    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }

    public String getBank() {
        return bank;
    }
    
    public void setBank(String bank) {
        this.bank = bank;
    }
    
    public int getPercDiscount() {
        return percDiscount;
    }
    
    public void setPercDiscount(int percDiscount) {
        this.percDiscount = percDiscount;
    }
    
    public String getDescription() {
        return description;
    }

    public void setDescription(String description){
        this.description = description;
    }
}
