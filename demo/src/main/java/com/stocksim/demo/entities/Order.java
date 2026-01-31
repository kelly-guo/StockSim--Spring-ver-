package com.stocksim.demo.entities;

import jakarta.persistence.Entity;

@Entity
public class Order {
    String username;
    String symbol;
    int quantity;
    OrderType type; //BUY OR SELL
    public Order(String symbol, int quantity, OrderType type) {
        this.symbol = symbol;
        this.quantity = quantity;
        this.type = type;
    }

    
}
