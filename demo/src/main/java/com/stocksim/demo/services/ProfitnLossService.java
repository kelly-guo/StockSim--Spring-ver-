package com.stocksim.demo.services;

import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

import org.springframework.stereotype.Service;

import com.stocksim.demo.entities.Lot;
import com.stocksim.demo.entities.OrderType;
import com.stocksim.demo.entities.Stock;
import com.stocksim.demo.entities.Transaction;
import com.stocksim.demo.entities.User;
import com.stocksim.demo.repos.StockRepo;
import com.stocksim.demo.repos.TransactionRepo;
import com.stocksim.demo.repos.UserRepo;

@Service
public class ProfitnLossService {
    UserRepo userRepo;
    TransactionRepo transactionRepo;
    StockRepo stockRepo;

    public ProfitnLossService(UserRepo userRepo, TransactionRepo transactionRepo, StockRepo stockRepo) {
        this.userRepo = userRepo;
        this.transactionRepo = transactionRepo;
        this.stockRepo = stockRepo;
    }

    public double getRealizedProfitLoss(String username) {
        Map<String, Queue<Lot>> holdings = new HashMap<>();
        double realizedPnL = 0;
        User user = userRepo.findById(username).orElseThrow(() -> new RuntimeException("User not found"));
        List<Transaction> list = transactionRepo.getByUser(username);
        list.sort(Comparator.comparing(Transaction::getTime));
        for (Transaction tr : list) {
            holdings.putIfAbsent(tr.getTicker(), new LinkedList<>());
            Queue<Lot> lots = holdings.get(tr.getTicker());

            if (tr.getOrderType() == OrderType.BUY) {
                lots.add(new Lot(tr.getQty(), tr.getPrice()));

            } else {
                int remaining = tr.getQty();
                while (remaining > 0) {
                    Lot lot = lots.peek();
                    int used = Math.min(remaining, lot.qty);
                    realizedPnL += used * (tr.getPrice() - lot.price);
                    lot.qty -= used;
                    remaining -= used;
                    if (lot.qty == 0)
                        lots.poll();
                }
            }
        }
        return realizedPnL;
    }

    public double getUnrealizedProfits(String username) {
        Map<String, Queue<Lot>> holdings = new HashMap<>();
        double unrealizedPnL = 0;
        User user = userRepo.findById(username).orElseThrow(() -> new RuntimeException("User not found"));
        List<Transaction> list = transactionRepo.getByUser(username);
        list.sort(Comparator.comparing(Transaction::getTime));
        for (Transaction tr : list) {
            holdings.putIfAbsent(tr.getTicker(), new LinkedList<>());
            Queue<Lot> lots = holdings.get(tr.getTicker());

            if (tr.getOrderType() == OrderType.BUY) {
                lots.add(new Lot(tr.getQty(), tr.getPrice()));

            } else {
                int remaining = tr.getQty();
                while (remaining > 0) {
                    Lot lot = lots.peek();
                    int used = Math.min(remaining, lot.qty);
                    lot.qty -= used;
                    remaining -= used;
                    if (lot.qty == 0)
                        lots.poll();
                }
            }
        }
        for (Map.Entry<String, Queue<Lot>> entry : holdings.entrySet()) {
            String ticker = entry.getKey();
            Stock stock = stockRepo.findById(ticker).orElseThrow(() -> new RuntimeException("User not found"));
            double currentPrice = stock.getPrice();
            for (Lot lot : entry.getValue()) {
                unrealizedPnL += lot.qty * (currentPrice - lot.price);
            }
        }
        return unrealizedPnL;

    }

}
