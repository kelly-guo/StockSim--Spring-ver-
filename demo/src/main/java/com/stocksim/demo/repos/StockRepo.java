package com.stocksim.demo.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stocksim.demo.entities.Stock;

public interface StockRepo extends JpaRepository<Stock, String>{
    
}
