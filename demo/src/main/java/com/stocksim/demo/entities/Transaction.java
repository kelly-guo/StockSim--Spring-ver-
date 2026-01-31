package com.stocksim.demo.entities;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;

@Entity
public class Transaction {
    String username;
    String ticker;
    int qty;
    double price;
    @Enumerated(EnumType.STRING)
    OrderType orderType;
    LocalDateTime time;
    @Id 
    @GeneratedValue
    long id;
    static long nextId = 1;
    public Transaction(String username, String ticker, int qty, double price, OrderType orderType, LocalDateTime time) {
        this.username = username;
        this.ticker = ticker;
        this.qty = qty;
        this.price = price;
        this.orderType = orderType;
        this.time = time;
        id = nextId;
        nextId++;
    }
    public String getUsername() {
        return username;
    }
    public String getTicker() {
        return ticker;
    }
    public int getQty() {
        return qty;
    }
    public double getPrice() {
        return price;
    }
    public OrderType getOrderType() {
        return orderType;
    }
    public LocalDateTime getTime() {
        return time;
    }

    public long getId(){
        return id;
    }
    @Override
    public String toString() {
        return "Transaction [username=" + username + ", ticker=" + ticker + ", qty=" + qty + ", price=" + price
                + ", orderType=" + orderType + ", time=" + time + "]";
    }
    


}