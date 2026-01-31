package com.stocksim.demo.controllers;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.stocksim.demo.controllers.dto.TradeRequest;
import com.stocksim.demo.services.TradingService;

@RestController
@RequestMapping("/api/trades")
public class TradingController {
    private final TradingService tradingService;

    public TradingController(TradingService tradingService) {
        this.tradingService = tradingService;
    }

    @PostMapping("/buy")
    public void buy(@RequestParam TradeRequest tradeRequest){
        tradingService.buy(tradeRequest.getUsername(), tradeRequest.getTicker(), tradeRequest.getQty());
    }

    @PostMapping("/sell")
     public void sell(@RequestParam TradeRequest tradeRequest){
        tradingService.sell(tradeRequest.getUsername(), tradeRequest.getTicker(), tradeRequest.getQty());
    }


    
    
}
