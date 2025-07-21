package com.nous.ventas_nous.model;

import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("RETURNED")
public class Returned extends Sale{

    public Returned(){
        //Constructor vacio
    }
    
    
}
