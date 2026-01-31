package com.stocksim.demo.entities;

import jakarta.persistence.Entity;

@Entity
public class Lot {
    public int qty;
    public double price;
    public Lot(int qty, double price) {
        this.qty = qty;
        this.price = price;
    }
    
    
}
