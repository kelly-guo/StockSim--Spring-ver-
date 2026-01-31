package com.stocksim.demo.services;

import org.springframework.stereotype.Service;

import com.stocksim.demo.entities.User;
import com.stocksim.demo.repos.UserRepo;

@Service
public class UserService {
    UserRepo userRepo;

    public UserService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public void create(String username, double initalCash) {
        if (userRepo.exists(username)) {
            throw new IllegalStateException("Username already exists!");
        } else {
            User user = new User(username, initalCash);
            userRepo.add(user);
        }
    }

    public void deposit(double amount, String username) {
        if (amount <= 0)
            throw new IllegalStateException("Positive quantity needed!");
        ;
        User user = userRepo.get(username);
        if (user == null)
            throw new IllegalStateException("User does not exist!");
        ;
        user.getPortfolio().addCash(amount);
        userRepo.add(user);

    }

    public User getUser(String username) {
        return userRepo.get(username);
    }

}
