package com.stocksim.demo.repos;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import com.stocksim.demo.entities.Stock;

public class StockRepoImpl {
    Map<String,Stock>storage = new HashMap<>();
    public void add(Stock stock){
        storage.put(stock.getName(),stock);
    }

    public Stock get(String ticker){
        return storage.get(ticker);
    }

    public boolean exists(String ticker){
        return storage.containsKey(ticker);
    }

    public Set<Entry<String,Stock>> getAll(){
        return storage.entrySet();
    }



    
}
