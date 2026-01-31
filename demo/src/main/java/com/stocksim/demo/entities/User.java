package com.stocksim.demo.entities;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToOne;

@Entity
public class User {
    @OneToOne(cascade = CascadeType.ALL)
    Portfolio portfolio;
    @Id
    @Column(unique = true)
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
