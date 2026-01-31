package com.stocksim.demo.entities;

import java.util.HashMap;
import java.util.Map;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.MapKeyColumn;
@Entity
public class Portfolio {
    double cash;
    @ElementCollection
    @CollectionTable(name = "holdings")
    @MapKeyColumn(name = "ticker")
    @Column(name = "qty")
    Map<String,Integer> holdings;

    
    
    public Portfolio(double cash) {
        this.cash = cash;
        holdings = new HashMap<>();
    }

    public void addShares(String symbol, int qty){
        if (holdings.containsKey(symbol)){
            holdings.put(symbol, holdings.get(symbol)+qty);
        } else {
            holdings.put(symbol,qty);
        }

    }

    public void removeShares(String symbol, int qty){
            holdings.put(symbol, holdings.get(symbol)-qty);
    }

    public double getCash() {
        return cash;
    }

    public boolean hasStocks(String ticker, int qty){
        if (holdings.get(ticker)>=qty) return true;
        else return false;
    }

    public Map<String, Integer> getHoldings() {
        return holdings;
    }

    public void setCash(double cash) {
        this.cash = cash;
    }

    public void setHoldings(Map<String, Integer> holdings) {
        this.holdings = holdings;
    }
    
    public void addCash(double amount){
        cash+=amount;
    }
    
    
}
