package com.example.demo.service;

import com.example.demo.model.Counter;


//CounterService.java
public interface CounterService {
 Counter saveCount(int value);
 Counter getCurrentCounter();
 Counter incrementCounter();
}
