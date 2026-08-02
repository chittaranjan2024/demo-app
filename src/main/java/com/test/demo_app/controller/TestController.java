package com.test.demo_app.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    
    @RequestMapping("/")
    public String test() {
        return "Hello World";
    }

    @RequestMapping("/test")
    public String test1() {
        return "Welcome to the test page";
    }

    @RequestMapping("/app")
    public String test2() {
        return "Welcome to the test page";
    }  
}
