package com.stocksim.demo.services;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.stocksim.demo.entities.Stock;
import com.stocksim.demo.repos.StockRepo;

@Service
public class MarketService {
    StockRepo stockRepo;

    public MarketService(StockRepo stockRepo) {
        this.stockRepo = stockRepo;
    }

    private void applyPriceChange(Stock stock){
        double range;
        if (stock.isVolatile()){
            range = 0.2;
        } else range = 0.05;
        double percentChange = (Math.random()-0.5)*range;
        stock.updatePrice(percentChange);
        
    }

    public void tick(){
        for (Map.Entry<String, Stock> stock : stockRepo.getAll()) {
            Stock s = stock.getValue();
            applyPriceChange(s);
        }
    }
    

    
}
