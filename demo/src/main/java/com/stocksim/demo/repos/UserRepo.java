package com.stocksim.demo.repos;

import java.util.Map.Entry;
import java.util.Set;

import com.stocksim.demo.entities.User;

public interface UserRepo {

    public void add(User user);

    public User get(String username);

    public boolean exists(String username);

    public Set<Entry<String, User>> getAll();

}
