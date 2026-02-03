package com.stocksim.demo.services;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;

import com.stocksim.demo.entities.OrderType;
import com.stocksim.demo.entities.Portfolio;
import com.stocksim.demo.entities.Stock;
import com.stocksim.demo.entities.Transaction;
import com.stocksim.demo.entities.User;
import com.stocksim.demo.repos.StockRepo;
import com.stocksim.demo.repos.TransactionRepo;
import com.stocksim.demo.repos.UserRepo;

@Service
public class TradingService {
    private StockRepo stockRepo;
    private UserRepo userRepo;
    TransactionRepo transactionRepo;

    public TradingService(StockRepo stockRepo, UserRepo userRepo, TransactionRepo transactionRepo) {
        this.stockRepo = stockRepo;
        this.userRepo = userRepo;
        this.transactionRepo = transactionRepo;
    }

    public void buy(String username, String ticker, int qty) {
        if (qty <= 0)
            throw new IllegalStateException("Positive quantity needed!");
        ;
        User user = userRepo.findById(username).orElseThrow(() -> new RuntimeException("User not found"));
        double balance = user.getPortfolio().getCash();
        Stock stock = stockRepo.findById(ticker).orElseThrow(() -> new RuntimeException("Stock not found"));
        double price = stock.getPrice();
        if (balance >= price * qty) {
            balance -= price * qty;
            user.getPortfolio().setCash(balance);
            user.getPortfolio().addShares(ticker, qty);
            Transaction transaction = new Transaction(username, ticker, qty, price * qty, OrderType.BUY,
                    LocalDateTime.now());
            transactionRepo.save(transaction);
            userRepo.save(user);
        } else {
            throw new IllegalStateException("Insufficient funds");
        }
    }

    public void sell(String username, String ticker, int qty) {
        if (qty <= 0)
            throw new IllegalStateException("Positive quantity needed!");
        ;
        User user = userRepo.findById(username)
        .orElseThrow(() -> new RuntimeException("User not found"));
        Stock stock = stockRepo.findById(ticker).orElseThrow(() -> new RuntimeException("Stock not found"));;
        double totalValue = stock.getPrice() * qty;
        Portfolio portfolio = user.getPortfolio();
        if (portfolio.hasStocks(ticker, qty)) {
            portfolio.removeShares(ticker, qty);
            portfolio.setCash(portfolio.getCash() + totalValue);
            userRepo.save(user);
            Transaction transaction = new Transaction(username, ticker, qty, totalValue, OrderType.SELL,
                    LocalDateTime.now());
            transactionRepo.save(transaction);
        } else {
            throw new IllegalStateException("Insufficient funds");
        }

    }

}
