package com.stocksim.demo.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.stocksim.demo.controllers.dto.TradeRequest;
import com.stocksim.demo.services.TradingService;

@RestController
public class TradingController {
    private final TradingService tradingService;

    public TradingController(TradingService tradingService) {
        this.tradingService = tradingService;
    }

    public void buy(TradeRequest tradeRequest){
        tradingService.buy(tradeRequest.getUsername(), tradeRequest.getTicker(), tradeRequest.getQty());
    }

     public void sell(TradeRequest tradeRequest){
        tradingService.sell(tradeRequest.getUsername(), tradeRequest.getTicker(), tradeRequest.getQty());
    }


    
    
}
