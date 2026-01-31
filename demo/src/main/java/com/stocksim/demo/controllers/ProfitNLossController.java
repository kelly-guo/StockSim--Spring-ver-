package com.stocksim.demo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.stocksim.demo.services.ProfitnLossService;

@RestController
public class ProfitNLossController {
    private final ProfitnLossService profitnLossService;

    public ProfitNLossController(ProfitnLossService profitnLossService) {
        this.profitnLossService = profitnLossService;
    }
    
    @GetMapping("/getrealized")
    public double getRealized(String username){
        return profitnLossService.getRealizedProfitLoss(username);
    }
    @GetMapping("/getunrealized")
    public double getUnrealized(String username){
        return profitnLossService.getUnrealizedProfits(username);
    }
    
}
