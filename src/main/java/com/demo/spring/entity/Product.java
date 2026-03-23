package com.demo.spring.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "PRODUCTS")
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long prdid;

    @Column(name = "NAME")
    private String prdname;

    @Column(name = "PRICE")
    private Double price;

    @Column(name = "CATEGORY")
    private String category;

    public Product() {
    }

    public Product(Long prdid, String prdname, Double price, String category) {
        this.prdid = prdid;
        this.prdname = prdname;
        this.price = price;
        this.category = category;
    }

    public Long getPrdid() {
        return prdid;
    }

    public void setPrdid(Long prdid) {
        this.prdid = prdid;
    }

    public String getPrdname() {
        return prdname;
    }

    public void setPrdname(String prdname) {
        this.prdname = prdname;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
