package com.nous.ventas_nous.model;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorValue;
import jakarta.persistence.Entity;

@Entity
@DiscriminatorValue("COST_PRICE")
public class CostPrice extends Sale{
    @Column
    private String UserName;

    public CostPrice(){
        //Constructor vacio
    }

    public String getUserName() {
        return UserName;
    }

    public void setUserName(String userName) {
        UserName = userName;
    }
    
}
