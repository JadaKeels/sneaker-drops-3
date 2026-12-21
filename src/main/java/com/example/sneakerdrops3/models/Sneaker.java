package com.example.sneakerdrops3.models;

import java.math.BigDecimal;

public class Sneaker {

    private int sneakerId;
    private String brand;
    private String name;
    private BigDecimal price;

    public Sneaker() {
    }

    public Sneaker(int sneakerId, String brand,
                   String name, BigDecimal price) {
        this.sneakerId = sneakerId;
        this.brand = brand;
        this.name = name;
        this.price = price;
    }

    public int getSneakerId() {
        return sneakerId;
    }

    public void setSneakerId(int sneakerId) {
        this.sneakerId = sneakerId;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }
}