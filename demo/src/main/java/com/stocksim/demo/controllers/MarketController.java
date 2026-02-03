package com.stocksim.demo.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stocksim.demo.controllers.dto.StockDto;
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
    
    @PostMapping("/tick")
    public void tick(){
        marketService.tick();
    }

    @GetMapping("/getstocks")
    public  List<StockDto> getAllStocks(){
        List<StockDto>dtos = new ArrayList<>();
        List<Stock> stocks= stockRepo.findAll();
        for (Stock s:stocks){
            StockDto dto = new StockDto(s.getName(),s.getPrice(),s.isVolatile());
            dtos.add(dto);

        }
        return dtos;

    }
}
