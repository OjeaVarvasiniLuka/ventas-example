package com.nous.ventas_nous.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.DiscriminatorColumn;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "sales")
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "sale_type")
public abstract class Sale {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idsale")
    private Long id;
    @Column
    private double total;
    @Column(name = "total_payed")
    private double totalPayed;
    @ManyToOne(optional = true)
    @JoinColumn(name = "promotion_id")
    private Promotion appliedProm;
    @OneToMany(mappedBy = "sale")
    private List<Payment> payMethods;
    @ManyToMany
    @JoinTable(
    name = "sale_products",
    joinColumns = @JoinColumn(name = "sale_id"),
    inverseJoinColumns = @JoinColumn(name = "product_id"))
    private List<Product> products;
    @Column
    private LocalDate date;

    public Long getId() {
        return id;
    }
    
    public void setId(Long id) {
        this.id = id;
    }

    public double getTotal(){
        return total;
    }

    public void setTotal(double total){
        this.total = total;
    }

    public double getTotalPayed(){
        return totalPayed;
    }

    public void setTotalPayed(double totalPayed){
        this.totalPayed = totalPayed;
    }

    public Promotion getAppliedProm() {
        return appliedProm;
    }
    
    public void setAppliedProm(Promotion appliedProm) {
        this.appliedProm = appliedProm;
    }
    
    public List<Payment> getPayMethods() {
        return payMethods;
    }
    
    public void setPayMethods(List<Payment> payMethods) {
        this.payMethods = payMethods;
    }

    public List<Product> getProducts() {
        return products;
    }
    
    public void setProducts(List<Product> products) {
        this.products = products;
    }
    
    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }
}
