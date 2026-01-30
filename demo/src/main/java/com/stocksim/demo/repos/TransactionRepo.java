package com.stocksim.demo.repos;

import java.util.List;

import com.stocksim.demo.entities.Transaction;

public interface TransactionRepo {
    void set(Transaction transaction);

    Transaction get(long id);

    List<Transaction> getByUser(String username);

}
