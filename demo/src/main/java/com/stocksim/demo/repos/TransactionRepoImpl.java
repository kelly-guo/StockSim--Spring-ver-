package com.stocksim.demo.repos;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.stocksim.demo.entities.Transaction;

public class TransactionRepoImpl implements TransactionRepo {
    Map<Long, Transaction> storage = new HashMap<>();

    public void set(Transaction transaction) {
        storage.put(transaction.getId(), transaction);
    }

    public Transaction get(long id) {
        return storage.get(id);
    }

    public List<Transaction> getByUser(String username) {
        List<Transaction> res = new ArrayList<>();
        for (Map.Entry<Long, Transaction> entry : storage.entrySet()) {
            Transaction t = entry.getValue();
            if (t.getUsername().equals(username)) {
                res.add(t);

            }

        }
        return res;
    }

}
