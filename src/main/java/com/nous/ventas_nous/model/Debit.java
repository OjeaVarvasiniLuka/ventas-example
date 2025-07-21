package com.nous.ventas_nous.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "debit_payments")
@DiscriminatorValue("DEBIT")
public class Debit extends Payment{
    
    public Debit(){
        //Constructor Vacio
    }
}
