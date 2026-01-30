package com.stocksim.demo.controllers.dto;

public class CreateUserRequest {
    private String username;
    private double balance;
    public CreateUserRequest(String username, double balance) {
        this.username = username;
        this.balance = balance;
    }
    public String getUsername() {
        return username;
    }
    public double getBalance() {
        return balance;
    }

    
}
