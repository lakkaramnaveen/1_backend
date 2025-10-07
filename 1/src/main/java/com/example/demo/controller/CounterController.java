package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.model.Counter;
import com.example.demo.service.CounterService;

@RestController
@RequestMapping("/counter")
public class CounterController {

    @Autowired
    private CounterService counterService;

    @GetMapping
    public Counter getCounter() {
        return counterService.getCurrentCounter();
    }

    @PostMapping("/increment")
    public Counter increment() {
        return counterService.incrementCounter();
    }
}
