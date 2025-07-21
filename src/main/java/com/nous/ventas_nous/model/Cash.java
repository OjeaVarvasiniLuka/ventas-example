package com.nous.ventas_nous.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;

@Entity
@Table(name = "cash_payments")
@DiscriminatorValue("CASH")
public class Cash extends Payment{

    public Cash(){
        //Constructor Vacio
    }
}
