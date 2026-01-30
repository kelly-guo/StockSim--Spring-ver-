package com.stocksim.demo.controllers.dto;

import java.util.List;

import com.stocksim.demo.entities.Portfolio;
import com.stocksim.demo.entities.Transaction;

public class UserSummary {
     Portfolio portfolio;
    String username;
    List<Transaction>history;
    
    public UserSummary(Portfolio portfolio, String username, List<Transaction> history) {
        this.portfolio = portfolio;
        this.username = username;
        this.history = history;
    }
    
    
}
