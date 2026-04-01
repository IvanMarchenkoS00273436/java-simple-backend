package com.example.simplebackendspring;

import org.springframework.http.HttpEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UsersControllers {

    @RequestMapping("/")
    @Async
    public List<User> getUsers(){
        var applicationSeeder = new ApplicationSeeder();
        var users = applicationSeeder.getUsers();
        return users;
    }
}
