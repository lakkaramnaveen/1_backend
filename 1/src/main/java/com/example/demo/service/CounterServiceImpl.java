package com.example.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.example.demo.dao.CounterRepo;
import com.example.demo.model.Counter;

//CounterServiceImpl.java
@Service
public class CounterServiceImpl implements CounterService {
	
	@Autowired
	private CounterRepo counterRepo;

	@Override
	@Async
	public Counter saveCount(int value) {
		Counter counter = new Counter();
		counter.setValue(value);
		return counterRepo.save(counter);
	}

	@Override
	@Async
	public Counter getCurrentCounter() {
		// always return the first record (id=1) for simplicity
		return counterRepo.findById(1).orElseGet(() -> {
			Counter c = new Counter();
			c.setValue(0);
			return counterRepo.save(c);
		});
	}

	@Override
	public Counter incrementCounter() {
		Counter counter = getCurrentCounter();
		counter.setValue(counter.getValue() + 1);
		return counterRepo.save(counter);
	}
}
