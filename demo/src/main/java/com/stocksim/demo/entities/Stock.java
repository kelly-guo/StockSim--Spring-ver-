package com.stocksim.demo.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Stock {
    @Id
    String name;
    double price;
    boolean isVolatile;

    public Stock(String name, double price, boolean isVolatile) {
        this.name = name;
        this.price = price;
        this.isVolatile=isVolatile;
    }

    public void updatePrice(double percentChange){
        price=Math.max(0.01, price*(percentChange+1)); //decimal percentage
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice(){
        return price;
    }

    public boolean isVolatile() {
        return isVolatile;
    }

    public void setVolatile(boolean isVolatile) {
        this.isVolatile = isVolatile;
    }
    
}
