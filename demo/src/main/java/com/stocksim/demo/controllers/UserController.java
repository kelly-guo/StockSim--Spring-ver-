package com.stocksim.demo.controllers;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.stocksim.demo.controllers.dto.CreateUserRequest;
import com.stocksim.demo.controllers.dto.UserSummary;
import com.stocksim.demo.entities.User;
import com.stocksim.demo.services.UserService;

@RestController
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/createuser")
    public void createUser(@RequestParam CreateUserRequest createUserRequest){
        userService.create(createUserRequest.getUsername(), createUserRequest.getBalance());

    }

    @GetMapping("/getuser")
    public UserSummary getUser(@RequestParam String username){
        User user = userService.getUser(username);
        UserSummary summary = new UserSummary(user.getPortfolio(),user.getUsername(),user.getHistory());
        return summary;
    }


    
    
}
