package com.stocksim.demo.repos;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.stocksim.demo.entities.Stock;

@Repository
public interface StockRepo extends JpaRepository<Stock, String>{
    
}
