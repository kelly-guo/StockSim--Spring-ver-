package com.stocksim.demo.controllers;

import org.springframework.web.bind.annotation.RestController;

import com.stocksim.demo.services.ProfitnLossService;

@RestController
public class ProfitNLossController {
    private final ProfitnLossService profitnLossService;

    public ProfitNLossController(ProfitnLossService profitnLossService) {
        this.profitnLossService = profitnLossService;
    }
    
    public double getRealized(String username){
        return profitnLossService.getRealizedProfitLoss(username);
    }

    public double getUnrealized(String username){
        return profitnLossService.getUnrealizedProfits(username);
    }
    
}
