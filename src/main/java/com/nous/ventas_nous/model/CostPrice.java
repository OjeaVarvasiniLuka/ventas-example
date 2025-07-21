package com.nous.ventas_nous.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("COST_PRICE")
public class CostPrice extends Sale{

    public CostPrice(){
        //Constructor vacio
    }
    
}
