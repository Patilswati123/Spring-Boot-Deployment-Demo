package com.example.deploymentdemo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MyController {
    @GetMapping("/")
    public String home() {
        return "Welcome to Spring Boot Deployment Demo!";
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello Students! Your application is deployed.";
    }
}
