package com.stocksim.demo.controllers.dto;

import java.util.Map;

public class PortfolioDTO {
    Map<String,Integer> holdings;
    double cash;
    public PortfolioDTO(Map<String, Integer> holdings, double cash) {
        this.holdings = holdings;
        this.cash = cash;
    }
    

    
}
