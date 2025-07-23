package com.nous.ventas_nous.model;

import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "suppliers")
public class Supplier {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idsupplier")
    private Long id;
    @Column
    private String name;
    @Column(name = "com_name")
    private String comName;
    @Column
    private String alias;
    @Column
    private String phone;
    @Column
    private String cuil;
    @OneToMany(mappedBy = "supplier")   //Relacion uno a muchos, donde cada producto tiene una FK a su proveedor
    private List<Product> products;

    public Supplier(){
        //Constructor vacio
    }

    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }
    
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    public String getComName() {
        return comName;
    }
    
    public void setComName(String comName) {
        this.comName = comName;
    }
    
    public String getAlias() {
        return alias;
    }
    
    public void setAlias(String alias) {
        this.alias = alias;
    }
    
    public String getPhone() {
        return phone;
    }
    
    public void setPhone(String phone) {
        this.phone = phone;
    }
    
    public String getCuil() {
        return cuil;
    }
    
    public void setCuil(String cuil) {
        this.cuil = cuil;
    }

    public List<Product> getProducts() {
        return products;
    }

    public void setProducts(List<Product> products) {
        this.products = products;
    }
}
