package com.stocksim.demo.repos;

import java.util.Map.Entry;
import java.util.Set;

import com.stocksim.demo.entities.Stock;

public interface StockRepo {

    public void add(Stock stock);

    public Stock get(String ticker);

    public boolean exists(String ticker);

    public Set<Entry<String,Stock>> getAll();




    
}
