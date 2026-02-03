package com.stocksim.demo.services;

import org.springframework.stereotype.Service;

import com.stocksim.demo.entities.Portfolio;
import com.stocksim.demo.entities.User;
import com.stocksim.demo.repos.UserRepo;

@Service
public class UserService {
    UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public void create(String username, double initalCash) {
        if (userRepo.existsById(username)) {
            throw new IllegalStateException("Username already exists!");
        } else {
            User user = new User(username, initalCash);
            userRepo.save(user);
        }
    }

    public void deposit(double amount, String username) {
        if (amount <= 0)
            throw new IllegalStateException("Positive quantity needed!");
        ;
        User user = userRepo.findById(username).orElseThrow(() -> new RuntimeException("User not found"));
        if (user == null)
            throw new IllegalStateException("User does not exist!");
        ;
        user.getPortfolio().addCash(amount);
        userRepo.save(user);

    }

    public User getUser(String username) {
        return userRepo.findById(username).orElseThrow(() -> new RuntimeException("User not found"));
    }

    public Portfolio getPortfolio(String username){
        User user = userRepo.findById(username).orElseThrow(() -> new RuntimeException("User not found"));
        return user.getPortfolio();
    }

}
