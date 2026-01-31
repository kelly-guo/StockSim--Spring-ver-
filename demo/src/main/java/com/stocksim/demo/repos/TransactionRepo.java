package com.stocksim.demo.repos;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stocksim.demo.entities.Transaction;

public interface TransactionRepo extends JpaRepository<Transaction, Long>{

    List<Transaction> getByUser(String username);

}
