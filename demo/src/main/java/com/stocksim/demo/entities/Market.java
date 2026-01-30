package com.stocksim.demo.entities;

import java.util.Map;
import java.util.Set;

public class Market {
    Map<String, Stock> stocks;

    public void tick(){
        for (Map.Entry<String, Stock> stock : stocks.entrySet()) {
            Stock s = stock.getValue();
            double change = (Math.random()-0.5)*0.1; // 5%
            s.updatePrice(change);
        }
    }

    public Stock getStock(String ticker){
        return stocks.get(ticker);
    }

    public Set<Map.Entry<String,Stock>> getAllStocks(){
        return stocks.entrySet();
        
    }
    
    
    
}
