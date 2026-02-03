package com.stocksim.demo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.stocksim.demo.controllers.dto.PortfolioDTO;
import com.stocksim.demo.entities.Portfolio;
import com.stocksim.demo.services.UserService;


@RestController
public class PortfolioController {

    UserService userService;

    public PortfolioController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/portfolio/{username}")
    public PortfolioDTO getPortfolio (@PathVariable String username) {
        Portfolio portfolio = userService.getPortfolio(username);
        return new PortfolioDTO(portfolio.getHoldings(), portfolio.getCash());
    }
    


    
}
