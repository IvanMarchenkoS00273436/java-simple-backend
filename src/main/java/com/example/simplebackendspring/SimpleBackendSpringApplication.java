package com.example.simplebackendspring;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class SimpleBackendSpringApplication {

    public static void main(String[] args) {
        SpringApplication.run(SimpleBackendSpringApplication.class, args);
    }

    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "World") String name) {
        return  String.format("Hello, %s!", name);
    }


    @GetMapping("")
    public String mainpage() {
        return  String.format(
                "<h1>" +
                        "Ivan Marchenko" +
                "</h1>");
    }
}
