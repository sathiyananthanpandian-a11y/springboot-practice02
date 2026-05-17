package com.sample.test.project1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class HelloController {
    @GetMapping("/hello")
    public String hello() {

        int a = 10;
        int b = 20;

        int sum = calculate(a, b);

        return "New Sum = " + sum;
    }

    private int calculate(int x, int y) {

        int result =0;
        result= x + y;

        return result;
    }
}
