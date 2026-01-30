package com.stocksim.demo.entities;

import java.util.List;

public class User {
    Portfolio portfolio;
    String username;
    List<Transaction>history;
    public User(Portfolio portfolio, String username, List<Transaction> history) {
        this.portfolio = portfolio;
        this.username = username;
        this.history = history;
    }
     public User(String username, double cash) {
        portfolio = new Portfolio(cash);
        this.username = username;
        this.history = history;
    }
    public Portfolio getPortfolio() {
        return portfolio;
    }
    public String getUsername() {
        return username;
    }
    public List<Transaction> getHistory() {
        return history;
    }
    
    

    
}
