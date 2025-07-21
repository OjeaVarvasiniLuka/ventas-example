package com.nous.ventas_nous.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("SALED")
public class Saled extends Sale {

    

    public Saled(){
        //Constructor vacio
    }
    
    
    
}
