package com.stocksim.demo.controllers;

import java.util.Map;
import java.util.Set;

import org.springframework.web.bind.annotation.RestController;

import com.stocksim.demo.entities.Stock;
import com.stocksim.demo.repos.StockRepo;
import com.stocksim.demo.services.MarketService;

@RestController
public class MarketController {
    private MarketService marketService;
    private StockRepo stockRepo;
    public MarketController(MarketService marketService, StockRepo stockRepo) {
        this.marketService = marketService;
        this.stockRepo = stockRepo;
    }
    
    public void tick(){
        marketService.tick();
    }

    public  Set<Map.Entry<String,Stock>> getAllStocks(){
        return stockRepo.getAll();
    }
}
