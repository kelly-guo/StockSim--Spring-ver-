package com.stocksim.demo.repos;

import org.springframework.data.jpa.repository.JpaRepository;

import com.stocksim.demo.entities.User;

public interface UserRepo extends JpaRepository<User, String>{
    

}
