package com.stocksim.demo.repos;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

import com.stocksim.demo.entities.User;

public class UserRepoImpl implements  UserRepo {
    Map<String, User> storage = new HashMap<>();
    public void add(User user){
        storage.put(user.getUsername(),user);
    }

    public User get(String username){
        return storage.get(username);
    }

    public boolean exists(String username){
        return storage.containsKey(username);
    }

    public Set<Entry<String,User>>getAll(){
        return storage.entrySet();
    }



    
}
