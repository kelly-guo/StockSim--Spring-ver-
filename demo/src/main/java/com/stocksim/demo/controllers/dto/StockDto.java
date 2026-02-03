package com.stocksim.demo.controllers.dto;

public class StockDto {
    String name;
    double price;
    boolean isVolatile;
    public StockDto(String name, double price, boolean isVolatile) {
        this.name = name;
        this.price = price;
        this.isVolatile = isVolatile;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }
    public boolean isVolatile() {
        return isVolatile;
    }
    public void setVolatile(boolean isVolatile) {
        this.isVolatile = isVolatile;
    }
    
}
