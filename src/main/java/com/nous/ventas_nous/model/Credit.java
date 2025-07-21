package com.nous.ventas_nous.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;

@Entity
@Table(name = "credit_payments")
@DiscriminatorValue("CREDIT")
public class Credit extends Payment{

    @Column
    private int quota;

    public Credit(){
        //Constructor Vacio
    }

    public int getQuota(){
        return quota;
    }

    public void setQuota(int quota){
        this.quota = quota;
    }

    
}
